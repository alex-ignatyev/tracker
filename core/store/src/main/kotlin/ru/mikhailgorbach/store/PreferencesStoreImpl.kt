package ru.mikhailgorbach.store

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import ru.mikhailgorbach.model.preference.PreferenceField
import timber.log.Timber
import javax.inject.Inject

private const val PREFERENCES_STORE = "preferences_store"

internal class PreferencesStoreImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : PreferencesStore {

    private val Context.dataStore by preferencesDataStore(name = PREFERENCES_STORE)

    override suspend fun <T> update(block: () -> PreferenceField<T>, value: T?) {
        context.dataStore.edit { prefs ->
            val field = block()
            prefs[field.prefKey] = value ?: field.defaultValue
        }
    }

    override fun <T> getValue(prefsKey: Preferences.Key<T>): Flow<Result<T?>> {
        return context.dataStore.data.catch { throwable ->
            Timber.e(throwable)
        }.map { prefs ->
            if (prefs.contains(prefsKey)) {
                Result.success(prefs[prefsKey])
            } else {
                Result.failure(PreferenceFieldNotFoundedException())
            }
        }
    }

    class PreferenceFieldNotFoundedException : Exception("No field with associated prefsKey")

}