package ru.tracker.daily

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import ru.tracker.daily.data.DailyRepository

val dailyModule = module {
    singleOf(::DailyRepository)
}