package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.domain.entity.commonentity.*

data class UserTopArtist(
    var externalUrls: ExternalUrls?,
    var followers: Followers?,
    var genres: List<String?>?,
    var href: String?,
    var id: String?,
    var images: List<Image?>?,
    var name: String?,
    var popularity: Int?,
    var type: String?,
    var uri: String?
)