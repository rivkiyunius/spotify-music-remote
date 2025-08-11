package com.example.playgroundmusicplayer.ui.navigation.viewmodel.playback

import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class PlaybackUiState(
    val playerInfo: Track? = Track(),
    val isPlay: Boolean = false,
    val device: Devices.Device? = Devices.Device(),
)
