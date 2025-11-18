package ru.tracker.daily.navigation

import ru.tracker.daily.presentation.daily.DailyComponent
import ru.tracker.daily.presentation.task.TaskComponent

sealed class DealyFeatureScreen {
    data class Daily(val component: DailyComponent) : DealyFeatureScreen()
    data class Task(val component: TaskComponent) : DealyFeatureScreen()
}
