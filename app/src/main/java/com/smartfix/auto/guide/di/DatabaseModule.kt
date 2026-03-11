package com.smartfix.auto.guide.di

import android.content.Context
import androidx.room.Room
import com.smartfix.auto.guide.data.local.db.PartDao
import com.smartfix.auto.guide.data.local.db.ProcedureDao
import com.smartfix.auto.guide.data.local.db.SafetyRuleDao
import com.smartfix.auto.guide.data.local.db.SmartFixDatabase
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
    fun provideDatabase(@ApplicationContext context: Context): SmartFixDatabase {
        return Room.databaseBuilder(
            context,
            SmartFixDatabase::class.java,
            "smartfix_guide.db"
        ).build()
    }

    @Provides
    fun provideProcedureDao(database: SmartFixDatabase): ProcedureDao = database.procedureDao()

    @Provides
    fun providePartDao(database: SmartFixDatabase): PartDao = database.partDao()

    @Provides
    fun provideSafetyRuleDao(database: SmartFixDatabase): SafetyRuleDao = database.safetyRuleDao()
}
