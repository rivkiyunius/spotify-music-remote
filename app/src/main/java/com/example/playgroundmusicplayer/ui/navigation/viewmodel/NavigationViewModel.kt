package com.example.playgroundmusicplayer.ui.navigation.viewmodel

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.entity.PlayerEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.domain.usecase.GetTokenUseCase
import com.example.playgroundmusicplayer.domain.usecase.PauseMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.PlayOrResumeMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.SaveTokenUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.service.PlaybackService
import com.example.playgroundmusicplayer.utils.PAUSE
import com.example.playgroundmusicplayer.utils.PLAY
import com.example.playgroundmusicplayer.utils.PLAYBACK_ACTION
import com.example.playgroundmusicplayer.utils.PROGRESS_ELAPSED
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import com.example.playgroundmusicplayer.utils.secondToMillisecond
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NavigationViewModel @Inject constructor(
    private val saveTokenUseCase: SaveTokenUseCase,
    private val getTokenUseCase: GetTokenUseCase,
    private val playOrResumeMusicUseCase: PlayOrResumeMusicUseCase,
    private val pauseMusicUseCase: PauseMusicUseCase
) :
    ViewModel() {
    private val _uiState = MutableStateFlow(NavigationState())
    val uiState: StateFlow<NavigationState> = _uiState

    fun getToken() {
        viewModelScope.launch {
            val token = getTokenUseCase.invoke()
            _uiState.update { it.copy(hasBeenLogin = token.isNotEmpty()) }
        }
    }

    fun saveToken(token: String) {
        viewModelScope.launch {
            saveTokenUseCase.invoke(token)
            _uiState.update { it.copy(hasBeenLogin = true) }
        }
    }

    fun savePlayerInfo(track: Track) {
        _uiState.update { it.copy(playerInfo = track) }
    }

    fun handleErrorLogin(error: String) {
        _uiState.update { it.copy(errorMessage = error) }
    }

    fun updatePlaybackAction(playbackAction: Boolean) {
        _uiState.update { it.copy(isPlay = playbackAction) }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun playOrPauseMusic(
        context: Context,
        uri: String,
        offset: Int? = 1,
        progress: Float? = 0f,
        duration: Int,
        isPlayed: Boolean
    ) {
        viewModelScope.launch {
            playOrResumeMusicUseCase.invoke(
                uri,
                offset ?: 1,
                progress?.toInt()?.secondToMillisecond() ?: 0
            ).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(isPlay = isPlayed) }
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, PLAY)
                            service.putExtra(TRACK_INFO, uiState.value.playerInfo)
                            service.putExtra(PROGRESS_ELAPSED, progress?.toLong())
                            if (progress == 0f) context.stopService(service)
                            context.startService(service)
                        }
                    }

                    is Resource.Error -> {
                        _uiState.update { state -> state.copy(isPlay = false) }
                    }
                }
            }
        }
    }

    fun pauseMusic(context: Context, progress: Float) {
        viewModelScope.launch {
            pauseMusicUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(isPlay = false) }
                        Intent(context, PlaybackService::class.java).also { service ->
                            Log.d("TAG_STOP_PROGRESS", progress.toString())
                            service.putExtra(PLAYBACK_ACTION, PAUSE)
                            service.putExtra(PROGRESS_ELAPSED, progress)
                            context.startService(service)
                        }
                    }

                    is Resource.Error -> {
                        _uiState.update { state -> state.copy(isPlay = true) }
                    }
                }
            }
        }
    }
}