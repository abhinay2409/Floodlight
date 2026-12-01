package com.cric.core.model

/**
 * Created by Abhinay on 30/11/26.
 */

/** Errors the UI knows how to explain. Keeps transport details out of ViewModels. */
sealed interface AppError {
    data object NoInternet : AppError
    data object QuotaExceeded : AppError
    data object NotFound : AppError
    data class Server(val message: String?) : AppError
    data class Unknown(val cause: Throwable?) : AppError
}

sealed interface DataResult<out T> {
    data class Success<T>(val data: T, val isStale: Boolean = false) : DataResult<T>
    data class Failure(val error: AppError) : DataResult<Nothing>
}

inline fun <T, R> DataResult<T>.map(transform: (T) -> R): DataResult<R> = when (this) {
    is DataResult.Success -> DataResult.Success(transform(data), isStale)
    is DataResult.Failure -> this
}

fun <T> DataResult<T>.getOrNull(): T? = (this as? DataResult.Success)?.data