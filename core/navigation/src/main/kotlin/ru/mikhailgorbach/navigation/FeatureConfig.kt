package ru.mikhailgorbach.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface FeatureConfig {

    @Serializable
    data object Daily : FeatureConfig
}
