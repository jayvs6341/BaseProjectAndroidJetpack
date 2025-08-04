package com.example.firstapp.di

import android.content.Context
import androidx.room.Room
import com.example.firstapp.data.local.UserRepositoryImpl
import com.example.firstapp.data.local.db.AppDatabase
import com.example.firstapp.data.local.doa.UserDoa
import com.example.firstapp.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context: Context): AppDatabase = Room.databaseBuilder(context,
        AppDatabase::class.java,"app_database").build()

    @Provides
    fun providesDao(appDatabase: AppDatabase) = appDatabase.userDoa()

    @Provides
    fun providesUserRepository(userDoa: UserDoa): UserRepository {
        return UserRepositoryImpl(userDoa)
    }
}