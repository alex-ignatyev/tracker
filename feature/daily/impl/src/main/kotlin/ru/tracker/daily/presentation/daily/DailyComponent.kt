package ru.tracker.daily.presentation.daily

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import org.koin.core.component.inject
import ru.mikhailgorbach.base.BaseComponent
import ru.tracker.daily.data.DailyRepository
import ru.tracker.daily.util.CreateTaskRequest
import ru.tracker.daily.util.Day
import ru.tracker.daily.util.Task
import ru.tracker.daily.util.daysBetween
import ru.tracker.daily.util.toDay
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

interface DailyComponent {

    val state: Value<State>
    fun handleIntent(intent: Intent)
}

class DailyComponentImpl(
    componentContext: ComponentContext,
    private val openTask: (id: Int) -> Unit
) : BaseComponent<Nothing>(componentContext), DailyComponent {

    private val repo: DailyRepository by inject()

    init {
        handleOnStart()
    }

    private val _state = MutableValue(State())
    override val state: Value<State>
        get() = _state

    override fun handleIntent(intent: Intent) {
        when (intent) {
            is Intent.OnStart -> handleOnStart()
            is Intent.OpenTask -> handleOpenTask(intent.task.id)
            is Intent.SelectDay -> handleSelectDay(intent.day)
            is Intent.CreateTask -> handleCreateTask(intent.createTaskRequest)
            is Intent.UpdateTask -> handleUpdateTask(intent.task)
        }
    }

    private fun handleOpenTask(id: Int) {
        openTask(id)
    }

    private fun handleOnStart() {
        repo.getCurrentWeekWithTasks().onEach { days ->
            val selectedDay = _state.value.selectedDay ?: LocalDate.now().toDay()
            val newSelected = days.find { it.fullDate == selectedDay.fullDate } ?: return@onEach
            _state.update {
                it.copy(
                    title = getTitle(newSelected),
                    selectedDay = newSelected,
                    days = days
                )
            }
        }.launchIn(scope)
    }

    private fun handleSelectDay(day: Day?) {
        val selectedDay = day ?: _state.value.days.find { it.fullDate == LocalDate.now() } ?: return
        _state.update {
            it.copy(
                title = getTitle(selectedDay),
                selectedDay = selectedDay
            )
        }
    }

    private fun handleCreateTask(task: CreateTaskRequest) {
        scope.launch {
            repo.addTasksForRestOfYear(task)
        }
    }

    private fun handleUpdateTask(task: Task) {
        scope.launch {
            val dayId = _state.value.selectedDay?.dayId ?: return@launch
            repo.updateTask(dayId, task)
        }
    }

    private fun getTitle(day: Day): String {
        val today = LocalDate.now()
        return when {
            daysBetween(today, day.fullDate) == 0 -> "Сегодня"
            daysBetween(today, day.fullDate) == -1 -> "Вчера"
            else -> day.fullDate.format(DateTimeFormatter.ofPattern("d MMMM", Locale.getDefault()))
        }
    }
}