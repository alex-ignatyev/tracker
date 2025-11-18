package com.tracker.database.enity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.tracker.database.table.DayTable

@Entity(
    tableName = "task_table",
    foreignKeys = [ForeignKey(
        entity = DayTable::class,
        parentColumns = ["id"],
        childColumns = ["dayId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("dayId")]
)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "dayId") val dayId: Int, // id родителя
    @ColumnInfo(name = "seriesId") val seriesId: String, // общий id всех повторяющихся задач
    @ColumnInfo(name = "icon", typeAffinity = ColumnInfo.TEXT) val icon: String,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "description") val description: String,
    @ColumnInfo(name = "color") val color: String,
    @ColumnInfo(name = "progress") val progress: Int,
    @ColumnInfo(name = "goal") val goal: Int,
    @ColumnInfo(name = "goalType") val goalType: String,
)
