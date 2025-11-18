package ru.tracker.daily.data

import androidx.compose.ui.graphics.Color
import com.tracker.database.DateDao
import com.tracker.database.enity.DayEntity
import com.tracker.database.enity.TaskEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.mikhailgorbach.utils.extension.getLocalizedDayOfWeekName
import ru.tracker.daily.domain.model.GoalType
import ru.tracker.daily.util.CreateTaskRequest
import ru.tracker.daily.util.Day
import ru.tracker.daily.util.Task
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

class DailyRepository(
    private val dao: DateDao,
) {

    fun getCurrentWeekWithTasks(): Flow<List<Day>> {
        // вычислим границы недели
        val today = LocalDate.now()
        val monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        val sunday = monday.plusDays(6)
        return dao
            .getDaysBetween(start = monday, end = sunday)
            .map { it.toDays() }
    }

    suspend fun addTasksForRestOfYear(task: CreateTaskRequest) {
        dao.addTaskToSelectedDaysOfRestOfYear(
            icon = task.icon,
            title = task.title,
            description = task.description,
            color = task.color.value.toString(),
            goal = task.goal,
            goalType = task.goalType.name,
            selectedDays = task.repeat,
            startDate = task.startDate
        )
    }

    suspend fun updateTask(dayId: Int, task: Task) {
        val day = dao.getDayById(dayId)
        val newDay = day.withUpdatedTask(task)
        dao.updateDayEntity(newDay)
    }

    suspend fun deleteTaskById(id: Int) {
        dao.deleteTaskById(id)
    }

    suspend fun deleteAllTasksInSeries(seriesId: String?) {
        dao.deleteAllTasksInSeries(seriesId.orEmpty())
    }

    suspend fun getTaskById(id: Int): Task {
        return dao.getTaskById(id)?.toDomain(::calculateTaskStreak) ?: throw Exception("Task is null")
    }

    private fun DayEntity.withUpdatedTask(updatedTask: Task): DayEntity =
        copy(tasks = tasks.map { if (it.id == updatedTask.id) it.copy(progress = updatedTask.progress) else it })

    private suspend fun calculateTaskStreak(taskEntity: TaskEntity): Int {
        val today = LocalDate.now()

        val allTasks = dao.getTasksOfSeries(
            seriesId = taskEntity.seriesId.orEmpty()
        )

        if (allTasks.isEmpty()) return 0

        // Считаем стрик с конца (от последней выполненной задачи)
        var streak = 0
        for (taskWithDate in allTasks.sortedByDescending { it.date }) {
            val isDone = taskWithDate.task.progress >= taskWithDate.task.goal

            // если это сегодняшний день и задача не выполнена — пропускаем
            if (taskWithDate.date == today && !isDone) continue

            if (isDone) streak++
            else break // первая невыполненная задача назад во времени — обрывает стрик
        }

        return streak
    }

    suspend fun TaskEntity.toDomain(
        calculateStreak: suspend (TaskEntity) -> Int
    ): Task = Task(
        id = id,
        dayId = dayId,
        icon = icon,
        title = title,
        description = description,
        color = Color(color.toULong()),
        progress = progress,
        goal = goal,
        goalType = GoalType.valueOf(goalType),
        streak = calculateStreak(this)
    )

    private suspend fun List<DayEntity>.toDays(): List<Day> {
        return this.map {
            val date = it.day.date
            Day(
                dayId = it.day.id,
                fullDate = date,
                dayOfWeek = date.getLocalizedDayOfWeekName(),
                date = date.dayOfMonth,
                tasks = it.tasks.map { task ->
                    val streak = calculateTaskStreak(task)
                    Task(
                        id = task.id,
                        dayId = it.day.id,
                        seriesId = task.seriesId,
                        icon = task.icon,
                        title = task.title,
                        description = task.description,
                        color = Color(task.color.toULong()),
                        progress = task.progress,
                        goal = task.goal,
                        goalType = GoalType.valueOf(task.goalType),
                        streak = streak
                    )
                },
                isDone = it.tasks.isNotEmpty() && it.tasks.all { it.progress == it.goal }
            )
        }
    }
}