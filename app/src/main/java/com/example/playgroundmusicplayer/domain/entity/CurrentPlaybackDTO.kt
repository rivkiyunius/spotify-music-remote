package com.example.playgroundmusicplayer.domain.entity

data class CurrentPlaybackDTO(
    var playingType: String,
    var playingName: String,
    var activeDevices: String
)