package com.tracker.database.di

import androidx.room.Room
import com.tracker.database.Database
import com.tracker.database.DateDao
import org.koin.dsl.module

val databaseModule = module {

    single<DateDao> {
        val db = Room.databaseBuilder(get(), Database::class.java, "tracker-database").build()
        db.dailyDao()
    }
}
