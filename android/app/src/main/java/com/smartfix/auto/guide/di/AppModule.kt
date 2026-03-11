package com.smartfix.auto.guide.di

import com.smartfix.auto.guide.data.repository.ProcedureRepository
import com.smartfix.auto.guide.data.repository.ProcedureRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindProcedureRepository(impl: ProcedureRepositoryImpl): ProcedureRepository
}
