package com.tracker.ui.util

import android.animation.ObjectAnimator
import android.view.View
import android.view.animation.AnticipateInterpolator
import android.view.animation.Interpolator
import androidx.core.animation.doOnEnd

fun View.startSlideUpAnimation(
    interpolator: Interpolator = AnticipateInterpolator(),
    durationMs: Long = 700L,
    doOnEnd: () -> Unit
) {
    ObjectAnimator.ofFloat(
        this,
        View.TRANSLATION_Y,
        0f,
        -height.toFloat()
    ).apply {
        this.interpolator = interpolator
        duration = durationMs
        doOnEnd { doOnEnd() }
        start()
    }
}
