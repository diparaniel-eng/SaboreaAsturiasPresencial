package com.example.saboreaasturiaspresencial.di

import com.example.saboreaasturiaspresencial.data.remote.TheMealDbApi
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        val baseUrl: String = "https://www.themealdb.com/api/json/v1/1/"
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()


    }


    @Provides
    @Singleton
    fun provideTheMealDbApi(retrofit:Retrofit): TheMealDbApi{
       return retrofit.create(TheMealDbApi::class.java)
    }
}
