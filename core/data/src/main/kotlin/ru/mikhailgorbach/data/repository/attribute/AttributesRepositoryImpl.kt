package ru.mikhailgorbach.data.repository.attribute

import ru.mikhailgorbach.data.service.attribute.PreferenceDataSource
import ru.mikhailgorbach.model.preference.PreferenceField
import ru.mikhailgorbach.model.result.ThreadResult
import javax.inject.Inject

class AttributesRepositoryImpl @Inject constructor(
    private val datasource: PreferenceDataSource
) : AttributesRepository {

    override suspend fun loadAttributes(): ThreadResult<Unit> {
        return ThreadResult.Success(Unit)
    }

    private suspend fun <T> PreferenceField<out Any>.updateValue(value: T?): Result<Unit> {
        @Suppress("UNCHECKED_CAST")
        val field = this as PreferenceField<T>
        return datasource.update({ field }, value)
    }

}