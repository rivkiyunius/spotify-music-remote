package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.domain.entity.commonentity.ExternalUrls
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track

data class PlaybackDTO(
    var actions: Actions,
    var context: Context?,
    var currentlyPlayingType: String,
    var device: Devices.Device,
    var isPlaying: Boolean,
    var item: Track,
    var playlistName: String,
    var progressMs: Int,
    var repeatState: String,
    var shuffleState: Boolean,
    var smartShuffle: Boolean,
    var timestamp: Long
) {
    data class Actions(
        var disallows: Disallows
    ) {
        data class Disallows(
            var resuming: Boolean
        )
    }

    data class Context(
        var externalUrls: ExternalUrls,
        var href: String,
        var type: String,
        var uri: String
    )
}