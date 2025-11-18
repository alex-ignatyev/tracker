package ru.tracker.daily.presentation.daily

import ru.mikhailgorbach.base.mvi.BaseEffect
import ru.mikhailgorbach.base.mvi.BaseIntent
import ru.mikhailgorbach.base.mvi.BaseState
import ru.tracker.daily.util.CreateTaskRequest
import ru.tracker.daily.util.Day
import ru.tracker.daily.util.Task

data class State(
    val title: String = "",
    val selectedDay: Day? = null,
    val days: List<Day> = emptyList(),
) : BaseState

sealed interface Intent : BaseIntent {
    data object OnStart : Intent
    data class OpenTask(val task: Task) : Intent
    data class SelectDay(val day: Day?) : Intent
    data class CreateTask(val createTaskRequest: CreateTaskRequest) : Intent
    data class UpdateTask(val task: Task) : Intent
}

sealed interface Effect : BaseEffect
