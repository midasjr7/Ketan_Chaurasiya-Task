package com.example.ketan_chaurasiya_task.util

sealed interface Result<T> {
    class Loading<T>() : Result<Any?>

    class Success<T>(data: T) : Result<Any?>

    class Error<T>(message: String, data: T? = null) : Result<Any?>
}
