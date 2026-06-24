package com.example.chatapplication.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.chatapplication.domain.models.ChatMessage

@Composable
fun ChatBubble(
    message: ChatMessage,
    onHelpful: () -> Unit,
    onNotHelpful: () -> Unit
) {
    Column {

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor =
                    if (message.isUser) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Text(
                text = message.message,
                modifier = Modifier.padding(12.dp)
            )
        }

        // 👍 👎 only for bot messages
        if (!message.isUser) {
            Row {
                TextButton(onClick = onHelpful) {
                    Text("👍 Helpful")
                }
                TextButton(onClick = onNotHelpful) {
                    Text("👎 Not Helpful")
                }
            }
        }
    }
}