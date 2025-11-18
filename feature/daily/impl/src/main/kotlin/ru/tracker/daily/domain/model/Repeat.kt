package ru.tracker.daily.domain.model

sealed interface Repeat {
    data object Daily : Repeat
}
