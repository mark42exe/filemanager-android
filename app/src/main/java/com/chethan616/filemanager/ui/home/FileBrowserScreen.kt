package com.chethan616.filemanager.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PorterDuff
import androidx.compose.ui.graphics.PorterDuffColorFilter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.Alignment.CenterVertically
import androidx.compose.foundation.layout.Arrangement.spacedBy
import com.chethan616.filemanager.R
import com.chethan616.filemanager.model.FileItem
import com.chethan616.filemanager.ui.glass.GlassBackButton
import com.chethan616.filemanager.ui.glass.GlassChip
import com.chethan616.filemanager.ui.glass.GlassCircle
import com.chethan616.filemanager.ui.glass.GlassPill
import com.chethan616.filemanager.ui.glass.GlassSettings
import com.chethan616.filemanager.ui.glass.GlassStyle
import com.chethan616.filemanager.ui.glass.MenuCard
import com.chethan616.filemanager.ui.glass.OutlinedFileCard
import com.chethan616.filemanager.ui.glass.rememberFeel
import com.chethan616.filemanager.ui.glass.washPanel
import com.chethan616.filemanager.ui.theme.Candy
import com.chethan616.filemanager.ui.theme.ClearType
import com.chethan616.filemanager.ui.theme.clearTheme
import com.chethan616.filemanager.ui.theme.rememberGlassInk
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sort
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.text.LocalTextColor

