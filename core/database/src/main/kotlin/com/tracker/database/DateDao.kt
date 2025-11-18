package com.tracker.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.tracker.database.enity.DayEntity
import com.tracker.database.enity.MonthEntity
import com.tracker.database.enity.TaskEntity
import com.tracker.database.enity.TaskWithDateEntity
import com.tracker.database.enity.YearEntity
import com.tracker.database.table.DayTable
import com.tracker.database.table.MonthTable
import com.tracker.database.table.YearTable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.util.UUID

@Dao
interface DateDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertYear(year: YearTable): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMonth(month: MonthTable): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDay(day: DayTable): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateDay(day: DayTable)

    @Update
    suspend fun updateTasks(tasks: List<TaskEntity>)

    @Query("DELETE FROM task_table WHERE id = :taskId")
    suspend fun deleteTaskById(taskId: Int)

    @Query("DELETE FROM task_table WHERE seriesId = :seriesId")
    suspend fun deleteAllTasksInSeries(seriesId: String)

    @Query("SELECT * FROM task_table WHERE id = :id LIMIT 1")
    suspend fun getTaskById(id: Int): TaskEntity?

    /**
     * Обновляет и сам день, и список задач внутри него.
     * Внутри @Transaction гарантирует, что обновления
     * пройдут атомарно.
     */
    @Transaction
    suspend fun updateDayEntity(dayEntity: DayEntity) {
        // Сначала обновляем поля DayTable
        updateDay(dayEntity.day)
        // Затем обновляем все TaskEntity из списка
        updateTasks(dayEntity.tasks)
    }

    // --------------------
    // YEAR
    // --------------------

    /** Все года */
    @Query("SELECT * FROM year_table ORDER BY year")
    suspend fun getYears(): List<YearTable>

    /** Иерархия: год → месяцы → дни → задачи */
    @Transaction
    @Query("SELECT * FROM year_table WHERE year = :year")
    suspend fun getFullYear(year: Int): YearEntity?

    // --------------------
    // MONTH
    // --------------------

    /** Иерархия: месяц → дни → задачи */
    @Transaction
    @Query(
        """
      SELECT m.*
      FROM month_table AS m
      INNER JOIN year_table AS y ON m.yearId = y.id
      WHERE y.year = :year
        AND m.monthNum = :monthNum
      LIMIT 1
    """
    )
    suspend fun getMonth(
        year: Int,
        monthNum: Int
    ): MonthEntity?

    // --------------------
    // DAY
    // --------------------

    @Query("SELECT * FROM day_table WHERE id = :id")
    suspend fun getDayById(id: Int): DayEntity

    /**
     * Иерархия: день → задачи
     */
    @Transaction
    @Query(
        """
      SELECT d.*
      FROM day_table AS d
      INNER JOIN month_table AS m ON d.monthId = m.id
      INNER JOIN year_table  AS y ON m.yearId = y.id
      WHERE y.year = :year
        AND m.monthNum = :monthNum
        AND d.dayNum = :dayNum
      LIMIT 1
    """
    )
    suspend fun getDay(
        year: Int,
        monthNum: Int,
        dayNum: Int
    ): DayEntity?

    /**
     * Вернуть все дни, у которых date (yyyy-MM-dd) между :start и :end (включительно).
     */
    @Transaction
    @Query(
        """
      SELECT d.*
      FROM day_table AS d
      WHERE d.date BETWEEN :start AND :end
      ORDER BY d.date
    """
    )
    fun getDaysBetween(
        start: LocalDate,
        end: LocalDate
    ): Flow<List<DayEntity>>

    // --------------------
    // HELPER
    // --------------------

    /** Создание текущего года */
    @Transaction
    suspend fun populateYearWithMonthsAndDays(yearValue: Int) {
        // 1) Вставляем год
        val yearId = insertYear(YearTable(year = yearValue))

        // 2) Вставляем месяцы
        val monthIds = (1..12).map { monthNum ->
            MonthTable(yearId = yearId.toInt(), monthNum = monthNum)
        }.map { month ->
            insertMonth(month)
        }

        // 3) Вставляем дни
        val days = mutableListOf<DayTable>()
        monthIds.forEachIndexed { index, monthId ->
            val monthNum = index + 1
            val length = YearMonth.of(yearValue, monthNum).lengthOfMonth()
            (1..length).forEach { dayNum ->
                days += DayTable(
                    monthId = monthId.toInt(),
                    dayNum = dayNum,
                    date = LocalDate.of(yearValue, monthNum, dayNum)
                )
            }
        }
        days.forEach { insertDay(it) }
    }

    /** Добавления задач в выбранные дни недели */
    @Transaction
    suspend fun addTaskToSelectedDaysOfRestOfYear(
        icon: String,
        title: String,
        description: String,
        color: String,
        goal: Int,
        goalType: String,
        selectedDays: Set<DayOfWeek>,
        startDate: LocalDate,
    ): List<Long> {

        // 1) Генерируем seriesId ДЛЯ ВСЕГО ЦИКЛА
        val seriesId = UUID.randomUUID().toString()

        val lastDayOfYear = LocalDate.of(startDate.year, 12, 31)

        // 2. Достаём из БД все DayTable от startDate до lastDayOfYear
        val days = getDaysBetween(start = startDate, end = lastDayOfYear).first()

        // 3. Фильтруем дни по выбранным дням недели
        val filteredDays = if (selectedDays.isEmpty()) {
            days.filter { it.day.date == startDate }
        } else {
            days.filter { selectedDays.contains(it.day.date.dayOfWeek) }
        }

        // 4. Для каждого отфильтрованного дня создаём и вставляем задачу
        val insertedIds = mutableListOf<Long>()
        for (day in filteredDays) {
            val task = TaskEntity(
                dayId = day.day.id,
                icon = icon,
                title = title,
                description = description,
                color = color,
                progress = 0,
                goal = goal,
                goalType = goalType,
                seriesId = seriesId,
            )
            insertedIds += insertTask(task)
        }

        return insertedIds
    }

    /** Возвращает все экземпляры задачи от даты старта до текущего дня - необходимо для подсчета - СТРИКА */
    @Transaction
    @Query(
        """
        SELECT t.*, d.date
        FROM task_table AS t
        INNER JOIN day_table AS d ON t.dayId = d.id
        WHERE t.seriesId = :seriesId
        ORDER BY d.date ASC
    """
    )
    suspend fun getTasksOfSeries(seriesId: String): List<TaskWithDateEntity>
}
