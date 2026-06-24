package com.example.chatapplication.presentation.state

import com.example.chatapplication.data.local.entity.QaEntity
import com.example.chatapplication.domain.models.ChatMessage


data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val searchResults: List<QaEntity> = emptyList(),
    val input: String = "",
    val isLoading: Boolean = false
)