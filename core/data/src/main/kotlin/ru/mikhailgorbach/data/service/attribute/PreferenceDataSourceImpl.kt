package ru.mikhailgorbach.data.service.attribute

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import ru.mikhailgorbach.model.preference.PreferenceField
import ru.mikhailgorbach.store.PreferencesStore
import javax.inject.Inject

class PreferenceDataSourceImpl @Inject constructor(
    private val preferencesStore: PreferencesStore
) : PreferenceDataSource {

    override suspend fun <T> update(block: () -> PreferenceField<T>, value: T?): Result<Unit> {
        preferencesStore.update(block, value)
        return Result.success(Unit)
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T> getValue(key: String, field: PreferenceField<T>): Flow<Result<T>> {
        return with(preferencesStore) {
            when (field) {
                is PreferenceField.BooleanField -> {
                    getValue(booleanPreferencesKey(key)).map { result ->
                        result.map { it as T }
                    }
                }
                is PreferenceField.StringField -> {
                    getValue(stringPreferencesKey(key)).map { result ->
                        result.map { it as T }
                    }
                }
                is PreferenceField.IntField -> {
                    getValue(intPreferencesKey(key)).map { result ->
                        result.map { it as T }
                    }
                }
                is PreferenceField.FloatField -> {
                    getValue(floatPreferencesKey(key)).map { result ->
                        result.map { it as T }
                    }
                }
                is PreferenceField.DoubleField -> {
                    getValue(doublePreferencesKey(key)).map { result ->
                        result.map { it as T }
                    }
                }
                is PreferenceField.LongField -> {
                    getValue(longPreferencesKey(key)).map { result ->
                        result.map { it as T }
                    }
                }
                else -> flowOf(Result.failure(IllegalArgumentException("Unsupported type")))
            }
        }
    }

}