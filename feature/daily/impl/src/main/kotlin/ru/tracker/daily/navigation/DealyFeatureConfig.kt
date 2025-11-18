package ru.tracker.daily.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface DealyFeatureConfig {

    @Serializable
    data object Daily : DealyFeatureConfig

    @Serializable
    data class Task(val id: Int) : DealyFeatureConfig
}
