package com.example.task6db_em.ui.chat


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.task6db_em.ui.navigation.NavViewModel
import com.example.task6db_em.ui.navigation.Router
import com.example.task6db_em.ui.navigation.Screen
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@Composable
fun MyChatsScreen(yourName: String, navViewModel: NavViewModel) {
//    val router = (LocalContext.current as Router)
    val chatsFirestore = Firebase.firestore.collection("chats")

    var myChats by remember { mutableStateOf<List<Pair<String, String>>>(emptyList()) }

    LaunchedEffect(Unit) {
        chatsFirestore.whereArrayContains("members", yourName).get()
            .addOnSuccessListener { snapshot ->
                myChats = snapshot.documents.mapNotNull { doc ->
                    val chatId = doc.id
                    val members = doc.get("members") as? List<*>

                    val partnerName = members?.firstOrNull { it != yourName } as? String

                    if (partnerName != null) Pair(chatId, partnerName) else null
                }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "My chats:", modifier = Modifier.padding(bottom = 8.dp))
        if (myChats.isEmpty()) {
            Text("No active chats")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(myChats) { (chatId, partnerName) ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                navViewModel.navigateTo(
                                    Screen.ChatScreen(
                                        username = yourName,
                                        partnerName = partnerName,
                                        chatId = chatId
                                    )
                                )
                            }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Chat with: $partnerName")
                            Text(text = "ID: $chatId")
                        }
                    }
                }
            }
        }
    }
}