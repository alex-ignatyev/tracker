package com.tracker.database.table

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(
    tableName = "day_table",
    foreignKeys = [ForeignKey(
        entity = MonthTable::class,
        parentColumns = ["id"],
        childColumns = ["monthId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("monthId")]
)
data class DayTable(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "monthId") val monthId: Int, // id родителя
    @ColumnInfo(name = "dayNum") val dayNum: Int,
    @ColumnInfo(name = "date") val date: LocalDate,
)
