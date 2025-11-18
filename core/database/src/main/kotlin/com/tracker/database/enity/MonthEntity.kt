package com.tracker.database.enity

import androidx.room.Embedded
import androidx.room.Relation
import com.tracker.database.table.DayTable
import com.tracker.database.table.MonthTable

data class MonthEntity(
    @Embedded val month: MonthTable,
    @Relation(
        entity = DayTable::class,
        parentColumn = "id",
        entityColumn = "monthId"
    )
    val days: List<DayEntity>
)
