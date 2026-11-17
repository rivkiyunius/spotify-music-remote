package com.example.playgroundmusicplayer.ui.pages.player.viewmodel

import com.example.playgroundmusicplayer.domain.entity.PlayerQueueDTO
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class PlayerUiState(
    val isPlay: Boolean? = false,
    val track: Track? = null,
    val playerQueue: PlayerQueueDTO? = null,
    val trackProgress: Float? = 0f,
    val durationTrack: Float = 0f,
    val title: String? = DEFAULT_STRING,
    val artist: String? = DEFAULT_STRING
)
