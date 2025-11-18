package ru.tracker.daily.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable
import ru.tracker.daily.presentation.daily.Intent
import ru.tracker.daily.presentation.daily.Intent.SelectDay

@Composable
internal fun Toolbar(
    title: String,
    doIntent: (Intent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .noRippleClickable {
                doIntent(SelectDay(null))
            }
            .statusBarsPadding()
    ) {
        Text(
            text = title,
            modifier = Modifier.align(Alignment.Center),
            color = Color.White
        )
    }
}

@Composable
@AllPreviews
private fun ToolbarPreview() {
    ThreadTheme {
        Toolbar(
            title = "Сегодня",
            doIntent = {}
        )
    }
}
