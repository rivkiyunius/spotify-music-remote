package com.example.playgroundmusicplayer.domain.entity.commonentity

import android.os.Parcelable
import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import kotlinx.parcelize.Parcelize

@Parcelize
data class Track(
    var album: Album? = Album(),
    var artists: List<Artist>? = listOf(),
    var availableMarkets: List<String>? = listOf(),
    var discNumber: Int? = DEFAULT_INT,
    var durationMs: Int = DEFAULT_INT,
    var isCurrentlyPlaying: Boolean? = false,
    var episode: Boolean? = false,
    var explicit: Boolean? = false,
    var externalIds: ExternalIds? = ExternalIds(),
    var externalUrls: ExternalUrls? = ExternalUrls(),
    var href: String? = DEFAULT_STRING,
    var id: String? = DEFAULT_STRING,
    var isLocal: Boolean? = false,
    var name: String? = DEFAULT_STRING,
    var popularity: Int? = DEFAULT_INT,
    var previewUrl: String? = DEFAULT_STRING,
    var track: Boolean? = false,
    var trackNumber: Int? = DEFAULT_INT,
    var type: String? = DEFAULT_STRING,
    var uri: String? = DEFAULT_STRING
): Parcelable
