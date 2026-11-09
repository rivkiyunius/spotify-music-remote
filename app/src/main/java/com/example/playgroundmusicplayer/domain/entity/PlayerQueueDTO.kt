package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.domain.entity.commonentity.Track

data class PlayerQueueDTO(
    var currentlyPlaying: Track? = Track(),
    var queue: List<Track>? = listOf()
)
