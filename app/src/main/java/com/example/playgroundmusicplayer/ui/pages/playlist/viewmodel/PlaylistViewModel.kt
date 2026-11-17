package com.example.playgroundmusicplayer.ui.pages.playlist.viewmodel

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.entity.TracksRequest
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.domain.usecase.GetPlaylistUseCase
import com.example.playgroundmusicplayer.domain.usecase.PlayOrResumeMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.SaveActivePlaylistUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.service.PlaybackService
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import com.example.playgroundmusicplayer.utils.PLAY
import com.example.playgroundmusicplayer.utils.PLAYBACK_ACTION
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import com.example.playgroundmusicplayer.utils.secondToMillisecond
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlaylistViewModel @Inject constructor(
    private val getPlaylistUseCase: GetPlaylistUseCase,
    private val playOrResumeMusicUseCase: PlayOrResumeMusicUseCase,
    private val saveActivePlaylistUseCase: SaveActivePlaylistUseCase
) :
    ViewModel() {

    private val _uiState = MutableStateFlow(PlaylistUiState())
    val uiState: StateFlow<PlaylistUiState> = _uiState

    fun getPlaylist(playlistId: String) {
        _uiState.update { state -> state.copy(isLoading = true) }
        viewModelScope.launch {
            getPlaylistUseCase.invoke(playlistId).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state ->
                            state.copy(
                                playlist = it.data,
                                isLoading = false
                            )
                        }
                    }

                    is Resource.Error -> {
                        _uiState.update { state -> state.copy(isLoading = false) }
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun playOrPauseMusic(
        context: Context,
        contextUri: String? = "",
        progress: Float? = 0f,
        deviceId: String? = DEFAULT_STRING,
        uri: String,
        track: Track
    ) {
        val request = TracksRequest(
            uri = uri,
            contextUri = contextUri,
            progress = progress?.toInt()?.secondToMillisecond() ?: 0,
            deviceId = deviceId ?: DEFAULT_STRING
        )
        viewModelScope.launch {
            playOrResumeMusicUseCase.invoke(request).collect {
                when (it) {
                    is Resource.Success -> {
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, PLAY)
                            service.putExtra(TRACK_INFO, track)
                            if (progress == 0f) context.stopService(service)
                            context.startService(service)
                        }
                    }

                    is Resource.Error -> {
//                        _uiState.update { state -> state.copy(isPlay = false) }
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    fun saveActivePlaylist(playlist: Playlist) {
        viewModelScope.launch {
            saveActivePlaylistUseCase.invoke(playlist)
        }
    }
}