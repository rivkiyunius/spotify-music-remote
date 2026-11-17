package com.example.playgroundmusicplayer.ui.pages.player.viewmodel

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.entity.TracksRequest
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.domain.usecase.GetTracksQueueUseCase
import com.example.playgroundmusicplayer.domain.usecase.NextAndPreviousTrackUseCase
import com.example.playgroundmusicplayer.domain.usecase.PauseMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.PlayOrResumeMusicUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.service.PlaybackService
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import com.example.playgroundmusicplayer.utils.NEXT
import com.example.playgroundmusicplayer.utils.PAUSE
import com.example.playgroundmusicplayer.utils.PLAY
import com.example.playgroundmusicplayer.utils.PLAYBACK_ACTION
import com.example.playgroundmusicplayer.utils.PREVIOUS
import com.example.playgroundmusicplayer.utils.PROGRESS_ELAPSED
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import com.example.playgroundmusicplayer.utils.millisecondsToSecond
import com.example.playgroundmusicplayer.utils.secondToMillisecond
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val playOrResumeMusicUseCase: PlayOrResumeMusicUseCase,
    private val pauseMusicUseCase: PauseMusicUseCase,
    private val nextAndPreviousTrackUseCase: NextAndPreviousTrackUseCase,
    private val getTracksQueueUseCase: GetTracksQueueUseCase
) :
    ViewModel() {
    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState

    fun initPlayer(track: Track, isFromMiniPlayer: Boolean) {
        _uiState.update { state ->
            state.copy(
                track = track,
                isPlay = isFromMiniPlayer,
                durationTrack = track.durationMs.millisecondsToSecond().toFloat()
            )
        }
    }

    fun updateTrackInfo(track: Track) {
        _uiState.update { state -> state.copy(track = track) }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun playOrPauseMusic(
        context: Context,
        contextUri: String?,
        uri: String,
        offset: Int? = 1,
        progress: Float? = 0f,
        isPlayed: Boolean,
        newTrack: Track? = null
    ) {
        val request = TracksRequest(
            contextUri = contextUri,
            uri = uri,
            offset = offset ?: 1,
            progress = progress?.toInt()?.secondToMillisecond() ?: 0,
            deviceId = DEFAULT_STRING
        )
        viewModelScope.launch {
            delay(300.milliseconds)
            playOrResumeMusicUseCase.invoke(request).collect {
                when (it) {
                    is Resource.Success -> {
                        if (newTrack != null) {
                            _uiState.update { state ->
                                state.copy(
                                    isPlay = isPlayed,
                                    track = newTrack,
                                    durationTrack = newTrack.durationMs.millisecondsToSecond().toFloat(),
                                    playerQueue = state.playerQueue?.copy(currentlyPlaying = newTrack)
                                )
                            }
                        }
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, PLAY)
                            service.putExtra(TRACK_INFO, uiState.value.track)
                            service.putExtra(PROGRESS_ELAPSED, progress?.toLong())
                            if (progress == 0f) context.stopService(service)
                            context.startService(service)
                        }
                        delay(500.milliseconds)
                        getTracksQueue()
                    }

                    is Resource.Error -> {
                        _uiState.update { state -> state.copy(isPlay = false) }
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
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
                            service.putExtra(PLAYBACK_ACTION, PAUSE)
                            service.putExtra(PROGRESS_ELAPSED, progress)
                            context.startService(service)
                        }
                    }

                    is Resource.Error -> {
                        _uiState.update { state -> state.copy(isPlay = true) }
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    fun nextTrack(context: Context) {
        viewModelScope.launch {
            nextAndPreviousTrackUseCase.invoke(Pair(DEFAULT_STRING, NEXT)).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(track = it.data?.item) }
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, NEXT)
                            service.putExtra(TRACK_INFO, it.data?.item)
                            context.stopService(service)
                            context.startService(service)
                        }
                    }

                    is Resource.Error -> {
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    fun previousTrack(context: Context) {
        viewModelScope.launch {
            nextAndPreviousTrackUseCase.invoke(Pair(DEFAULT_STRING, PREVIOUS)).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(track = it.data?.item) }
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, PREVIOUS)
                            service.putExtra(TRACK_INFO, it.data?.item)
                            context.stopService(service)
                            context.startService(service)
                        }
                    }

                    is Resource.Error -> {
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    fun getTracksQueue() {
        viewModelScope.launch {
            getTracksQueueUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state -> state.copy(playerQueue = it.data) }
                    }

                    is Resource.Error -> {

                    }

                    is Resource.Empty -> {

                    }
                }
            }
        }
    }
}