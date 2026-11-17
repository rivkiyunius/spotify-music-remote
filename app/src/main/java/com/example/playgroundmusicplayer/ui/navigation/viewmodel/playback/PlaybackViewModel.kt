package com.example.playgroundmusicplayer.ui.navigation.viewmodel.playback

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.TracksRequest
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.domain.usecase.GetDevicesUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetPlaybackStateUseCase
import com.example.playgroundmusicplayer.domain.usecase.PauseMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.PlayOrResumeMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.TransferPlaybackUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.service.PlaybackService
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import com.example.playgroundmusicplayer.utils.PAUSE
import com.example.playgroundmusicplayer.utils.PLAY
import com.example.playgroundmusicplayer.utils.PLAYBACK_ACTION
import com.example.playgroundmusicplayer.utils.PROGRESS_ELAPSED
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import com.example.playgroundmusicplayer.utils.millisecondsToSecond
import com.example.playgroundmusicplayer.utils.secondToMillisecond
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlaybackViewModel @Inject constructor(
    private val playOrResumeMusicUseCase: PlayOrResumeMusicUseCase,
    private val pauseMusicUseCase: PauseMusicUseCase,
    private val getDevicesUseCase: GetDevicesUseCase,
    private val getPlaybackStateUseCase: GetPlaybackStateUseCase,
    private val transferPlaybackUseCase: TransferPlaybackUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(PlaybackUiState())
    val uiState: StateFlow<PlaybackUiState> = _uiState

    fun setTrackUri(contextUri: String, track: Track) {
        _uiState.update { it.copy(contextUri = contextUri, currentTrack = track) }
    }

    fun getDevice() {
        viewModelScope.launch {
            getDevicesUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        val device = it.data?.devices?.find { device -> device.isActive == true }
                        _uiState.update { state -> state.copy(device = device) }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERR_GET_DEVICE", it.message.toString())
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    fun savePlayerInfo(track: Track) {
        _uiState.update { it.copy(currentTrack = track) }
    }

    fun updatePlaybackAction(playbackAction: Boolean) {
        _uiState.update { it.copy(isPlay = playbackAction) }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun playOrResumeMusic(
        context: Context,
        contextUri: String?,
        uri: String,
        offset: Int? = 1,
        progress: Float? = 0f,
        device: Devices.Device = Devices.Device(),
    ) {
        val request = TracksRequest(
            contextUri = contextUri,
            uri = uri,
            offset = offset ?: 1,
            progress = progress?.toInt()?.secondToMillisecond() ?: 0,
            deviceId = device.id ?: DEFAULT_STRING
        )
        viewModelScope.launch {
            playOrResumeMusicUseCase.invoke(request).collect {
                when (it) {
                    is Resource.Success -> {
                        _uiState.update { state ->
                            state.copy(
                                isPlay = true,
                                device = device
                            )
                        }
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, PLAY)
                            service.putExtra(TRACK_INFO, uiState.value.currentTrack)
                            service.putExtra(PROGRESS_ELAPSED, progress?.toLong())
                            if (progress == 0f) context.stopService(service)
                            context.startService(service)
                        }
//                        if (_uiState.value.device != device) {
//                            _uiState.update { state -> state.copy(device = device) }
//                        } else {
//
//                        }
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
                        Log.d("TAG_PROGRESS_PLAY_VIEWMODEL", progress.toString())
                        _uiState.update { state -> state.copy(isPlay = false) }
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(PLAYBACK_ACTION, PAUSE)
                            service.putExtra(PROGRESS_ELAPSED, progress)
                            context.startService(service)
                        }
                    }

                    is Resource.Error -> {
                        Log.d("TAG_ERROR_PAUSE", it.message.toString())
                        _uiState.update { state -> state.copy(isPlay = true) }
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }

    fun getCurrentlyPlaying(context: Context) {
        viewModelScope.launch {
            getPlaybackStateUseCase.invoke().collect {
                when (it) {
                    is Resource.Success -> {
                        val data = it.data
                        val track = data?.item?.copy(isCurrentlyPlaying = true)
                        _uiState.update { state ->
                            state.copy(
                                isPlay = data?.isPlaying ?: false,
                                contextUri = data?.context?.uri,
                                playlistName = data?.playlistName,
                                device = data?.device
                            )
                        }
                        val isPlaying = it.data?.isPlaying
                        Intent(context, PlaybackService::class.java).also { service ->
                            service.putExtra(
                                PLAYBACK_ACTION,
                                if (isPlaying == true) PLAY else PAUSE
                            )
                            service.putExtra(TRACK_INFO, track)
                            service.putExtra(
                                PROGRESS_ELAPSED,
                                data?.progressMs?.millisecondsToSecond()?.toLong()
                            )
                            context.stopService(service)
                            context.startService(service)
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

    fun transferPlayback(deviceId: String) {
        viewModelScope.launch {
            transferPlaybackUseCase.invoke(deviceId).collect {
                when (it) {
                    is Resource.Empty -> {}
                    is Resource.Error -> {
                        Log.e("TAG_ERROR_TRANSFER_PLAYBACK", it.message.toString())
                    }
                    is Resource.Success -> {

                    }
                }
            }
        }
    }
}