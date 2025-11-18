package ru.mikhailgorbach.thread.activity

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.mikhailgorbach.base.mvi.BaseViewModel

internal class MainViewModel() : BaseViewModel<Intent, State, Effect>() {

    init {
        intent { Intent.OnStart }
    }

    private val _keepSplashOn = MutableStateFlow(true)
    val keepSplashOn = _keepSplashOn.asStateFlow()

    override fun initState(): State = State()

    override fun handleIntent(intent: Intent) {
        when (intent) {
            is Intent.OnStart -> handleOnStart()
        }
    }

    private fun handleOnStart() {
        launch {
            _keepSplashOn.update { false }
        }
    }

}