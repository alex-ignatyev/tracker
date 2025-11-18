package ru.mikhailgorbach.impl.usecase.attribute

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.mikhailgorbach.data.repository.attribute.AttributesRepository
import ru.mikhailgorbach.model.result.ThreadResult
import javax.inject.Inject

class LoadAttributesUseCase @Inject constructor(
    private val repository: AttributesRepository
) {

    suspend operator fun invoke(): ThreadResult<Unit> =
        withContext(Dispatchers.IO) {
            repository.loadAttributes()
        }

}