package com.example.task6db_em.ui.authorized

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import com.example.task6db_em.ui.navigation.NavViewModel
import com.example.task6db_em.ui.navigation.Router
import com.example.task6db_em.ui.navigation.Screen
import com.google.firebase.Firebase
import com.google.firebase.firestore.QuerySnapshot
import com.google.firebase.firestore.firestore

@Composable
fun AuthorizedScreen(modifier: Modifier = Modifier, navViewModel: NavViewModel) {

    val context = LocalContext.current
//    val router = (context as Router)

    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val firestore = Firebase.firestore.collection("users")

    LaunchedEffect(Unit) {
        firestore.get().addOnSuccessListener { result ->
            println("result: ${result.documents}")
        }
    }



    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(
            value = login,
            onValueChange = { login = it },
            placeholder = { Text(text = "Login") }
        )
        TextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text(text = "Password") }
        )
        Button(
            onClick = {
                if (login.isEmpty() || password.isEmpty()) {
                    Toast.makeText(context, "Filled all fields", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                firestore.whereEqualTo("login", login).get()
                    .addOnSuccessListener { snapshot ->
                        if (snapshot.isEmpty) {
                            firestore.add(
                                hashMapOf(
                                    "login" to login,
                                    "password" to password
                                )
                            )
                                .addOnSuccessListener {
                                    navViewModel.navigateTo(Screen.UsersScreen(login))
                                }
                            return@addOnSuccessListener
                        }
                            //
                        val userDoc = snapshot.documents.first()
                        val loginUser = userDoc.getString("login")
                        val passwordUser = userDoc.getString("password")

                        if (loginUser == login && passwordUser == password) {
                            navViewModel.navigateTo(Screen.UsersScreen(login))
                        } else {
                            Toast.makeText(context, "Wrong password", Toast.LENGTH_SHORT).show()
                        }
                    }.addOnFailureListener {
                        println("Error getting documents: $it")
                    }


            }
        ) {
            Text("Check and enter")
        }

    }

}