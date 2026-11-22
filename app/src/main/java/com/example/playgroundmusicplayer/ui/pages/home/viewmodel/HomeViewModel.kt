package com.example.playgroundmusicplayer.ui.pages.home.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.usecase.GetActivePlaylistUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetDevicesUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetUserProfileUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetUserTopArtistUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetUserTopTracksUseCase
import com.example.playgroundmusicplayer.domain.usecase.SearchPlaylistUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.utils.AudioTypeEnum
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val getUserTopArtistUseCase: GetUserTopArtistUseCase,
    private val getUserTopTracksUseCase: GetUserTopTracksUseCase,
    private val getDevicesUseCase: GetDevicesUseCase,
    private val getActivePlaylistUseCase: GetActivePlaylistUseCase,
    private val getSearchPlaylistUseCase: SearchPlaylistUseCase
) :
    ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        getActivePlaylist()
        getUserProfile()
        getUserTopArtist()
        getPlaylistSectionOne("Today's biggest playlist")
        getPlaylistSectionTwo("throwback")
        getPlaylistSectionThree("chill")
    }

    private fun getUserProfile() {
        viewModelScope.launch {
            getUserProfileUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(userProfile = it.data) }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERROR", it.message.toString())
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    private fun getUserTopArtist() {
        _uiState.update { state -> state.copy(isLoadingLastListen = true) }
        viewModelScope.launch {
            getUserTopArtistUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state ->
                            state.copy(
                                userTopArtist = it.data,
                                isLoadingLastListen = false
                            )
                        }
                        it.data?.joinToString(separator = ",")
                            ?.let { it1 -> Log.d("TAG_SUCCESS", it1) }
                    }

                    is Resource.Error -> {
                        _uiState.update { state -> state.copy(isLoadingLastListen = false) }
                        Log.d("TAG_ERROR", it.message.toString())
                    }

                    is Resource.Empty -> {
                        _uiState.update { state -> state.copy(isLoadingLastListen = false) }
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    private fun getUserTopTracks() {
        viewModelScope.launch {
            getUserTopTracksUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(userTopTracks = it.data) }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERROR", it.message.toString())
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    private fun getPlaylistSectionOne(query: String) {
        _uiState.update { state -> state.copy(isLoadingSectionOne = true) }
        viewModelScope.launch {
            getSearchPlaylistUseCase.invoke(query).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state ->
                            state.copy(
                                isLoadingSectionOne = false,
                                playlistSectionOne = it.data,
                            )
                        }
                    }

                    is Resource.Error -> {
                        _uiState.update { state -> state.copy(isLoadingLastListen = false) }
                        Log.d("TAG_ERROR", it.message.toString())
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    private fun getPlaylistSectionTwo(query: String) {
        _uiState.update { state -> state.copy(isLoadingSectionTwo = true) }
        viewModelScope.launch {
            getSearchPlaylistUseCase.invoke(query).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state ->
                            state.copy(
                                isLoadingSectionTwo = false,
                                playlistSectionTwo = it.data
                            )
                        }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERROR", it.message.toString())
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    private fun getPlaylistSectionThree(query: String) {
        _uiState.update { state -> state.copy(isLoadingSectionThree = true) }
        viewModelScope.launch {
            getSearchPlaylistUseCase.invoke(query).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state ->
                            state.copy(
                                isLoadingSectionThree = false,
                                playlistSectionThree = it.data
                            )
                        }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERROR", it.message.toString())
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    fun audioTypeOnClick(audioType: AudioTypeEnum) {
        _uiState.update { state -> state.copy(audioType = audioType) }
    }

    fun getActivePlaylist() {
        viewModelScope.launch {
            getActivePlaylistUseCase.invoke().collect { }
        }
    }
}