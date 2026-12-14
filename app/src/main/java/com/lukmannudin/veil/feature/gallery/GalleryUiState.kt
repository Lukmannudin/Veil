package com.lukmannudin.veil.feature.gallery

import android.net.Uri

data class GalleryUiState(
    val selectedMedia: List<Uri> = emptyList()
)