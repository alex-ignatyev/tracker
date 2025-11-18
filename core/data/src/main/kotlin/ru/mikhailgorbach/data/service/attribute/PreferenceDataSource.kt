package ru.mikhailgorbach.data.service.attribute

import kotlinx.coroutines.flow.Flow
import ru.mikhailgorbach.model.preference.PreferenceField

interface PreferenceDataSource {

    suspend fun <T> update(block: () -> PreferenceField<T>, value: T?): Result<Unit>

    fun <T> getValue(key: String, field: PreferenceField<T>): Flow<Result<T>>

}