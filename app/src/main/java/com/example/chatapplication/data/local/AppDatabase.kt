package com.example.chatapplication.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.chatapplication.data.local.dao.QaDao
import com.example.chatapplication.data.local.entity.QaEntity

@Database(
    entities = [QaEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun qaDao(): QaDao
}