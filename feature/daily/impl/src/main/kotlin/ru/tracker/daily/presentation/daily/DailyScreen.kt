package ru.tracker.daily.presentation.daily

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import ru.tracker.daily.presentation.component.Days
import ru.tracker.daily.presentation.component.Tasks
import ru.tracker.daily.presentation.component.Toolbar
import ru.tracker.daily.presentation.create.CreateTaskScreen
import ru.tracker.daily.util.getFakeWeekDays
import ru.tracker.daily.util.toDay
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyScreen(component: DailyComponent) {
    val state by component.state.subscribeAsState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showBottomSheet by remember { mutableStateOf(false) }

    if (showBottomSheet) {
        ModalBottomSheet(
            sheetState = sheetState,
            shape = RectangleShape,
            dragHandle = null,
            scrimColor = Color.Transparent,
            onDismissRequest = { showBottomSheet = false },
            content = {
                CreateTaskScreen(
                    onClose = { showBottomSheet = false },
                    onSave = { task ->
                        component.handleIntent(Intent.CreateTask(task))
                        showBottomSheet = false
                    }
                )
            }
        )
    }

    DailyLayout(
        state = state,
        showBottomSheet = { showBottomSheet = true },
        doIntent = component::handleIntent
    )
}

@Composable
private fun DailyLayout(
    state: State,
    showBottomSheet: () -> Unit,
    doIntent: (Intent) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { Toolbar(state.title, doIntent) },
        content = { paddings ->
            Column(
                modifier = Modifier
                    .padding(paddings)
                    .padding(16.dp)
            ) {
                Days(state, doIntent)
                Spacer(modifier = Modifier.height(16.dp))
                Tasks(state.selectedDay?.tasks, doIntent)
            }
        },
        floatingActionButtonPosition = FabPosition.End,
        floatingActionButton = {
            FloatingActionButton(
                containerColor = Color.LightGray,
                content = { Icon(Icons.Default.Add, null) },
                onClick = showBottomSheet,
            )
        })
}

@Composable
@AllPreviews
private fun DailyPreview(
    @PreviewParameter(DailyPreviewParamProvider::class) state: State
) {
    ThreadTheme {
        DailyLayout(state, {}, {})
    }
}

private class DailyPreviewParamProvider : PreviewParameterProvider<State> {

    override val values: Sequence<State> = sequenceOf(
        State(
            title = "Сегодня",
            selectedDay = LocalDate.now().toDay(),
            days = getFakeWeekDays(),
        )
    )
}
