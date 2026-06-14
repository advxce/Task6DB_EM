package com.example.task6db_em.ui.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.task6db_em.convertMillisToDateString
import com.example.task6db_em.ui.navigation.NavViewModel
import com.example.task6db_em.ui.navigation.Router
import com.example.task6db_em.ui.navigation.Screen
import com.google.firebase.Firebase
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore


@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    chatId: String,
    yourName: String,
    partnerName: String,
    navViewModel: NavViewModel
) {
    val context = LocalContext.current
//    val router = (context as Router)

    val messagesFirestore = Firebase.firestore
        .collection("chats")
        .document(chatId)
        .collection("messages")

    var messageText by remember { mutableStateOf("") }

    var messagesList by remember { mutableStateOf<List<Message>>(emptyList()) }

    DisposableEffect(chatId) {
        val query = messagesFirestore.orderBy("timestamp", Query.Direction.ASCENDING)

        val listenerRegistration = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                println("error msg: ${error.message}")
                return@addSnapshotListener
            }

            if (snapshot != null) {
                messagesList = snapshot.documents.mapNotNull { doc ->
                    val id = doc.id
                    val text = doc.getString("text") ?: ""
                    val to = doc.getString("to") ?: ""
                    val timestamp = convertMillisToDateString(doc.getLong("timestamp").toString())
                    Message(id, text, to, timestamp)
                }
            }
        }

        onDispose {
            listenerRegistration.remove()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Chat with: $partnerName")
            Button(
                onClick = {
                    navViewModel.navigateTo(Screen.MyChatsScreen(yourName))
                }
            ) { Text("To chats") }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(1.dp)
        ) {
            items(items = messagesList) { msg ->

                val isMyMessage = msg.to == yourName
                println("isMyMessage: $isMyMessage")
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    horizontalAlignment = if (isMyMessage) Alignment.End else Alignment.Start
                ) {
                    Card(
                        modifier = Modifier
                    ) {
                            Text(text = msg.text, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))

                    }
                    if (!isMyMessage) {
                        Text(
                            text = "${msg.timestamp}\nFrom $partnerName",
                            fontSize = 8.sp,
                            modifier = Modifier
                                .padding(bottom = 8.dp)
                        )
                    } else {
                        Text(
                            text = "${msg.timestamp}",
                            fontSize = 8.sp,
                            modifier = Modifier
                                .padding(bottom = 8.dp)
                        )
                    }
                }
            }
        }


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TextField(
                value = messageText,
                onValueChange = { messageText = it },
                placeholder = { Text("Message") },
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = {
                    if (messageText.isNotBlank()) {
                        val currentText = messageText
                        messageText = ""

                        messagesFirestore.add(
                            hashMapOf(
                                "to" to yourName,
                                "text" to currentText,
                                "timestamp" to System.currentTimeMillis()
                            )
                        ).addOnFailureListener {
                            messageText = currentText
                            println("Sending error: $it")
                        }
                    }
                }
            ) {
                Text("Send")
            }
        }
    }
}