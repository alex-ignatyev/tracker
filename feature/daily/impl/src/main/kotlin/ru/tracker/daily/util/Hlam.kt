package ru.tracker.daily.util

import androidx.compose.ui.graphics.Color
import ru.mikhailgorbach.utils.extension.getLocalizedDayOfWeekName
import ru.tracker.daily.domain.model.GoalType
import ru.tracker.daily.domain.model.Period
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// TODO Вынести в общий модуль
data class Day(
    val dayId: Int,
    val fullDate: LocalDate,
    val dayOfWeek: String,
    val date: Int,
    val tasks: List<Task> = emptyList(),

    val isDone: Boolean = false
)

data class Task(
    val id: Int = 0,
    val dayId: Int = 0,
    val seriesId: String = "",
    val icon: String,
    val title: String,
    val description: String,
    val color: Color,

    val progress: Int,
    val goal: Int,
    val goalType: GoalType,
    val streak: Int = 0
)

data class CreateTaskRequest(
    val icon: String,
    val title: String,
    val description: String,
    val color: Color,

    val goal: Int,
    val goalType: GoalType,

    val period: Period,
    val repeat: Set<DayOfWeek>,
    val startDate: LocalDate,
)

/** -------------------------------------------------- */

fun LocalDate.toDay(): Day {
    return Day(
        dayId = 0,
        fullDate = this,
        dayOfWeek = this.getLocalizedDayOfWeekName(),
        date = this.dayOfMonth
    )
}

fun daysBetween(start: LocalDate, end: LocalDate) = ChronoUnit.DAYS.between(start, end).toInt()


