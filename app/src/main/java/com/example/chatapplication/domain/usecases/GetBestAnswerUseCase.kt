package com.example.chatapplication.domain.usecases

import com.example.chatapplication.domain.repository.ChatRepository
import javax.inject.Inject
import kotlin.math.max

class GetBestAnswerUseCase @Inject constructor(
    private val repository: ChatRepository
) {

    suspend operator fun invoke(query: String): String {

        val allQa = repository.getAll()

        val normalizedQuery = query.lowercase().trim()

        var bestScore = 0
        var bestAnswer = "Sorry, I don't know the answer."

        for (item in allQa) {

            val score = calculateScore(item.question.lowercase(), normalizedQuery)

            if (score > bestScore) {
                bestScore = score
                bestAnswer = item.answer
            }
        }

        return bestAnswer
    }

    private fun calculateScore(question: String, query: String): Int {

        val queryWords = query.split(" ")
        var score = 0

        for (word in queryWords) {
            if (question.contains(word)) {
                score++
            }
        }

        return score
    }
}