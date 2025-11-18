package ru.mikhailgorbach.attribute.base

import kotlinx.coroutines.flow.first
import ru.mikhailgorbach.data.service.attribute.PreferenceDataSource
import javax.inject.Inject

class AttributeProviderImpl @Inject constructor(
    private val dataSource: PreferenceDataSource
) : AttributeProvider {

    override suspend fun <T> getValue(attributeField: AttributeField<T>): T? = dataSource
        .getValue(attributeField.key, attributeField)
        .first()
        .getOrNull()

}