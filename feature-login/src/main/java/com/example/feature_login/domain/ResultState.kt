package com.example.feature_login.domain

sealed class ResultState<out T> {
    object Loading : ResultState<Nothing>()
    data class Success<T>(val value: T) : ResultState<T>()
    data class Error(val throwable: Throwable) : ResultState<Nothing>()
}
