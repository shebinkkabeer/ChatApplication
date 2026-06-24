package com.example.chatapplication.data.repository

import com.example.chatapplication.data.local.dao.QaDao
import com.example.chatapplication.data.local.entity.QaEntity
import com.example.chatapplication.domain.repository.ChatRepository
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val dao: QaDao
) : ChatRepository {

   override suspend fun getAll(): List<QaEntity> {
        return dao.getAll()
    }

    override  suspend fun search(query: String): List<QaEntity> {
        return dao.search(query)
    }

    override suspend fun markHelpful(id: Int) {
        dao.markHelpful(id)
    }

    override suspend fun markNotHelpful(id: Int) {
        dao.markNotHelpful(id)
    }
}