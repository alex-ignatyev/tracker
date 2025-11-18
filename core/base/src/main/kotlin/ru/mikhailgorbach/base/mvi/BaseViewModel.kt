package ru.mikhailgorbach.base.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

abstract class BaseViewModel<Intent : BaseIntent, State : BaseState, Effect : BaseEffect> :
    ViewModel(),
    CoroutineScope {

    private val intent = MutableSharedFlow<Intent>()

    init {
        viewModelScope.launch {
            intent.collect { intent ->
                handleIntent(intent)
            }
        }
    }

    override val coroutineContext: CoroutineContext
        get() = viewModelScope.coroutineContext

    private val _uiState = MutableStateFlow(initState())
    val uiState = _uiState.asStateFlow()

    private val _uiEffect = MutableSharedFlow<Effect>()
    val uiEffect = _uiEffect.asSharedFlow()

    protected val currentState: State
        get() = uiState.value

    abstract fun initState(): State

    abstract fun handleIntent(intent: Intent)

    protected fun setState(state: State) {
        _uiState.update { state }
    }

    protected fun effect(action: () -> Effect) {
        _uiEffect.tryEmit(action())
    }

    protected fun launchOnMain(block: suspend CoroutineScope.() -> Unit) {
        launch(Dispatchers.Main) {
            block()
        }
    }

    fun intent(action: () -> Intent) = launch {
        intent.emit(action())
    }

}