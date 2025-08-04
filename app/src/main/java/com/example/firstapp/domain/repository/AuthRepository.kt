package com.example.firstapp.domain.repository

import com.example.firstapp.data.remote.dto.AuthResponse
import com.example.firstapp.data.remote.dto.LoginRequest
import com.example.firstapp.data.remote.dto.SignupRequest
import com.example.firstapp.utils.ResultWrapper

interface AuthRepository {
    suspend fun login(loginRequest: LoginRequest): ResultWrapper<AuthResponse>
    suspend fun signup(signupRequest: SignupRequest): ResultWrapper<AuthResponse>
}