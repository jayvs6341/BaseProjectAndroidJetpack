package com.example.firstapp.data.remote.dto

data class SignupRequest(
    val email: String,
    val password: String,
    val role: String
)
