package com.example.ketan_chaurasiya_task.di

import com.example.ketan_chaurasiya_task.remote.PortfolioApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(PortfolioApi.Base_Url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideUserPortfolio(retrofit: Retrofit): PortfolioApi {
        return retrofit.create(PortfolioApi::class.java)
    }
}
