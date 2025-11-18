package ru.mikhailgorbach.utils.extension

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

fun LocalDate.getLocalizedDayOfWeekName(
    locale: Locale = Locale.getDefault()
): String = this.dayOfWeek.getDisplayName(TextStyle.SHORT, locale).replaceFirstChar { it.titlecase(Locale.ROOT) }.take(2)

fun DayOfWeek.getLocalizedDayOfWeekName(
    locale: Locale = Locale.getDefault()
): String = this.getDisplayName(TextStyle.SHORT, locale).replaceFirstChar { it.titlecase(Locale.ROOT) }.take(2)
