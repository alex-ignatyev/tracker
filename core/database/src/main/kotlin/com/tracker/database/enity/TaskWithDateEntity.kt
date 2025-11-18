package com.tracker.database.enity

import androidx.room.ColumnInfo
import androidx.room.Embedded
import java.time.LocalDate

/** Сущность для стрика - оптимизированное решенение*/
data class TaskWithDateEntity(
    @Embedded val task: TaskEntity,
    @ColumnInfo(name = "date") val date: LocalDate
)
