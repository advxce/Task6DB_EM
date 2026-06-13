package com.example.task6db_em.ui.navigation

interface Router {


    fun navigateTo(screen: Screen)

}

sealed interface Screen{
    object AuthorizedScreen: Screen
    data class UsersScreen(val username: String): Screen
    data class ChatScreen(val username:String, val chatId: String): Screen
}