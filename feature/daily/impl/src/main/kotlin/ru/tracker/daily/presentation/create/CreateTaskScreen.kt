package ru.tracker.daily.presentation.create

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable
import ru.tracker.daily.util.CreateTaskRequest
import ru.tracker.daily.domain.model.GoalType
import ru.tracker.daily.domain.model.Period
import ru.tracker.daily.util.getFakeWeekDays
import ru.tracker.daily.presentation.daily.State
import ru.tracker.daily.presentation.create.block.GoalBlock
import ru.tracker.daily.presentation.create.block.MainInfoBlock
import ru.tracker.daily.presentation.create.picker.ColorPicker
import ru.tracker.daily.presentation.create.picker.GoalTypePicker
import ru.tracker.daily.presentation.create.picker.RepeatDaysPicker
import ru.tracker.daily.presentation.create.picker.StartDatePicker
import ru.tracker.daily.util.toDay
import java.time.DayOfWeek
import java.time.LocalDate

@Composable
fun CreateTaskScreen(
    onSave: (CreateTaskRequest) -> Unit,
    onClose: () -> Unit
) {
    var emoji by remember { mutableStateOf("🎯") }
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var color by remember { mutableStateOf(Color.Blue) }
    var goal by remember { mutableStateOf("") }
    var goalType by remember { mutableStateOf(GoalType.NONE) }
    var period by remember { mutableStateOf(Period.DAY) }
    var repeatDays by remember { mutableStateOf(emptySet<DayOfWeek>()) }
    var startDate by remember { mutableStateOf(LocalDate.now()) }

    val scroll = rememberScrollState()

    var isShowColorPicker by remember { mutableStateOf(false) }
    var isShowGoalTypePicker by remember { mutableStateOf(false) }
    var isShowRepeatPicker by remember { mutableStateOf(false) }
    var isShowStartDatePicker by remember { mutableStateOf(false) }

    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Toolbar(
            onSave = {
                error = when {
                    name.isEmpty() -> "Введите название"
                    goal.isEmpty() -> "Введите количество"
                    goalType == GoalType.NONE -> "Введите ед. изм."
                    else -> ""
                }
                if (error.isEmpty()) onSave(
                    CreateTaskRequest(
                        icon = emoji,
                        title = name,
                        description = description,
                        color = color,

                        goal = goal.toInt(),
                        goalType = goalType,

                        period = period,
                        repeat = repeatDays,
                        startDate = startDate
                    )
                )
            },
            onClose = onClose
        )

        ColorPicker(
            isShow = isShowColorPicker,
            onColorSelected = {
                color = it
                isShowColorPicker = false
            },
            onDismiss = { isShowColorPicker = false }
        )

        GoalTypePicker(
            isShow = isShowGoalTypePicker,
            onGoalTypeSelected = {
                goalType = it
                isShowGoalTypePicker = false
            },
            onDismiss = { isShowGoalTypePicker = false }
        )

        StartDatePicker(
            isShow = isShowStartDatePicker,
            onDateSelected = {
                startDate = it
                isShowStartDatePicker = false
            },
            onDismiss = { isShowStartDatePicker = false }
        )

        RepeatDaysPicker(
            isShow = isShowRepeatPicker,
            days = repeatDays,
            onDaysSelected = {
                repeatDays = it
                isShowRepeatPicker = false
            },
            onDismiss = { isShowRepeatPicker = false }
        )

        Column(modifier = Modifier.verticalScroll(scroll)) {
            MainInfoBlock(
                emoji = emoji,
                name = name,
                description = description,
                color = color,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .padding(top = 16.dp),
                onEmojiChange = { emoji = it },
                onNameChange = { name = it },
                onDescriptionChange = { description = it },
                onColorClick = { isShowColorPicker = true }
            )

            GoalBlock(
                goal = goal,
                goalType = goalType,
                days = repeatDays,
                startDate = startDate,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .padding(top = 16.dp),
                onGoalChange = { goal = it },
                onGoalTypeClick = { isShowGoalTypePicker = true },
                onRepeatClick = { isShowRepeatPicker = true },
                onStartDateClick = { isShowStartDatePicker = true }
            )

            Text(
                text = error,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                color = Color.Red,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun Toolbar(
    onSave: () -> Unit,
    onClose: () -> Unit
) {
    Row(
        modifier = Modifier.padding(8.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Default.KeyboardArrowLeft,
            tint = Color.White,
            modifier = Modifier.noRippleClickable(onClose),
            contentDescription = null
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "Сохранить",
            modifier = Modifier.noRippleClickable(onSave)
        )
    }
}

@Composable
@AllPreviews
private fun CreateTaskPreview(
    @PreviewParameter(CreateTaskPreviewParamProvider::class) state: State
) {
    ThreadTheme {
        CreateTaskScreen({}, {})
    }
}

private class CreateTaskPreviewParamProvider : PreviewParameterProvider<State> {

    override val values: Sequence<State> = sequenceOf(
        State(
            title = "Сегодня",
            selectedDay = LocalDate.now().toDay(),
            days = getFakeWeekDays()
        )
    )
}
