package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.domain.entity.commonentity.Album
import com.example.playgroundmusicplayer.domain.entity.commonentity.Artist
import com.example.playgroundmusicplayer.domain.entity.commonentity.ExternalIds
import com.example.playgroundmusicplayer.domain.entity.commonentity.ExternalUrls
import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class UserTopTracks(
    var album: Album? = Album(),
    var artists: List<Artist>? = listOf(),
    var availableMarkets: List<String?>? = listOf(),
    var discNumber: Int? = DEFAULT_INT,
    var durationMs: Int? = DEFAULT_INT,
    var explicit: Boolean? = false,
    var externalIds: ExternalIds? = ExternalIds(),
    var externalUrls: ExternalUrls? = ExternalUrls(),
    var href: String? = DEFAULT_STRING,
    var id: String? = DEFAULT_STRING,
    var isLocal: Boolean? = false,
    var isPlayable: Boolean? = false,
    var name: String? = DEFAULT_STRING,
    var popularity: Int? = DEFAULT_INT,
    var previewUrl: String? = DEFAULT_STRING,
    var trackNumber: Int? = DEFAULT_INT,
    var type: String? = DEFAULT_STRING,
    var uri: String? = DEFAULT_STRING
)