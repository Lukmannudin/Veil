package com.lukmannudin.veil.feature.gallery

import android.net.Uri
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class GalleryViewModelTest {

    @Test
    fun initialState_hasEmptySelection() {
        // arrange
        val viewModel = GalleryViewModel()

        // assert
        assertEquals(emptyList<Uri>(), viewModel.uiState.value.selectedMedia)
    }


    @Test
    fun selectMedia_addsMediaToSelection() {
        // arrange
        val viewModel = GalleryViewModel()
        val selectedMedia = listOf(
            Uri.parse("content://media/images/1"),
            Uri.parse("content://media/images/2"),
            Uri.parse("content://media/videos/3"),
        )

        // act
        viewModel.selectMedia(selectedMedia)

        // assert
        assertEquals(selectedMedia, viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun selectMedia_preventsDuplicatesWithinBatch() {
        // arrange
        val viewModel = GalleryViewModel()
        val media1 = Uri.parse("content://media/images/1")
        val media2 = Uri.parse("content://media/images/2")
        val media3 = Uri.parse("content://media/images/3")
        val media4 = Uri.parse("content://media/images/4")
        val expectedMedia = listOf(media1, media2, media3, media4)
        val selectedMedia = expectedMedia + media4

        // act
        viewModel.selectMedia(selectedMedia)

        // assert
        assertEquals(expectedMedia, viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun selectMedia_preventsDuplicatesAcrossSelections() {
        // arrange
        val viewModel = GalleryViewModel()
        val firstMedia = Uri.parse("content://media/images/1")
        val secondMedia = Uri.parse("content://media/images/1")

        // act
        viewModel.selectMedia(listOf(firstMedia))
        viewModel.selectMedia(listOf(secondMedia))

        // assert
        assertEquals(listOf(firstMedia), viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun selectMedia_preservesExistingSelection() {
        // arrange
        val viewModel = GalleryViewModel()
        val media1 = Uri.parse("content://media/images/1")
        val media2 = Uri.parse("content://media/images/2")
        val media3 = Uri.parse("content://media/images/3")
        val media4 = Uri.parse("content://media/images/4")

        // act
        viewModel.selectMedia(listOf(media1, media2))
        viewModel.selectMedia(listOf(media3, media4))

        // assert
        assertEquals(listOf(media1, media2, media3, media4), viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun selectMedia_handlesOverlappingSelections() {
        // arrange
        val viewModel = GalleryViewModel()
        val media1 = Uri.parse("content://media/images/1")
        val media2 = Uri.parse("content://media/images/2")
        val media3 = Uri.parse("content://media/images/3")

        val firstSelectedMedia = listOf(media1, media2)
        val secondSelectedMedia = listOf(media2, media3, media3)

        // act
        viewModel.selectMedia(firstSelectedMedia)
        viewModel.selectMedia(secondSelectedMedia)

        // assert
        assertEquals(listOf(media1, media2, media3), viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun selectMedia_withEmptyList_preservesSelection() {
        // arrange
        val viewModel = GalleryViewModel()
        val media1 = Uri.parse("content://media/images/1")
        val media2 = Uri.parse("content://media/images/2")

        // act
        viewModel.selectMedia(listOf(media1, media2))
        viewModel.selectMedia(emptyList())

        // assert
        assertEquals(listOf(media1, media2), viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun removeMedia_removesSelectedMedia() {
        // arrange
        val viewModel = GalleryViewModel()
        val media1 = Uri.parse("content://media/images/1")
        val media2 = Uri.parse("content://media/images/2")
        val media3 = Uri.parse("content://media/images/3")

        // act
        viewModel.selectMedia(listOf(media1, media2, media3))
        viewModel.removeMedia(media2)

        // assert
        assertEquals(listOf(media1, media3), viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun removeMedia_withUnknownUri_preservesSelection() {
        // arrange
        val viewModel = GalleryViewModel()
        val media1 = Uri.parse("content://media/images/1")
        val media2 = Uri.parse("content://media/images/2")
        val media3 = Uri.parse("content://media/images/3")

        // act
        viewModel.selectMedia(listOf(media1, media2))
        viewModel.removeMedia(media3)

        // assert
        assertEquals(listOf(media1, media2), viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun clearSelection_removesAllMedia() {
        // arrange
        val viewModel = GalleryViewModel()
        val media1 = Uri.parse("content://media/images/1")
        val media2 = Uri.parse("content://media/images/2")

        // act
        viewModel.selectMedia(listOf(media1, media2))
        viewModel.clearSelection()

        // assert
        assertEquals(emptyList<Uri>(), viewModel.uiState.value.selectedMedia)
    }

    @Test
    fun clearSelection_whenEmpty_remainsEmpty() {
        // arrange
        val viewModel = GalleryViewModel()

        // act
        viewModel.clearSelection()

        // assert
        assertEquals(emptyList<Uri>(), viewModel.uiState.value.selectedMedia)
    }
}