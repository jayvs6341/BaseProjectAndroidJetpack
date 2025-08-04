package com.example.firstapp.utils

import android.os.Message

sealed class ResultWrapper<out T> {
    data class Success<T>(val data: T): ResultWrapper<T>()
    data class Error(val message: String): ResultWrapper<Nothing>()
    class Loading<T> : ResultWrapper<T>()
}