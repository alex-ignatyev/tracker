package ru.mikhailgorbach.model.preference

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

interface PreferenceField<T> {

    val key: String

    val prefKey: Preferences.Key<T>

    val defaultValue: T

    open class StringField(
        final override val key: String,
        final override val defaultValue: String
    ) : PreferenceField<String> {

        final override val prefKey: Preferences.Key<String> = stringPreferencesKey(key)
    }

    open class IntField(
        final override val key: String,
        final override val defaultValue: Int
    ) : PreferenceField<Int> {

        final override val prefKey: Preferences.Key<Int> = intPreferencesKey(key)
    }

    open class DoubleField(
        final override val key: String,
        final override val defaultValue: Double
    ) : PreferenceField<Double> {

        final override val prefKey: Preferences.Key<Double> = doublePreferencesKey(key)
    }

    open class BooleanField(
        final override val key: String,
        final override val defaultValue: Boolean
    ) : PreferenceField<Boolean> {

        final override val prefKey: Preferences.Key<Boolean> = booleanPreferencesKey(key)
    }

    open class FloatField(
        final override val key: String,
        final override val defaultValue: Float
    ) : PreferenceField<Float> {

        final override val prefKey: Preferences.Key<Float> = floatPreferencesKey(key)
    }

    open class LongField(
        final override val key: String,
        final override val defaultValue: Long
    ) : PreferenceField<Long> {

        final override val prefKey: Preferences.Key<Long> = longPreferencesKey(key)
    }

}