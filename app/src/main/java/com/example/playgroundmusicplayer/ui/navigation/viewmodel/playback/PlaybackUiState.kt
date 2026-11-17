package com.example.playgroundmusicplayer.ui.navigation.viewmodel.playback

import com.example.playgroundmusicplayer.domain.entity.CurrentPlaybackDTO
import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class PlaybackUiState(
    val currentTrack: Track? = Track(),
    val isPlay: Boolean = false,
    val device: Devices.Device? = Devices.Device(),
    val contextUri: String? = DEFAULT_STRING,
    val playlistName: String? = DEFAULT_STRING,
    val currentPlaybackInfo: CurrentPlaybackDTO? = null
)
