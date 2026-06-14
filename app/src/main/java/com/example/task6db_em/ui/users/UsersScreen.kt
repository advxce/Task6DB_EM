package com.example.task6db_em.ui.users

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.example.task6db_em.ui.navigation.Router
import com.example.task6db_em.ui.navigation.Screen
import com.google.firebase.Firebase
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.task6db_em.ui.navigation.NavViewModel
import com.google.firebase.firestore.firestore
import kotlin.collections.emptyList

@Composable
fun UsersScreen(yourName: String, navViewModel: NavViewModel) {
    val context = LocalContext.current
//    val router = (context as Router)

    val usersFirestore = Firebase.firestore.collection("users")
    val chatsFirestore = Firebase.firestore.collection("chats")

    var users by remember { mutableStateOf<List<String>>(emptyList()) }

    LaunchedEffect(Unit) {
        println("username: $yourName")
        usersFirestore.get().addOnSuccessListener { result ->

            users = result.documents.mapNotNull { document ->
                document.getString("login")
            }
        }
    }

    Column() {
        Text("UsersScreen")
        LazyColumn() {
            items(items = users) { partnerName ->
                if (partnerName != yourName) {
                    UserCard(
                        username = partnerName,
                        onUserClick = {
                            val chatId = if(yourName<partnerName){
                                "${yourName}_${partnerName}"
                            } else{
                                "${partnerName}_${yourName}"

                            }

                            chatsFirestore.document(chatId).set(
                                hashMapOf(
                                    "members" to listOf(yourName, partnerName),
                                    "lastMessage" to "Chat create",
                                    "timestamp" to System.currentTimeMillis()
                                )
                            ).addOnSuccessListener {
                                navViewModel.navigateTo(Screen.ChatScreen(username = yourName,partnerName = partnerName, chatId = chatId))
                            }

                        }
                    )
                } else {
                    UserCard(
                        username = "You",
                        onUserClick = {
                            Toast.makeText(context, "You cant chat with you", Toast.LENGTH_SHORT)
                                .show()
                        })
                }

            }
        }
        Button(
            onClick = {
                navViewModel.navigateTo(Screen.AuthorizedScreen)
            }
        ) {
            Text("Go to AuthorizedScreen")
        }
        Button(
            onClick = {
                navViewModel.navigateTo(Screen.MyChatsScreen(yourName))
            }
        ) {
            Text("Go to MyChatsScreen")
        }
    }
}


@Composable
fun UserCard(
    username: String,
    onUserClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clickable {
                onUserClick()
            }
    ) {
        Text(username)
    }
}