package ru.mikhailgorbach.attribute.base

interface AttributeProvider {

    suspend fun <T> getValue(attributeField: AttributeField<T>): T?
    
}