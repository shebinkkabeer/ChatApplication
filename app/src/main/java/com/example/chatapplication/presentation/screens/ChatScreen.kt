package com.example.chatapplication.presentation.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.chatapplication.presentation.viewmodel.ChatViewModel

@Composable
fun ChatScreen(
    viewModel: ChatViewModel = hiltViewModel()
) {
    val state = viewModel.uiState.collectAsState().value

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        // 🔍 SEARCH BAR
        OutlinedTextField(
            value = state.input,
            onValueChange = { viewModel.onInputChange(it) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            placeholder = { Text("Ask or search...") },
            singleLine = true
        )

        // 💬 CHAT LIST
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
        ) {
            items(state.messages) { message ->
                ChatBubble(
                    message = message,
                    onHelpful = { /* later connect id */ },
                    onNotHelpful = { /* later connect id */ }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        // ⌨️ INPUT + SEND
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Button(
                onClick = { viewModel.sendMessage() },
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text("Send")
            }
        }
    }
}