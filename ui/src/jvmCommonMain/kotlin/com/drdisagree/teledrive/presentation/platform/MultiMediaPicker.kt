package com.drdisagree.teledrive.presentation.platform

import androidx.compose.runtime.staticCompositionLocalOf

/** Android supplies the system photo/video picker; desktop retains its normal file picker. */
fun interface MultiMediaPicker {
    fun pick(onPicked: (List<String>) -> Unit)
}

val LocalMultiMediaPicker = staticCompositionLocalOf<MultiMediaPicker?> { null }
