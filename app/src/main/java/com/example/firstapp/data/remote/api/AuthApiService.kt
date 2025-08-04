package com.example.firstapp.data.remote.api

import com.example.firstapp.data.remote.ApiConstants
import com.example.firstapp.data.remote.dto.LoginRequest
import com.example.firstapp.data.remote.dto.AuthResponse
import com.example.firstapp.data.remote.dto.SignupRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST(ApiConstants.LOGIN_ENDPOINT)
    suspend fun login(@Body loginRequest: LoginRequest): AuthResponse

    @POST(ApiConstants.REGISTER_ENDPOINT)
    suspend fun signup(@Body signupRequest: SignupRequest): AuthResponse
}