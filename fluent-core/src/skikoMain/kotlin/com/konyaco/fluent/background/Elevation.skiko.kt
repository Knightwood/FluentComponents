package com.konyaco.fluent.background

import androidx.compose.ui.InternalComposeUiApi
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.skiaPaint
import org.jetbrains.skia.FilterBlurMode
import org.jetbrains.skia.MaskFilter

internal actual fun Paint.applyShadowMaskFilter(radius: Float) {
    this.skiaPaint.maskFilter = MaskFilter.makeBlur(
        mode = FilterBlurMode.NORMAL,
        sigma = convertRadiusToSigma(radius)
    )
}
// Constant used to convert blur radius into a corresponding sigma value
// for the gaussian blur algorithm used within SkImageFilter.
// This constant approximates the scaling done in the software path's
// "high quality" mode, in SkBlurMask::Blur() (1 / sqrt(3)).
val BlurSigmaScale = 0.57735f

fun convertRadiusToSigma(radius: Float) =
    if (radius > 0) {
        BlurSigmaScale * radius + 0.5f
    } else {
        0.0f
    }

internal actual fun supportFluentElevation(): Boolean {
    return true
}
