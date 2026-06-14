package com.example.task6db_em.ui.navigation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class NavViewModel: ViewModel(), Router {

    private val _currentScreen = MutableStateFlow<Screen>(Screen.AuthorizedScreen)
    val currentScreen = _currentScreen.asStateFlow()

    override fun navigateTo(screen: Screen){
        _currentScreen.value = screen
    }
}