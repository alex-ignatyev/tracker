package ru.mikhailgorbach.attribute.base

import ru.mikhailgorbach.model.preference.PreferenceField

sealed interface AttributeField<T> : PreferenceField<T> {

    suspend fun getValue(): T?

    open class StringField(
        key: String,
        defaultValue: String,
        private val provider: AttributeProvider
    ) : PreferenceField.StringField(key, defaultValue), AttributeField<String> {

        override suspend fun getValue() = provider.getValue(this) ?: defaultValue

    }

    open class IntField(
        key: String,
        defaultValue: Int,
        private val provider: AttributeProvider
    ) : PreferenceField.IntField(key, defaultValue), AttributeField<Int> {

        override suspend fun getValue() = provider.getValue(this) ?: defaultValue

    }

    open class DoubleField(
        key: String,
        defaultValue: Double,
        private val provider: AttributeProvider
    ) : PreferenceField.DoubleField(key, defaultValue), AttributeField<Double> {

        override suspend fun getValue() = provider.getValue(this) ?: defaultValue

    }

    open class BooleanField(
        key: String,
        defaultValue: Boolean,
        private val provider: AttributeProvider
    ) : PreferenceField.BooleanField(key, defaultValue), AttributeField<Boolean> {

        override suspend fun getValue() = provider.getValue(this) ?: defaultValue

    }

    open class FloatField(
        key: String,
        defaultValue: Float,
        private val provider: AttributeProvider
    ) : PreferenceField.FloatField(key, defaultValue), AttributeField<Float> {

        override suspend fun getValue() = provider.getValue(this) ?: defaultValue

    }

    open class LongField(
        key: String,
        defaultValue: Long,
        private val provider: AttributeProvider
    ) : PreferenceField.LongField(key, defaultValue), AttributeField<Long> {

        override suspend fun getValue() = provider.getValue(this) ?: defaultValue

    }

}