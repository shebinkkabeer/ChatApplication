package com.example.chatapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.chatapplication.data.local.entity.QaEntity

@Dao
interface QaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<QaEntity>)

    @Query("SELECT * FROM qa_table")
    suspend fun getAll(): List<QaEntity>

    @Query("SELECT * FROM qa_table WHERE question LIKE '%' || :query || '%'")
    suspend fun search(query: String): List<QaEntity>

    @Query("UPDATE qa_table SET helpfulCount = helpfulCount + 1 WHERE id = :id")
    suspend fun markHelpful(id: Int)

    @Query("UPDATE qa_table SET notHelpfulCount = notHelpfulCount + 1 WHERE id = :id")
    suspend fun markNotHelpful(id: Int)
}