package com.example.playgroundmusicplayer.domain.entity.commonentity

import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class Tracks(
    var href: String? = DEFAULT_STRING,
    var items: List<Item>? = listOf(),
    var limit: Int? = DEFAULT_INT,
    var next: String? = DEFAULT_STRING,
    var offset: Int? = DEFAULT_INT,
    var previous: Int? = DEFAULT_INT,
    var total: Int? = DEFAULT_INT
) {
    data class Item(
        var addedAt: String? = DEFAULT_STRING,
        var addedBy: AddedBy? = AddedBy(),
        var isLocal: Boolean? = false,
        var primaryColor: String? = DEFAULT_STRING,
        var track: Track? = Track(),
        var videoThumbnail: VideoThumbnail? = VideoThumbnail()
    )
}
