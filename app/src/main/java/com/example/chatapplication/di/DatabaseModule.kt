package com.example.chatapplication.di

import android.content.Context
import androidx.room.Room
import com.example.chatapplication.data.local.AppDatabase
import com.example.chatapplication.data.local.dao.QaDao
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
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "qa_db"
        ).build()
    }

    @Provides
    fun provideQaDao(db: AppDatabase): QaDao {
        return db.qaDao()
    }
}