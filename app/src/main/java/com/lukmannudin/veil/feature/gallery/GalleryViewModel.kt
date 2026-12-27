package com.lukmannudin.veil.feature.gallery

import android.net.Uri
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GalleryViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GalleryUiState())
    val uiState = _uiState.asStateFlow()

    private var selectedStorage: Uri? = null

    fun selectMedia(uris: List<Uri>) {
        _uiState.update { currentState ->
            currentState.copy(selectedMedia = (currentState.selectedMedia + uris).distinct())
        }
    }

    fun removeMedia(uri: Uri) {
        _uiState.update { currentState ->
           currentState.copy(selectedMedia = currentState.selectedMedia - uri)
        }
    }

    fun clearSelection() {
        _uiState.update { currentState ->
            currentState.copy(selectedMedia = emptyList())
        }
    }

    fun selectStorage(uri: Uri) {
        selectedStorage = uri
    }

}