package com.example.playgroundmusicplayer.domain.entity.commonentity

import android.os.Parcelable
import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import kotlinx.parcelize.Parcelize

@Parcelize
data class Album(
    var albumType: String? = DEFAULT_STRING,
    var artists: List<Artist>? = listOf(),
    var availableMarkets: List<String?>? = listOf(),
    var externalUrls: ExternalUrls? = null,
    var href: String? = DEFAULT_STRING,
    var id: String? = DEFAULT_STRING,
    var images: List<Image>? = listOf(),
    var isPlayable: Boolean? = false,
    var name: String? = DEFAULT_STRING,
    var releaseDate: String? = DEFAULT_STRING,
    var releaseDatePrecision: String? = DEFAULT_STRING,
    var totalTracks: Int? = DEFAULT_INT,
    var type: String? = DEFAULT_STRING,
    var uri: String? = DEFAULT_STRING
): Parcelable