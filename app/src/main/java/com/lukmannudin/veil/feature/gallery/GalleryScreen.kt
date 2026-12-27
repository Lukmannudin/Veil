package com.lukmannudin.veil.feature.gallery

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.lukmannudin.veil.R
import androidx.core.net.toUri
import coil3.request.ImageRequest
import coil3.video.videoFrameMillis
import com.lukmannudin.veil.ui.theme.VeilTheme

@Composable
fun GalleryScreen(
    modifier: Modifier,
    uiState: GalleryUiState,
    onSelectMedia: () -> Unit,
    onSelectStorage: () -> Unit,
    onRemoveMedia: (Uri) -> Unit,
    onClearSelection: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        MediaSelectionHeader(
            selectedCount = uiState.selectedMedia.size,
            onSelectMedia = onSelectMedia,
            onClearSelection = onClearSelection,
            onSelectStorage = onSelectStorage
        )

        HorizontalDivider()

        SelectedMediaSection(
            media = uiState.selectedMedia,
            onRemoveMedia = onRemoveMedia
        )
    }
}

@Composable
private fun MediaSelectionHeader(
    selectedCount: Int,
    onSelectMedia: () -> Unit,
    onSelectStorage: () -> Unit,
    onClearSelection: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(pluralStringResource(R.plurals.gallery_selected_media_count, selectedCount, selectedCount))

        FilledTonalButton(
            shape = RoundedCornerShape(8.dp),
            onClick = {
                onSelectMedia()
            }
        ) {
            Icon(
                imageVector = Icons.Filled.AddPhotoAlternate,
                contentDescription = null
            )
            Spacer(Modifier.padding(4.dp))
            Text(stringResource(R.string.gallery_select_media))
        }

        FilledTonalButton(
            shape = RoundedCornerShape(8.dp),
            onClick = {
                onSelectStorage()
            }
        ) {
            Icon(
                imageVector = Icons.Filled.Storage,
                contentDescription = null
            )
            Spacer(Modifier.padding(4.dp))
            Text(stringResource(R.string.gallery_select_storage))
        }

        OutlinedButton(
            enabled = selectedCount > 0,
            onClick = {
            onClearSelection()
        }) {
            Icon(
                imageVector = Icons.Filled.Delete,
                contentDescription = null
            )
            Spacer(Modifier.padding(4.dp))
            Text(stringResource(R.string.gallery_clear_selection))
        }
    }
}

@Composable
private fun SelectedMediaSection(
    media: List<Uri>,
    onRemoveMedia: (Uri) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(
            items = media,
            key = { uri -> uri.toString()}) { imageUri ->
            SelectedMediaItem(imageUri, onRemoveMedia = {
                onRemoveMedia(imageUri)
            })
        }
    }
}

@Composable
private fun SelectedMediaItem(
    mediaUri: Uri,
    onRemoveMedia: () -> Unit
) {
    val context = LocalContext.current
    val mediaRequest = remember(context, mediaUri) {
        ImageRequest.Builder(context)
            .data(mediaUri)
            .videoFrameMillis(1000)
            .build()
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = mediaRequest,
            placeholder = painterResource(R.drawable.ic_launcher_background),
            error = painterResource(R.drawable.ic_media_error),
            contentDescription = stringResource(R.string.gallery_media_preview_description),
            modifier = Modifier.size(200.dp),
        )

        TextButton(
            colors = ButtonDefaults.textButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            ),
            onClick = {
                onRemoveMedia()
            }) {
            Icon(
                imageVector = Icons.Outlined.Delete,
                contentDescription = null
            )
            Text(stringResource(R.string.gallery_remove_from_selection))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GalleryScreenPreview() {
    VeilTheme {
        Scaffold { innerPadding ->
            GalleryScreen(
                modifier = Modifier.padding(innerPadding),
                uiState = GalleryUiState(selectedMedia = listOf("test".toUri())),
                onSelectMedia = {},
                onRemoveMedia = {},
                onClearSelection = {},
                onSelectStorage = {},
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GalleryScreenPlainPreview() {
    VeilTheme {
        GalleryScreen(
            modifier = Modifier,
            uiState = GalleryUiState(selectedMedia = listOf("test".toUri())),
            onSelectMedia = {},
            onRemoveMedia = {},
            onClearSelection = {},
            onSelectStorage = {}
        )
    }
}