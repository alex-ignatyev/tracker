package ru.mikhailgorbach.model.result

import ru.mikhailgorbach.model.result.ThreadResult.Failure
import ru.mikhailgorbach.model.result.ThreadResult.Success

sealed interface ThreadResult<T> {

    val isSuccess: Boolean
        get() = this is Success

    val isFailure: Boolean
        get() = this is Failure

    data class Success<T>(val value: T?) : ThreadResult<T>

    data class Failure<T>(
        val throwable: Throwable? = null,
        val message: String? = null
    ) : ThreadResult<T>
}

fun <T> ThreadResult<T>.onSuccess(result: (Success<T>) -> Unit): ThreadResult<T> {
    if (this is Success<T>) result(this)
    return this
}

fun <T> ThreadResult<T>.onFailure(result: (Failure<T>) -> Unit): ThreadResult<T> {
    if (this is Failure<T>) result(this)
    return this
}

fun <T> ThreadResult<T>.fold(
    onSuccess: (Success<T>) -> Unit,
    onFailure: (Failure<T>) -> Unit
) {
    when (this) {
        is Success<T> -> onSuccess(this)
        is Failure<T> -> onFailure(this)
    }
}