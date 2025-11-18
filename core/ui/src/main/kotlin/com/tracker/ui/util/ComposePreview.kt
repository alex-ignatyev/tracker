package com.tracker.ui.util

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "Dark",
    group = "themed",
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Preview(
    name = "Light",
    group = "themed",
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
annotation class ThemedPreview

@Preview(
    name = "Small",
    group = "device",
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    device = "id:4in WVGA (Nexus S)",
)
@Preview(
    name = "Big",
    group = "device",
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    device = "id:pixel_8_pro",
)
annotation class DevicePreviews

@ThemedPreview
@DevicePreviews
annotation class AllPreviews
