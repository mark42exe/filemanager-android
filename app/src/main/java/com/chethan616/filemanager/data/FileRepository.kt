package com.chethan616.filemanager.data

import android.content.Context
import android.net.Uri
import android.os.Environment
import android.provider.DocumentsContract
import android.provider.MediaStore
import com.chethan616.filemanager.model.FileItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class FileRepository(private val context: Context) {

    suspend fun getRootItems(): List<FileItem> = withContext(Dispatchers.IO) {
        val items = mutableListOf<FileItem>()

        // Internal storage
        val internalStorage = Environment.getExternalStorageDirectory()
        if (internalStorage.exists() && internalStorage.canRead()) {
            items.add(FileItem(
                uri = Uri.fromFile(internalStorage),
                name = "Internal Storage",
                path = internalStorage.absolutePath,
                size = 0,
                lastModified = internalStorage.lastModified(),
                isDirectory = true
            ))
        }

        // SD cards and other volumes
        val volumes = context.getExternalFilesDirs(null)
        for ((index, volume) in volumes.withIndex()) {
            if (index > 0 && volume != null) {
                val path = volume.absolutePath
                    .substringBefore("/Android/data")
                val file = File(path)
                if (file.exists() && file.canRead()) {
                    items.add(FileItem(
                        uri = Uri.fromFile(file),
                        name = "SD Card ${index}",
                        path = path,
                        size = 0,
                        lastModified = file.lastModified(),
                        isDirectory = true
                    ))
                }
            }
        }

        // Downloads
        val downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        if (downloads.exists() && downloads.canRead()) {
            items.add(FileItem(
                uri = Uri.fromFile(downloads),
                name = "Downloads",
                path = downloads.absolutePath,
                size = 0,
                lastModified = downloads.lastModified(),
                isDirectory = true
            ))
        }

        // Documents
        val documents = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
        if (documents.exists() && documents.canRead()) {
            items.add(FileItem(
                uri = Uri.fromFile(documents),
                name = "Documents",
                path = documents.absolutePath,
                size = 0,
                lastModified = documents.lastModified(),
                isDirectory = true
            ))
        }

        // Pictures
        val pictures = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)
        if (pictures.exists() && pictures.canRead()) {
            items.add(FileItem(
                uri = Uri.fromFile(pictures),
                name = "Pictures",
                path = pictures.absolutePath,
                size = 0,
                lastModified = pictures.lastModified(),
                isDirectory = true
            ))
        }

        // Videos
        val videos = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES)
        if (videos.exists() && videos.canRead()) {
            items.add(FileItem(
                uri = Uri.fromFile(videos),
                name = "Videos",
                path = videos.absolutePath,
                size = 0,
                lastModified = videos.lastModified(),
                isDirectory = true
            ))
        }

        // Music
        val music = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC)
        if (music.exists() && music.canRead()) {
            items.add(FileItem(
                uri = Uri.fromFile(music),
                name = "Music",
                path = music.absolutePath,
                size = 0,
                lastModified = music.lastModified(),
                isDirectory = true
            ))
        }

        items
    }

    suspend fun listDirectory(uri: Uri): List<FileItem> = withContext(Dispatchers.IO) {
        val file = File(uri.path!!)
        if (!file.exists() || !file.isDirectory) return@withContext emptyList()

        val files = file.listFiles() ?: return@withContext emptyList()
        val items = mutableListOf<FileItem>()

        for (f in files) {
            if (f.isHidden) continue
            try {
                val mimeType = context.contentResolver.getType(Uri.fromFile(f))
                items.add(FileItem(
                    uri = Uri.fromFile(f),
                    name = f.name,
                    path = f.absolutePath,
                    size = if (f.isFile) f.length() else 0,
                    lastModified = f.lastModified(),
                    isDirectory = f.isDirectory,
                    mimeType = mimeType
                ))
            } catch (e: Exception) {
                // Skip files we can't read
            }
        }

        // Sort: directories first, then by name
        items.sortedWith(
            kotlin.Comparator { a, b ->
                when {
                    a.isDirectory && !b.isDirectory -> -1
                    !a.isDirectory && b.isDirectory -> 1
                    else -> a.name.compareTo(b.name, true)
                }
            }
        )
    }

    suspend fun search(query: String, rootUri: Uri): List<FileItem> = withContext(Dispatchers.IO) {
        val results = mutableListOf<FileItem>()
        searchRecursive(File(rootUri.path!!), query.lowercase(), results)
        results
    }

    private fun searchRecursive(file: File, query: String, results: MutableList<FileItem>) {
        if (!file.exists() || !file.canRead() || file.isHidden) return

        try {
            val children = file.listFiles() ?: return
            for (child in children) {
                if (child.name.lowercase().contains(query)) {
                    val mimeType = context.contentResolver.getType(Uri.fromFile(child))
                    results.add(FileItem(
                        uri = Uri.fromFile(child),
                        name = child.name,
                        path = child.absolutePath,
                        size = if (child.isFile) child.length() else 0,
                        lastModified = child.lastModified(),
                        isDirectory = child.isDirectory,
                        mimeType = mimeType
                    ))
                }
                if (child.isDirectory) {
                    searchRecursive(child, query, results)
                }
            }
        } catch (e: Exception) {
            // Skip
        }
    }
}