package com.lukmannudin.veil.feature.gallery

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun GalleryRoute(
    modifier: Modifier = Modifier,
    viewModel: GalleryViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val photoPickerContract = remember {
        ActivityResultContracts.PickMultipleVisualMedia()
    }
    val storagePickerContract = remember {
        ActivityResultContracts.OpenDocumentTree()
    }
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = photoPickerContract,
        onResult = viewModel::selectMedia
    )

    val storagePickerLauncher = rememberLauncherForActivityResult(
        contract = storagePickerContract,
        onResult = { uri ->
            checkEligibility(context, uri, viewModel::selectStorage)
        }
    )

    GalleryScreen(
        modifier = modifier,
        uiState = uiState,
        onSelectMedia = {
            photoPickerLauncher.launch(
                PickVisualMediaRequest(
                    ActivityResultContracts.PickVisualMedia.ImageAndVideo
                )
            )
        },
        onRemoveMedia = viewModel::removeMedia,
        onClearSelection = viewModel::clearSelection,
        onSelectStorage = {
            storagePickerLauncher.launch(null)
        }
    )
}

private fun checkEligibility(context: Context, uri: Uri?, callback: (Uri) -> Unit) {
    uri?.let { uri ->
        val flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION

        if (context.isEligible(uri)) {
            callback(uri)
            return
        }

        try {
            context.contentResolver.takePersistableUriPermission(uri, flags)
        } catch (_: SecurityException) {
            return
        }

        if (context.isEligible(uri)) callback(uri)
    }
}

private fun Context.isEligible(uri: Uri): Boolean {
    val uriPermission = this.contentResolver.persistedUriPermissions.find { it.uri == uri }
    return uriPermission?.isReadPermission == true && uriPermission.isWritePermission
}
