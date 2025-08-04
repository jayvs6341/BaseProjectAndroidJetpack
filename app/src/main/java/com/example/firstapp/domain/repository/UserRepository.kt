package com.example.firstapp.domain.repository

import com.example.firstapp.data.local.entity.UserEntity

interface UserRepository {
    suspend fun insertUser(user: UserEntity)
    suspend fun getUserByEmail(email: String): UserEntity?
    suspend fun deleteAllUsers()
}