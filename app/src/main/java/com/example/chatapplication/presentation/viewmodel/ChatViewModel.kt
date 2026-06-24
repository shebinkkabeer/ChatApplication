package com.example.chatapplication.presentation.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chatapplication.data.seeder.QaSeeder
import com.example.chatapplication.domain.models.ChatMessage
import com.example.chatapplication.domain.usecases.GetBestAnswerUseCase
import com.example.chatapplication.domain.usecases.SearchQuestionsUseCase
import com.example.chatapplication.presentation.state.ChatUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val getBestAnswerUseCase: GetBestAnswerUseCase,
    private val searchQuestionsUseCase: SearchQuestionsUseCase,
    private val seeder: QaSeeder,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState


    init{
        viewModelScope.launch {
            seeder.seedIfNeeded()
        }
    }

    fun onInputChange(text: String) {
        _uiState.update { it.copy(input = text) }
    }

    fun sendMessage() {
        val query = _uiState.value.input
        if (query.isBlank()) return

        viewModelScope.launch {

            // Add user message
            val updatedMessages = _uiState.value.messages + ChatMessage(query, true)

            _uiState.update {
                it.copy(
                    messages = updatedMessages,
                    input = ""
                )
            }

            // Get bot response
            val answer = getBestAnswerUseCase(query)

            val finalMessages = _uiState.value.messages + ChatMessage(answer, false)

            _uiState.update {
                it.copy(messages = finalMessages)
            }
        }
    }

    fun search(query: String) {
        viewModelScope.launch {
            val results = searchQuestionsUseCase(query)
            _uiState.update {
                it.copy(searchResults = results)
            }
        }
    }


}