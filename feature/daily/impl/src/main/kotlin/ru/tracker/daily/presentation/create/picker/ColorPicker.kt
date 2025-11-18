package ru.tracker.daily.presentation.create.picker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ColorPicker(
    isShow: Boolean,
    onColorSelected: (Color) -> Unit,
    onDismiss: () -> Unit,
) {
    val state = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    if (isShow) {
        ModalBottomSheet(
            sheetState = state,
            shape = RectangleShape,
            dragHandle = null,
            scrimColor = Color.Transparent,
            onDismissRequest = onDismiss,
            content = { Content { onColorSelected(it) } }
        )
    }
}

@Composable
private fun Content(
    onColorSelected: (Color) -> Unit
) {
    LazyVerticalGrid(
        contentPadding = PaddingValues(16.dp),
        columns = GridCells.Adaptive(40.dp)
    ) {
        items(
            listOf(
                Color.Blue,
                Color.Red,
                Color.Green,
                Color.Magenta,
                Color.Yellow
            )
        ) { color ->
            Box(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .size(40.dp)
                    .noRippleClickable {
                        onColorSelected(color)
                    }
                    .background(
                        color = color,
                        shape = RoundedCornerShape(4.dp)
                    )
            )
        }
    }
}

@Composable
@AllPreviews
private fun ColorPickerPreview() {
    ThreadTheme {
        Content { }
    }
}
