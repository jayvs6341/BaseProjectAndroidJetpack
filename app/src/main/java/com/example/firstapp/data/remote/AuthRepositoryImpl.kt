package com.example.firstapp.data.remote

import com.example.firstapp.data.remote.api.AuthApiService
import com.example.firstapp.data.remote.dto.AuthResponse
import com.example.firstapp.data.remote.dto.LoginRequest
import com.example.firstapp.data.remote.dto.SignupRequest
import com.example.firstapp.domain.repository.AuthRepository
import com.example.firstapp.utils.ResultWrapper

class AuthRepositoryImpl(private val apiService: AuthApiService) : AuthRepository {

    override suspend fun login(loginRequest: LoginRequest): ResultWrapper<AuthResponse> {
        return try {
            val response = apiService.login(loginRequest)
            ResultWrapper.Success(response)
        } catch (e: Exception) {
            ResultWrapper.Error(e.localizedMessage)
        }
    }

    override suspend fun signup(signupRequest: SignupRequest): ResultWrapper<AuthResponse> {
        return try {
            val response = apiService.signup(signupRequest)
            ResultWrapper.Success(response)
        }
        catch (e: Exception){
            ResultWrapper.Error(e.localizedMessage)
        }
    }
}