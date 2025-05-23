package com.example.playgroundmusicplayer.domain.entity.commonentity

import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class Playlist(
    var collaborative: Boolean? = false,
    var description: String? = DEFAULT_STRING,
    var externalUrls: ExternalUrls? = ExternalUrls(),
    var followers: Followers? = Followers(),
    var href: String? = DEFAULT_STRING,
    var id: String? = DEFAULT_STRING,
    var images: List<Image?>? = listOf(),
    var name: String? = DEFAULT_STRING,
    var owner: Owner? = Owner(),
    var primaryColor: String? = DEFAULT_STRING,
    var `public`: Boolean? = false,
    var snapshotId: String? = DEFAULT_STRING,
    var tracks: Tracks? = Tracks(),
    var type: String? = DEFAULT_STRING,
    var uri: String? = DEFAULT_STRING
)
