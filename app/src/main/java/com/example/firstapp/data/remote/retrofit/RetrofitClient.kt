package com.example.firstapp.data.remote.retrofit

import com.example.firstapp.data.remote.ApiConstants
import com.example.firstapp.data.remote.api.AuthApiService
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create

object RetrofitClient {
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
    }

    fun provideAuthApi(): AuthApiService = retrofit.create(AuthApiService::class.java)
}