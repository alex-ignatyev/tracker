package com.tracker.ui.util

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

fun Modifier.paintBackground(
    @DrawableRes id: Int
) = composed {
    paint(painter = painterResource(id = id), contentScale = ContentScale.FillBounds)
}

fun Modifier.noRippleClickable(
    onClick: () -> Unit = {}
) = composed {
    then(
        clickable(
            indication = null,
            interactionSource = remember { MutableInteractionSource() },
            onClick = onClick
        )
    )
}
