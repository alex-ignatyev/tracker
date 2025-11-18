package com.tracker.database.enity

import androidx.room.Embedded
import androidx.room.Relation
import com.tracker.database.table.DayTable

data class DayEntity(
    @Embedded val day: DayTable,
    @Relation(
        parentColumn = "id",
        entityColumn = "dayId"
    )
    val tasks: List<TaskEntity>
)
