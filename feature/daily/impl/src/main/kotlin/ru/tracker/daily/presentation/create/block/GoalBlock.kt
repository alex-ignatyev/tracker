package ru.tracker.daily.presentation.create.block

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable
import ru.mikhailgorbach.utils.extension.getLocalizedDayOfWeekName
import ru.tracker.daily.domain.model.GoalType
import ru.tracker.daily.util.getFakeWeekDays
import ru.tracker.daily.presentation.daily.State
import ru.tracker.daily.util.toDay
import java.time.DayOfWeek
import java.time.DayOfWeek.MONDAY
import java.time.DayOfWeek.THURSDAY
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
internal fun GoalBlock(
    goal: String,
    goalType: GoalType,
    days: Set<DayOfWeek>,
    startDate: LocalDate,
    modifier: Modifier = Modifier,
    onRepeatClick: () -> Unit,
    onStartDateClick: () -> Unit,
    onGoalTypeClick: () -> Unit,
    onGoalChange: (String) -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        Column {
            Duration()
            Spacer(modifier = Modifier.padding(top = 4.dp))
            Repeat(
                days = days,
                onRepeatClick = onRepeatClick
            )
            Spacer(modifier = Modifier.padding(top = 4.dp))
            StartDate(startDate, onStartDateClick)
            Spacer(modifier = Modifier.padding(top = 4.dp))
            Goal(
                goal = goal,
                goalType = goalType,
                onGoalChange = onGoalChange,
                onGoalTypeClick = onGoalTypeClick
            )
        }
    }
}

@Composable
private fun Duration() {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Период",
            modifier = Modifier,
            style = TextStyle(
                color = Color.Gray.copy(alpha = 0.6f),
                fontWeight = FontWeight.W600,
            )
        )
        Box(
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                tint = Color.Gray.copy(alpha = 0.6f),
                modifier = Modifier
                    .padding(start = 4.dp)
                    .size(12.dp),
                contentDescription = null
            )
        }
        Text(
            text = "День",
            style = TextStyle(
                color = Color.Gray.copy(alpha = 0.6f),
                fontSize = 12.sp
            )
        )
        Icon(
            imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight,
            tint = Color.Gray.copy(alpha = 0.6f),
            modifier = Modifier,
            contentDescription = null
        )
    }
}

@Composable
private fun Repeat(
    days: Set<DayOfWeek>,
    onRepeatClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Повторения",
            modifier = Modifier.weight(1f),
            style = TextStyle(
                color = Color.DarkGray,
                fontWeight = FontWeight.W600,
            )
        )
        Text(
            text = getDaysTitle(days),
            modifier = Modifier.noRippleClickable(onRepeatClick),
            style = TextStyle(
                color = Color.White,
                fontSize = 12.sp
            )
        )
        Icon(
            imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight,
            tint = Color.White,
            modifier = Modifier,
            contentDescription = null
        )
    }
}

@Composable
private fun StartDate(
    date: LocalDate,
    onStartDateClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Дата начала",
            modifier = Modifier.weight(1f),
            style = TextStyle(
                color = Color.DarkGray,
                fontWeight = FontWeight.W600,
            )
        )
        Text(
            text = if (date == LocalDate.now()) "Сегодня" else date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")),
            modifier = Modifier.noRippleClickable(onStartDateClick),
            style = TextStyle(
                color = Color.White,
                fontSize = 12.sp
            )
        )
        Icon(
            imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight,
            tint = Color.White,
            modifier = Modifier,
            contentDescription = null
        )
    }
}

@Composable
private fun Goal(
    goal: String,
    goalType: GoalType,
    onGoalChange: (String) -> Unit,
    onGoalTypeClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Цель",
            modifier = Modifier.weight(1f),
            style = TextStyle(
                color = Color.DarkGray,
                fontWeight = FontWeight.W600,
            )
        )
        BasicTextField(
            value = goal,
            modifier = Modifier
                .width(if (goal.isEmpty()) 56.dp else 36.dp)
                .padding(start = 4.dp, end = 4.dp),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .background(
                            color = Color.DarkGray,
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (goal.isEmpty()) Text(
                        text = "кол-во",
                        maxLines = 1,
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center,
                        )
                    )
                    innerTextField()
                }
            },
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 12.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            onValueChange = {
                onGoalChange(it)
            }
        )
        Text(
            text = "/",
            modifier = Modifier.padding(end = 8.dp),
            style = TextStyle(
                color = Color.White,
                fontSize = 12.sp
            )
        )
        Text(
            text = if (goalType == GoalType.NONE) "ед. изм." else goalType.name,
            modifier = Modifier
                .padding(end = 8.dp)
                .background(
                    color = Color.DarkGray,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(horizontal = 4.dp)
                .noRippleClickable { onGoalTypeClick() },
            style = TextStyle(
                color = Color.White.copy(alpha = 0.6f),
                fontSize = 12.sp
            )
        )
        Text(
            text = "/ день",
            modifier = Modifier.padding(end = 8.dp),
            style = TextStyle(
                color = Color.White,
                fontSize = 12.sp
            )
        )
    }
}

private fun getDaysTitle(
    days: Set<DayOfWeek>
): String {
    return when (days.size) {
        7 -> "Ежедневно"
        in 1..6 -> days.joinToString { it.getLocalizedDayOfWeekName() }
        else -> "Только сегодня"
    }
}

@Composable
@AllPreviews
private fun GoalBlockPreview(
    @PreviewParameter(GoalBlockPreviewParamProvider::class) state: State
) {
    ThreadTheme {
        GoalBlock(
            goal = "",
            goalType = GoalType.NONE,
            days = setOf(MONDAY, THURSDAY),
            startDate = LocalDate.now(),
            modifier = Modifier,
            onGoalChange = {},
            onGoalTypeClick = {},
            onRepeatClick = {},
            onStartDateClick = {}
        )
    }
}

private class GoalBlockPreviewParamProvider : PreviewParameterProvider<State> {

    override val values: Sequence<State> = sequenceOf(
        State(
            title = "Сегодня",
            selectedDay = LocalDate.now().toDay(),
            days = getFakeWeekDays()
        )
    )
}
