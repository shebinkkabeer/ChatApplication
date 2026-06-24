package com.example.chatapplication.domain.usecases
import com.example.chatapplication.domain.repository.ChatRepository
import javax.inject.Inject

class SearchQuestionsUseCase @Inject constructor(
    private val repository: ChatRepository
) {

    suspend operator fun invoke(query: String) =
        repository.search(query)
}