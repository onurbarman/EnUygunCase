package com.onurbarman.enuyguncase.data.di

import com.onurbarman.enuyguncase.data.datasource.remote.ApiService
import com.onurbarman.enuyguncase.data.repository.remote.ProductRepositoryImpl
import com.onurbarman.enuyguncase.domain.repository.remote.ProductRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideProductRepository(apiService: ApiService): ProductRepository {
        return ProductRepositoryImpl(apiService)
    }
}