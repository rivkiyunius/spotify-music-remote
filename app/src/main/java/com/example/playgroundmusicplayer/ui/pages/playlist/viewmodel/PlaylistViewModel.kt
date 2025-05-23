package com.example.playgroundmusicplayer.ui.pages.playlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.usecase.GetPlaylistUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlaylistViewModel @Inject constructor(private val getPlaylistUseCase: GetPlaylistUseCase) :
    ViewModel() {

    private val _uiState = MutableStateFlow(PlaylistUiState())
    val uiState: StateFlow<PlaylistUiState> = _uiState

    fun getPlaylist(playlistId: String) {
        _uiState.update { state -> state.copy(isLoading = true) }
        viewModelScope.launch {
            getPlaylistUseCase.invoke(playlistId).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(playlist = it.data, isLoading = false) }
                    }

                    is Resource.Error -> {
                        _uiState.update { state -> state.copy(isLoading = false) }
                    }
                }
            }
        }
    }

}