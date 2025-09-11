package com.example.ketan_chaurasiya_task.di

import com.example.ketan_chaurasiya_task.repository.DefaultTradeRepository
import com.example.ketan_chaurasiya_task.repository.PortfolioRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun provideDefaultRepository(
        repoImp: DefaultTradeRepository
    ): PortfolioRepository
}