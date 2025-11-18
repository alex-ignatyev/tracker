package ru.tracker.daily.presentation.task

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.launch
import org.koin.core.component.inject
import ru.mikhailgorbach.base.BaseComponent
import ru.tracker.daily.data.DailyRepository
import ru.tracker.daily.util.Task

interface TaskComponent {

    val state: Value<State>
    fun handleIntent(intent: Intent)
}

class TaskComponentImpl(
    componentContext: ComponentContext,
    id: Int,
    private val onBack: () -> Unit
) : BaseComponent<Nothing>(componentContext), TaskComponent {

    private val repo: DailyRepository by inject()
    private val _state = MutableValue(State())
    override val state: Value<State>
        get() = _state

    init {
        handleOnStart(id)
    }

    override fun handleIntent(intent: Intent) {
        when (intent) {
            is Intent.OnStart -> handleOnStart(intent.id)
            is Intent.UpdateTask -> handleUpdateTask(intent.task)
            is Intent.OnBack -> onBack()
            is Intent.DeleteTask -> handleDeleteTask()
            is Intent.DeleteTaskInSeries -> handleDeleteTaskInSeries()
        }
    }

    private fun handleOnStart(id: Int) {
        scope.launch {
            runCatching {
                repo.getTaskById(id)
            }.onSuccess { task ->

                _state.update { state ->
                    state.copy(task = task)
                }
            }.onFailure {

            }
        }
    }

    private fun handleUpdateTask(newTask: Task) {
        scope.launch {
            val dayId = _state.value.task?.dayId ?: return@launch
            _state.update { it.copy(task = newTask) }
            repo.updateTask(dayId, newTask)
        }
    }

    private fun handleDeleteTask() {
        scope.launch {
            val taskId = _state.value.task?.id ?: return@launch
            repo.deleteTaskById(taskId)
        }
    }

    private fun handleDeleteTaskInSeries() {
        scope.launch {
            val seriesId = _state.value.task?.seriesId ?: return@launch
            repo.deleteAllTasksInSeries(seriesId)
        }
    }
}
