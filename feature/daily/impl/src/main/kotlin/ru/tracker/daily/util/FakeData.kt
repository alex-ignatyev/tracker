package ru.tracker.daily.util

import androidx.compose.ui.graphics.Color
import ru.mikhailgorbach.utils.extension.getLocalizedDayOfWeekName
import ru.tracker.daily.domain.model.GoalType
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

fun getFakeWeekDays(): List<Day> {
    val today = LocalDate.now()
    val monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))

    return (0L..6L).map { offset ->
        val currentDate = monday.plusDays(offset)
        Day(
            dayId = offset.toInt(),
            fullDate = currentDate,
            dayOfWeek = currentDate.getLocalizedDayOfWeekName(),
            date = currentDate.dayOfMonth,
            tasks = getFakeTasks()
        )
    }
}

fun getFakeTasks(): List<Task> {
    return listOf(
        Task(
            id = 0,
            icon = "\uD83E\uDD38\u200D♂\uFE0F",
            title = "Зарядка",
            description = "Описание 1",
            color = Color.Red,
            progress = 1,
            goal = 1,
            goalType = GoalType.COUNT,
        ),
        Task(
            id = 1,
            icon = "\uD83E\uDD57",
            title = "Покушать",
            description = "",
            color = Color.Green,
            progress = 2,
            goal = 3,
            goalType = GoalType.COUNT,
        ),
        Task(
            id = 2,
            icon = "\uD83C\uDFBA",
            title = "Попеть",
            description = "Описание 1",
            color = Color.Blue,
            progress = 0,
            goal = 1,
            goalType = GoalType.COUNT,
        ),
        Task(
            id = 3,
            icon = "\uD83D\uDE97",
            title = "ПДД",
            description = "Описание 1",
            color = Color.Magenta,
            progress = 0,
            goal = 3,
            goalType = GoalType.COUNT,
        ),
        Task(
            id = 4,
            icon = "\uD83D\uDCDA",
            title = "Чтение",
            description = "Описание 1",
            color = Color.Yellow,
            progress = 1,
            goal = 1,
            goalType = GoalType.COUNT,
        ),
    )
}
