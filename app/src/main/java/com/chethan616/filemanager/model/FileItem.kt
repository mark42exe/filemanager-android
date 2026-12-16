package com.chethan616.filemanager.model

import android.net.Uri
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.painterResource
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlinx.serialization.Serializable

@Serializable
data class FileItem(
    val uri: Uri,
    val name: String,
    val path: String,
    val size: Long,
    val lastModified: Long,
    val isDirectory: Boolean,
    val mimeType: String? = null,
    val thumbnail: ImageBitmap? = null
) {
    val extension: String
        get() = if (isDirectory) "" else name.substringAfterLast('.', "")

    val formattedSize: String
        get() = if (isDirectory) "" else formatSize(size)

    val formattedDate: String
        get() = Instant.ofEpochMilli(lastModified)
            .atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)

    val iconRes: Int
        get() = when {
            isDirectory -> R.drawable.ic_folder
            isImage -> R.drawable.ic_image
            isVideo -> R.drawable.ic_video
            isAudio -> R.drawable.ic_audio
            isDocument -> R.drawable.ic_document
            isArchive -> R.drawable.ic_archive
            isCode -> R.drawable.ic_code
            else -> R.drawable.ic_file
        }

    val isImage: Boolean
        get() = mimeType?.startsWith("image/") == true

    val isVideo: Boolean
        get() = mimeType?.startsWith("video/") == true

    val isAudio: Boolean
        get() = mimeType?.startsWith("audio/") == true

    val isDocument: Boolean
        get() = mimeType?.startsWith("application/pdf") == true ||
                extension.lowercase() in setOf("doc", "docx", "txt", "rtf", "odt")

    val isArchive: Boolean
        get() = extension.lowercase() in setOf("zip", "rar", "7z", "tar", "gz")

    val isCode: Boolean
        get() = extension.lowercase() in setOf("kt", "java", "js", "ts", "py", "cpp", "c", "h", "html", "css", "xml", "json")

    companion object {
        fun formatSize(bytes: Long): String {
            return when {
                bytes < 1024 -> "$bytes B"
                bytes < 1024 * 1024 -> String.format("%.1f KB", bytes / 1024.0)
                bytes < 1024 * 1024 * 1024 -> String.format("%.1f MB", bytes / (1024.0 * 1024.0))
                else -> String.format("%.1f GB", bytes / (1024.0 * 1024.0 * 1024.0))
            }
        }
    }
}