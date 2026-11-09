package com.example.playgroundmusicplayer.ui.navigation.viewmodel.navigation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.usecase.GetTokenUseCase
import com.example.playgroundmusicplayer.domain.usecase.SaveTokenUseCase
import com.example.playgroundmusicplayer.ui.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NavigationViewModel @Inject constructor(
    private val saveTokenUseCase: SaveTokenUseCase,
    private val getTokenUseCase: GetTokenUseCase
) :
    ViewModel() {
    private val _uiState = MutableStateFlow(NavigationState())
    val uiState: StateFlow<NavigationState> = _uiState

    fun getToken() {
        viewModelScope.launch {
            val token = getTokenUseCase.invoke()
            _uiState.update { it.copy(initialNavigation = if (token.isNotEmpty()) Routes.Home else Routes.Login) }
        }
    }

    fun saveToken(token: String) {
        viewModelScope.launch {
            saveTokenUseCase.invoke(token)
            _uiState.update { it.copy(hasBeenLogin = true) }
        }
    }

    fun handleErrorLogin(error: String) {
        _uiState.update { it.copy(errorMessage = error) }
    }
}