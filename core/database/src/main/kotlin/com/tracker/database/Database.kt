package com.tracker.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.tracker.database.enity.TaskEntity
import com.tracker.database.table.DayTable
import com.tracker.database.table.MonthTable
import com.tracker.database.table.YearTable

@Database(
    entities = [
        YearTable::class,
        MonthTable::class,
        DayTable::class,
        TaskEntity::class,
    ], version = 1
)
@TypeConverters(Converters::class)
abstract class Database : RoomDatabase() {

    abstract fun dailyDao(): DateDao
}