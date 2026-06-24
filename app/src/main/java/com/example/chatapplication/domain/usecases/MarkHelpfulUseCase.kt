package com.example.chatapplication.domain.usecases

import com.example.chatapplication.domain.repository.ChatRepository
import javax.inject.Inject

class MarkHelpfulUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(id: Int) {
        repository.markHelpful(id)
    }
}