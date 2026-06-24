package com.example.chatapplication

import com.example.chatapplication.data.local.entity.QaEntity
import com.example.chatapplication.domain.repository.ChatRepository
import com.example.chatapplication.domain.usecases.GetBestAnswerUseCase
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.runBlocking
import org.junit.Test

class GetBestAnswerUseCaseTest {

    private val fakeRepo = object : ChatRepository {

        override suspend fun getAll(): List<QaEntity> {
            return listOf(
                QaEntity(1, "how to reduce stress", "exercise helps"),
                QaEntity(2, "how to sleep better", "sleep early")
            )
        }

        override suspend fun search(query: String): List<QaEntity> {
            return emptyList()
        }

        override suspend fun markHelpful(id: Int) {}
        override suspend fun markNotHelpful(id: Int) {}
    }

    private val useCase = GetBestAnswerUseCase(fakeRepo)

    @Test
    fun `should return correct answer for stress query`() = runBlocking {

        val result = useCase("how to reduce stress")

        assertEquals("exercise helps", result)
    }

    @Test
    fun `should return fallback for unknown query`() = runBlocking {

        val result = useCase("random text xyz")

        assertTrue(result.contains("don't know") || result.contains("Sorry"))
    }
}