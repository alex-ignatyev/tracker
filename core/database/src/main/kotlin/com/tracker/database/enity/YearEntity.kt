package com.tracker.database.enity

import androidx.room.Embedded
import androidx.room.Relation
import com.tracker.database.table.MonthTable
import com.tracker.database.table.YearTable

data class YearEntity(
    @Embedded val year: YearTable,
    @Relation(
        entity = MonthTable::class,
        parentColumn = "id",
        entityColumn = "yearId"
    )
    val months: List<MonthEntity>
)
