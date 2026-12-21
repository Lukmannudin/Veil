package com.lukmannudin.veil.feature.gallery

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun GalleryRoute(
    modifier: Modifier = Modifier,
    viewModel: GalleryViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val photoPickerContract = remember {
        ActivityResultContracts.PickMultipleVisualMedia()
    }
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = photoPickerContract,
        onResult = viewModel::selectMedia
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
        onClearSelection = viewModel::clearSelection
    )
}
