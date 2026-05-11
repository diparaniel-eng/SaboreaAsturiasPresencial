package com.example.saboreaasturiaspresencial.di

import com.example.saboreaasturiaspresencial.data.RecetasRepository
import com.example.saboreaasturiaspresencial.data.RecetasRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindRecetasRepository(
        impl: RecetasRepositoryImpl
    ): RecetasRepository
}