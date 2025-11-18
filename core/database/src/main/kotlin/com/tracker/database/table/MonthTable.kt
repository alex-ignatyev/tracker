package com.tracker.database.table

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "month_table",
    foreignKeys = [ForeignKey(
        entity = YearTable::class,
        parentColumns = ["id"],
        childColumns = ["yearId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("yearId")]
)
data class MonthTable(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "yearId") val yearId: Int, // id родителя
    @ColumnInfo(name = "monthNum") val monthNum: Int,
)
