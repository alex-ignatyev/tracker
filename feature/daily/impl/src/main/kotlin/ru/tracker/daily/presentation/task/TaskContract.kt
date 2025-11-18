package ru.tracker.daily.presentation.task

import ru.mikhailgorbach.base.mvi.BaseEffect
import ru.mikhailgorbach.base.mvi.BaseIntent
import ru.mikhailgorbach.base.mvi.BaseState
import ru.tracker.daily.util.Task

data class State(
    val task: Task? = null
) : BaseState

sealed interface Intent : BaseIntent {
    data class OnStart(val id: Int) : Intent
    data class UpdateTask(val task: Task) : Intent
    data object OnBack : Intent
    data object DeleteTask : Intent
    data object DeleteTaskInSeries : Intent
}

sealed interface Effect : BaseEffect
