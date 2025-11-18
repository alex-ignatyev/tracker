package ru.mikhailgorbach.store

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow
import ru.mikhailgorbach.model.preference.PreferenceField

interface PreferencesStore {

    suspend fun <T> update(block: () -> PreferenceField<T>, value: T?)

    fun <T> getValue(prefsKey: Preferences.Key<T>): Flow<Result<T?>>

}