package ru.mikhailgorbach.data.repository.attribute

import ru.mikhailgorbach.model.result.ThreadResult

interface AttributesRepository {

    suspend fun loadAttributes(): ThreadResult<Unit>

}