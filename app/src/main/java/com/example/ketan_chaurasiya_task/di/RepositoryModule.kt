package com.example.ketan_chaurasiya_task.di

import com.example.ketan_chaurasiya_task.repository.DefaultTradeRepository
import com.example.ketan_chaurasiya_task.repository.PortfolioRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import javax.inject.Singleton


@Module
@InstallIn(ViewModelComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun provideDefaultRepository(
        repoImp: DefaultTradeRepository
    ): PortfolioRepository
}