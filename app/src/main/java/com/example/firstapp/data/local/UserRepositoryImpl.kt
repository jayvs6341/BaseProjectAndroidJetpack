package com.example.firstapp.data.local

import com.example.firstapp.data.local.doa.UserDoa
import com.example.firstapp.data.local.entity.UserEntity
import com.example.firstapp.domain.repository.UserRepository

class UserRepositoryImpl(private val userDao: UserDoa) : UserRepository {
    override suspend fun insertUser(user: UserEntity) = userDao.insertUser(user)

    override suspend fun getUserByEmail(email: String): UserEntity? = userDao.getUserByEmail(email)

    override suspend fun deleteAllUsers()  = userDao.deleteAllUsers()
}