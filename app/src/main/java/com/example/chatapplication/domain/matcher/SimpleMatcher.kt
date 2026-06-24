package com.example.chatapplication.domain.matcher

import com.example.chatapplication.data.local.entity.QaEntity


object SimpleMatcher {

    fun findBestAnswer(list: List<QaEntity>, query: String): String {

        val normalizedQuery = query.lowercase()

        var bestScore = 0
        var bestAnswer = "Sorry, I don't know the answer."

        for (item in list) {
            val score = calculateScore(item.question.lowercase(), normalizedQuery)

            if (score > bestScore) {
                bestScore = score
                bestAnswer = item.answer
            }
        }

        return bestAnswer
    }

    private fun calculateScore(question: String, query: String): Int {
        val words = query.split(" ")
        return words.count { question.contains(it) }
    }
}