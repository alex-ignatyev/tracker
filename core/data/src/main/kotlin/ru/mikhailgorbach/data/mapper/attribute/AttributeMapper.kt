package ru.mikhailgorbach.data.mapper.attribute

import ru.mikhailgorbach.data.model.response.attribute.AttributesResponse
import ru.mikhailgorbach.data.model.response.attribute.AttributesResponse.Data.AttributeResponse.AttributeType.BOOLEAN
import ru.mikhailgorbach.data.model.response.attribute.AttributesResponse.Data.AttributeResponse.AttributeType.DOUBLE
import ru.mikhailgorbach.data.model.response.attribute.AttributesResponse.Data.AttributeResponse.AttributeType.FLOAT
import ru.mikhailgorbach.data.model.response.attribute.AttributesResponse.Data.AttributeResponse.AttributeType.INT
import ru.mikhailgorbach.data.model.response.attribute.AttributesResponse.Data.AttributeResponse.AttributeType.LONG
import ru.mikhailgorbach.data.model.response.attribute.AttributesResponse.Data.AttributeResponse.AttributeType.STRING
import ru.mikhailgorbach.model.preference.PreferenceField
import ru.mikhailgorbach.model.preference.PreferenceField.BooleanField
import ru.mikhailgorbach.model.preference.PreferenceField.DoubleField
import ru.mikhailgorbach.model.preference.PreferenceField.FloatField
import ru.mikhailgorbach.model.preference.PreferenceField.IntField
import ru.mikhailgorbach.model.preference.PreferenceField.LongField
import ru.mikhailgorbach.model.preference.PreferenceField.StringField

fun AttributesResponse.toModel(): List<PreferenceField<out Any>> {
    return data.attributes.map { response ->
        when (response.type) {
            BOOLEAN -> BooleanField(response.key, response.value.toBooleanStrict())
            STRING -> StringField(response.key, response.value)
            LONG -> LongField(response.key, response.value.toLong())
            INT -> IntField(response.key, response.value.toInt())
            DOUBLE -> DoubleField(response.key, response.value.toDouble())
            FLOAT -> FloatField(response.key, response.value.toFloat())
        }
    }
}