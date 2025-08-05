package com.onurbarman.enuyguncase.data.di

import com.onurbarman.enuyguncase.data.datasource.local.AppDatabase
import com.onurbarman.enuyguncase.data.repository.local.CartDbRepositoryImpl
import com.onurbarman.enuyguncase.data.repository.local.FavoritesDbRepositoryImpl
import com.onurbarman.enuyguncase.data.repository.local.OrdersDbRepositoryImpl
import com.onurbarman.enuyguncase.domain.repository.local.CartDbRepository
import com.onurbarman.enuyguncase.domain.repository.local.FavoritesDbRepository
import com.onurbarman.enuyguncase.domain.repository.local.OrdersDbRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DbRepositoryModule {
    @Provides
    @Singleton
    fun provideFavoritesDbRepository(appDatabase: AppDatabase): FavoritesDbRepository {
        return FavoritesDbRepositoryImpl(appDatabase)
    }

    @Provides
    @Singleton
    fun provideCartDbRepository(appDatabase: AppDatabase): CartDbRepository {
        return CartDbRepositoryImpl(appDatabase)
    }

    @Provides
    @Singleton
    fun provideOrdersDbRepository(appDatabase: AppDatabase): OrdersDbRepository {
        return OrdersDbRepositoryImpl(appDatabase)
    }
}