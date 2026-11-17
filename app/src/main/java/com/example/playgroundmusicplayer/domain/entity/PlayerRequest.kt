package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class PlayerRequest(
    var contextUri: String? = DEFAULT_STRING,
    var offset: OffsetData? = OffsetData(),
    var uris: List<String>? = listOf(),
    var positionMs: Int? = DEFAULT_INT
) {
    data class OffsetData(
        var position: Int? = DEFAULT_INT,
        var uri: String? = DEFAULT_STRING
    )
}
