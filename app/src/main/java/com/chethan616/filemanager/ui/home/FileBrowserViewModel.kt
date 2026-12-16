package com.chethan616.filemanager.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chethan616.filemanager.data.FileRepository
import com.chethan616.filemanager.model.FileItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.net.Uri

class FileBrowserViewModel(private val repository: FileRepository) : ViewModel() {

    private val _currentPath = MutableStateFlow<Uri?>(null)
    val currentPath = _currentPath.asStateFlow()

    private val _items = MutableStateFlow<List<FileItem>>(emptyList())
    val items = _items.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching = _isSearching.asStateFlow()

    private val _selectedItems = MutableStateFlow<MutableSet<FileItem>>(mutableSetOf())
    val selectedItems = _selectedItems.asStateFlow()

    private val _sortType = MutableStateFlow(SortType.Name)
    val sortType = _sortType.asStateFlow()

    private val _sortAscending = MutableStateFlow(true)
    val sortAscending = _sortAscending.asStateFlow()

    fun navigateTo(uri: Uri) {
        _currentPath.value = uri
        _selectedItems.value.clear()
        loadDirectory(uri)
    }

    fun navigateUp() {
        val current = _currentPath.value
        val parent = current?.let { Uri.parse(it.toString()).buildUpon().path(it.path?.substringBeforeLast("/") ?: "").build() }
        if (parent != null && parent != current) {
            navigateTo(parent)
        } else {
            loadRoots()
        }
    }

    fun loadRoots() {
        _currentPath.value = null
        _selectedItems.value.clear()
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val roots = repository.getRootItems()
                _items.value = roots
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun loadDirectory(uri: Uri) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val items = repository.listDirectory(uri)
                _items.value = applySort(items)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun search(query: String) {
        _searchQuery.value = query
        if (query.isBlank()) {
            _isSearching.value = false
            val current = _currentPath.value
            if (current != null) loadDirectory(current) else loadRoots()
        } else {
            _isSearching.value = true
            viewModelScope.launch {
                _isLoading.value = true
                try {
                    val root = _currentPath.value ?: Uri.parse("file:///")
                    val results = repository.search(query, root)
                    _items.value = applySort(results)
                } finally {
                    _isLoading.value = false
                }
            }
        }
    }

    fun toggleSelection(item: FileItem) {
        val selected = _selectedItems.value.toMutableSet()
        if (item in selected) {
            selected.remove(item)
        } else {
            selected.add(item)
        }
        _selectedItems.value = selected
    }

    fun selectAll() {
        val all = _items.value.toMutableSet()
        if (_selectedItems.value.size == all.size) {
            _selectedItems.value.clear()
        } else {
            _selectedItems.value = all
        }
    }

    fun clearSelection() {
        _selectedItems.value.clear()
    }

    fun setSortType(type: SortType) {
        if (_sortType.value == type) {
            _sortAscending.value = !_sortAscending.value
        } else {
            _sortType.value = type
            _sortAscending.value = true
        }
        _items.value = applySort(_items.value)
    }

    private fun applySort(items: List<FileItem>): List<FileItem> {
        return items.sortedWith { a, b ->
            val cmp = when (_sortType.value) {
                SortType.Name -> a.name.compareTo(b.name, true)
                SortType.Size -> a.size.compareTo(b.size)
                SortType.Date -> a.lastModified.compareTo(b.lastModified)
                SortType.Type -> a.extension.compareTo(b.extension, true)
            }
            if (_sortAscending.value) cmp else -cmp
        }
    }

    enum class SortType {
        Name, Size, Date, Type
    }
}