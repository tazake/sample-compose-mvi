package com.example.tazake.samplecomposemvi.feature

sealed class DataLoadResult<out T> {
    data object Idle : DataLoadResult<Nothing>()
    data object Loading : DataLoadResult<Nothing>()
    data class Success<T>(val data: T) : DataLoadResult<T>()
    data class Error(val exception: Throwable) : DataLoadResult<Nothing>()

    val isLoading: Boolean
        get() = this is Loading

    val isSuccess: Boolean
        get() = this is Success

    val isError: Boolean
        get() = this is Error

    val isIdle: Boolean
        get() = this is Idle

    fun getDataOrNull(): T? = when (this) {
        is Success -> data
        else -> null
    }

    fun getErrorOrNull(): Throwable? = when (this) {
        is Error -> exception
        else -> null
    }
}