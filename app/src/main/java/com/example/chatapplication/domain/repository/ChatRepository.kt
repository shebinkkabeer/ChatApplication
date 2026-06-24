package com.example.chatapplication.domain.repository

import com.example.chatapplication.data.local.entity.QaEntity

interface ChatRepository {
    suspend fun getAll(): List<QaEntity>
    suspend fun search(query: String): List<QaEntity>
    suspend fun markHelpful(id: Int)
    suspend fun markNotHelpful(id: Int)
}

