package com.drdisagree.teledrive.presentation.platform

import androidx.compose.runtime.staticCompositionLocalOf

enum class MediaPickerKind {
    IMAGES,
    VIDEOS
}

fun interface MediaPicker {
    fun pick(kind: MediaPickerKind, onPicked: (List<String>) -> Unit)
}

val LocalMediaPicker = staticCompositionLocalOf<MediaPicker> {
    error("MediaPicker is not provided")
}
