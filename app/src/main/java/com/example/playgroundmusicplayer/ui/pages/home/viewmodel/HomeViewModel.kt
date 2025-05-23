package com.example.playgroundmusicplayer.ui.pages.home.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
    private val getSearchPlaylistUseCase: SearchPlaylistUseCase
) :
    ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        getUserProfile()
        getUserTopArtist()
//        getUserTopTracks()
        getSearchPlaylist("Today's biggest playlist")
        getDevices()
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
                }
            }
        }
    }

    private fun getUserTopArtist() {
        viewModelScope.launch {
            getUserTopArtistUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(userTopArtist = it.data) }
                        it.data?.joinToString(separator = ",")
                            ?.let { it1 -> Log.d("TAG_SUCCESS", it1) }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERROR", it.message.toString())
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
                }
            }
        }
    }

    private fun getSearchPlaylist(querySearch: String) {
        viewModelScope.launch {
            getSearchPlaylistUseCase.invoke(querySearch).collect {
                when (it) {
                    is Resource.Success -> {
                        Log.d("TAG_PLAYLIST", "playlist: ${it.data?.playlists?.items?.size}")
                        _uiState.update { state -> state.copy(biggestPlaylist = it.data) }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERROR", it.message.toString())
                    }
                }
            }
        }
    }

    fun getDevices() {
        viewModelScope.launch {
            getDevicesUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        val activeDevice =
                            it.data?.devices?.find { device -> device.isActive == true }
                        _uiState.update { state ->
                            state.copy(
                                devices = it.data,
                                selectedDevice = activeDevice
                            )
                        }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERROR", it.message.toString())
                    }
                }
            }
        }
    }

    fun audioTypeOnClick(audioType: AudioTypeEnum) {
        _uiState.update { state -> state.copy(audioType = audioType) }
    }
}