@Composable
fun FileBrowserScreen(
    viewModel: FileBrowserViewModel,
    onItemClick: (FileItem) -> Unit,
    onItemLongClick: (FileItem) -> Unit
) {
    val items by viewModel.items.observeAsState(emptyList())
    val isLoading by viewModel.isLoading.observeAsState(false)
    val currentPath by viewModel.currentPath.observeAsState<Uri?>(null)
    val selectedItems by viewModel.selectedItems.observeAsState(emptySet())
    val isSearching by viewModel.isSearching.observeAsState(false)
    val searchQuery by viewModel.searchQuery.observeAsState("")
    val sortType by viewModel.sortType.observeAsState(FileBrowserViewModel.SortType.Name)
    val sortAscending by viewModel.sortAscending.observeAsState(true)

    val showSelection = selectedItems.isNotEmpty()
    val ink = rememberGlassInk()
    val feel = rememberFeel()
    val settings = GlassSettings.instance

    var showSortMenu by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf(searchQuery) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top
    ) {
        // Top App Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .washPanel(settings.style.copy(cornerRadius = 0f))
                .padding(top = 8.dp, bottom = 8.dp, start = 12.dp, end = 12.dp)
                .height(56.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = CenterVertically
            ) {
                if (currentPath != null) {
                    GlassBackButton(onClick = { viewModel.navigateUp() })
                } else {
                    Box(modifier = Modifier.size(44.dp))
                }

                if (showSelection) {
                    Text(
                        "${selectedItems.size} selected",
                        style = ClearType.Title.copy(color = ink)
                    )
                } else if (currentPath != null) {
                    Text(
                        currentPath.lastPathSegment ?: "Files",
                        style = ClearType.Title.copy(color = ink),
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.TextOverflow.Ellipsis
                    )
                } else {
                    Text(
                        "File Manager",
                        style = ClearType.Title.copy(color = ink)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = CenterVertically
                ) {
                    if (!showSelection) {
                        GlassCircle(
                            tint = Color.Transparent,
                            onClick = { searchText = ""; viewModel.search("") }
                        ) {
                            Icon(
                                painterResource(id = R.drawable.ic_search),
                                contentDescription = "Search",
                                tint = ink,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    GlassCircle(
                        tint = Color.Transparent,
                        onClick = { showSortMenu = true }
                    ) {
                        Icon(
                            painterResource(id = R.drawable.ic_sort),
                            contentDescription = "Sort",
                            tint = ink,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    if (showSelection) {
                        GlassCircle(
                            tint = Candy.Tomato,
                            onClick = { /* delete selected */ feel(Feel.Reject) }
                        ) {
                            Icon(
                                painterResource(id = R.drawable.ic_delete),
                                contentDescription = "Delete",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }
        }

        // Search bar
        if (isSearching || searchQuery.isNotBlank()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .washPanel(settings.style.copy(cornerRadius = 0f))
                    .padding(12.dp, 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = CenterVertically
                ) {
                    GlassCircle(
                        tint = Color.Transparent,
                        onClick = { viewModel.search(""); searchText = "" }
                    ) {
                        Icon(
                            painterResource(id = R.drawable.ic_arrow_back),
                            contentDescription = "Cancel",
                            tint = ink,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    androidx.compose.material3.TextField(
                        value = searchText,
                        onValueChange = { searchText = it; viewModel.search(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .washPanel(settings.style.copy(cornerRadius = 16.dp.toPx())),
                        placeholder = { Text("Search...", style = ClearType.Body.copy(color = ink.copy(alpha = 0.5f))) },
                        singleLine = true,
                        colors = androidx.compose.material3.TextFieldDefaults.textFieldColors(
                            containerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            disabledIndicatorColor = Color.Transparent,
                            textColor = ink,
                            placeholderColor = ink.copy(alpha = 0.5f),
                            cursorColor = Candy.Sky
                        )
                    )
                }
            }
        }

        // Content
        Box(modifier = Modifier.fillMaxSize()) {
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    androidx.compose.material3.CircularProgressIndicator(
                        color = Candy.Sky,
                        modifier = Modifier.size(48.dp)
                    )
                }
            } else if (items.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painterResource(id = R.drawable.ic_folder_open),
                            contentDescription = "Empty",
                            tint = ink.copy(alpha = 0.3f),
                            modifier = Modifier.size(64.dp)
                        )
                        Text(
                            if (searchQuery.isNotBlank()) "No results found" else "This folder is empty",
                            style = ClearType.Headline.copy(color = ink.copy(alpha = 0.5f))
                        )
                        Text(
                            if (searchQuery.isNotBlank()) "Try a different search term" else "Tap + to create a new file or folder",
                            style = ClearType.Body.copy(color = ink.copy(alpha = 0.4f))
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp, 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 100.dp)
                ) {
                    items(items) { item ->
                        val isSelected = item in selectedItems
                        OutlinedFileCard(
                            name = item.name,
                            size = item.formattedSize,
                            date = item.formattedDate,
                            icon = {
                                Icon(
                                    painterResource(id = item.iconRes),
                                    contentDescription = item.name,
                                    tint = if (isSelected) Candy.Sky else ink,
                                    modifier = Modifier.size(28.dp)
                                )
                            },
                            onClick = {
                                if (showSelection) {
                                    viewModel.toggleSelection(item)
                                    feel(Feel.Tick)
                                } else {
                                    onItemClick(item)
                                }
                            },
                            onLongClick = {
                                if (!showSelection) {
                                    viewModel.toggleSelection(item)
                                    feel(Feel.Press)
                                }
                            }
                        )
                    }
                }
            }
        }

        // Selection bottom bar
        if (showSelection) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .washPanel(settings.style.copy(cornerRadius = 0f))
                    .padding(12.dp, 8.dp)
                    .height(72.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = CenterVertically
                ) {
                    GlassPill(
                        tint = Color.Transparent,
                        onClick = { viewModel.selectAll() }
                    ) {
                        Text(
                            if (selectedItems.size == items.size) "Deselect all" else "Select all",
                            style = ClearType.BodyStrong
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        GlassPill(
                            tint = Candy.Sky,
                            onClick = { /* copy */ feel(Feel.Confirm) }
                        ) {
                            Text("Copy", style = ClearType.BodyStrong)
                        }
                        GlassPill(
                            tint = Candy.Mint,
                            onClick = { /* move */ feel(Feel.Confirm) }
                        ) {
                            Text("Move", style = ClearType.BodyStrong)
                        }
                        GlassPill(
                            tint = Candy.Tomato,
                            onClick = { /* delete */ feel(Feel.Reject) }
                        ) {
                            Text("Delete", style = ClearType.BodyStrong)
                        }
                    }
                }
            }
        }
    }

    // Sort menu
    if (showSortMenu) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopEnd
        ) {
            Box(
                modifier = Modifier
                    .padding(16.dp, 80.dp, 16.dp, 16.dp)
                    .washPanel(settings.style.copy(cornerRadius = 16.dp.toPx()))
                    .padding(8.dp)
            ) {
                Column {
                    FileBrowserViewModel.SortType.values().forEach { type ->
                        val isActive = sortType == type
                        MenuCard(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(16.dp, 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = CenterVertically
                            ) {
                                Text(type.name, style = ClearType.BodyStrong)
                                if (isActive) {
                                    Icon(
                                        painterResource(id = R.drawable.ic_check),
                                        contentDescription = "Selected",
                                        tint = Candy.Sky,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}