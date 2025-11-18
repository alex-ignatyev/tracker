package ru.mikhailgorbach.thread.activity

import ru.mikhailgorbach.base.mvi.BaseEffect
import ru.mikhailgorbach.base.mvi.BaseIntent
import ru.mikhailgorbach.base.mvi.BaseState

internal interface Intent : BaseIntent {
    data object OnStart : Intent
}

internal data class State(val unit: Unit = Unit) : BaseState

internal interface Effect : BaseEffect