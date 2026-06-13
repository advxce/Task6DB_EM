package com.example.task6db_em.ui.chat

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@Composable
fun ChatScreen(modifier: Modifier = Modifier, chatId: String, partnerName: String) {

    val messagesFirestore = Firebase.firestore
        .collection("chats")
        .document(chatId)
        .collection("messages")

    var messageText by remember { mutableStateOf("") }

    Column() {
        Text(
            "chat screen with $partnerName"
        )
        TextField(
            value = messageText,
            onValueChange = {
                messageText = it
            },
            placeholder = {
                Text("Message")
            }
        )

        Button(
            onClick = {
                if (messageText.isNotBlank()) {
                    messagesFirestore.add(
                        hashMapOf(
                            "from" to partnerName,
                            "text" to messageText,
                            "timestamp" to System.currentTimeMillis()
                        )
                    ).addOnSuccessListener {
                        messageText = ""
                    }

                }
            }
        ) { Text("Send") }
    }


}