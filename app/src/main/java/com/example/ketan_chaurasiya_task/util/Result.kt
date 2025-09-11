package com.example.ketan_chaurasiya_task.util

sealed interface Result<T> {
    class Loading<T>() : Result<T>

   data class Success<T>(val data: T) : Result<T>

   data class Error<T>(val message: String, val data: T? = null) : Result<T>
}
