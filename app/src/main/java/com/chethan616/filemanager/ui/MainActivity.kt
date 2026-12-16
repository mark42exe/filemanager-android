package com.chethan616.filemanager.ui

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chethan616.filemanager.data.FileRepository
import com.chethan616.filemanager.model.FileItem
import com.chethan616.filemanager.ui.glass.GlassSettings
import com.chethan616.filemanager.ui.glass.GlassStyle
import com.chethan616.filemanager.ui.home.FileBrowserScreen
import com.chethan616.filemanager.ui.home.FileBrowserViewModel
import com.chethan616.filemanager.ui.theme.ClearTheme

class MainActivity : ComponentActivity() {

    private val viewModel: FileBrowserViewModel by viewModel {
        FileBrowserViewModel(FileRepository(this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleIntent(intent)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        val action = intent?.action
        val data = intent?.data
        if (action == Intent.ACTION_VIEW && data != null) {
            // Handle file opening
        }
    }

    override fun onResume() {
        super.onResume()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && !Environment.isExternalStorageManager()) {
            val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)
            intent.data = Uri.parse("package:$packageName")
            startActivity(intent)
        }
    }
}

@Composable
fun AppNavHost(viewModel: FileBrowserViewModel) {
    var currentItem by remember { mutableStateOf<FileItem?>(null) }
    var showFileOptions by remember { mutableStateOf(false) }

    ClearTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = androidx.compose.material3.MaterialTheme.colorScheme.background
        ) {
            FileBrowserScreen(
                viewModel = viewModel,
                onItemClick = { item ->
                    if (item.isDirectory) {
                        viewModel.navigateTo(item.uri)
                    } else {
                        currentItem = item
                        showFileOptions = true
                    }
                },
                onItemLongClick = { item ->
                    viewModel.toggleSelection(item)
                }
            )
        }
    }
}