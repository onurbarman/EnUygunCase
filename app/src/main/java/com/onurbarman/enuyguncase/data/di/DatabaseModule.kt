package com.onurbarman.enuyguncase.data.di

import android.content.Context
import androidx.room.Room
import com.onurbarman.enuyguncase.core.util.UtilConstants.DB_ENUYGUN
import com.onurbarman.enuyguncase.data.datasource.local.AppDatabase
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
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, DB_ENUYGUN).build()
    }
}