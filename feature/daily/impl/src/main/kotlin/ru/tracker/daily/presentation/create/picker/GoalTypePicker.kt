package ru.tracker.daily.presentation.create.picker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable
import ru.tracker.daily.domain.model.GoalType
import ru.tracker.daily.domain.model.GoalType.NONE

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun GoalTypePicker(
    isShow: Boolean,
    onGoalTypeSelected: (GoalType) -> Unit,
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
            content = { Content { onGoalTypeSelected(it) } }
        )
    }
}

@Composable
private fun Content(
    onGoalTypeSelected: (GoalType) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(60.dp)
    ) {
        items(
            GoalType.entries.filter { it != NONE }
        ) { goal ->
            Text(
                text = goal.name,
                modifier = Modifier
                    .wrapContentWidth()
                    .background(
                        color = Color.DarkGray,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(2.dp)
                    .noRippleClickable { onGoalTypeSelected(goal) },
                maxLines = 1,
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center,
                )
            )
        }
    }
}

@Composable
@AllPreviews
private fun GoalTypePickerPreview() {
    ThreadTheme {
        Content { }
    }
}
