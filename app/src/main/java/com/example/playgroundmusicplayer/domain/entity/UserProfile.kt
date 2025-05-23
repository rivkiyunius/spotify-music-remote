package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.domain.entity.commonentity.ExternalUrls
import com.example.playgroundmusicplayer.domain.entity.commonentity.Followers
import com.example.playgroundmusicplayer.domain.entity.commonentity.Image
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class UserProfile(
    var displayName: String? = DEFAULT_STRING,
    var externalUrls: ExternalUrls? = ExternalUrls(),
    var followers: Followers? = Followers(),
    var href: String? = DEFAULT_STRING,
    var id: String? = DEFAULT_STRING,
    var images: List<Image>? = listOf(),
    var type: String? = DEFAULT_STRING,
    var uri: String? = DEFAULT_STRING
)