package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class TracksRequest(
    var contextUri: String? = DEFAULT_STRING,
    var uri: String = DEFAULT_STRING,
    var offset: Int = DEFAULT_INT,
    var progress: Int = DEFAULT_INT,
    var deviceId: String = DEFAULT_STRING
)
