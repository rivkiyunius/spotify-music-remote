package com.example.playgroundmusicplayer.ui.pages.player.viewmodel

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.entity.PlayerEntity
import com.example.playgroundmusicplayer.domain.entity.UserTopTracks
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.domain.usecase.PauseMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.PlayOrResumeMusicUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.service.PlaybackService
import com.example.playgroundmusicplayer.utils.PAUSE
import com.example.playgroundmusicplayer.utils.PLAY
import com.example.playgroundmusicplayer.utils.PLAYBACK_ACTION
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import com.example.playgroundmusicplayer.utils.millisecondsToSecond
import com.example.playgroundmusicplayer.utils.secondToMillisecond
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val playOrResumeMusicUseCase: PlayOrResumeMusicUseCase,
    private val pauseMusicUseCase: PauseMusicUseCase
) :
    ViewModel() {
    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState

    fun initPlayer(track: Track) {
        _uiState.update { state ->
            state.copy(
                track = track,
                durationTrack = track.durationMs?.millisecondsToSecond()?.toFloat() ?: 1f
            )
        }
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
                        val data = PlayerEntity(
                            title = "Test",
                            artist = "test",
                            initialProgress = progress ?: 0f,
                            durationMs = duration.toFloat()
                        )
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, PLAY)
                            service.putExtra(TRACK_INFO, data)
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

    fun pauseMusic(context: Context) {
        viewModelScope.launch {
            pauseMusicUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        Log.d("TAG_IS_PAUSED", "test")
                        _uiState.update { state -> state.copy(isPlay = false) }
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, PAUSE)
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