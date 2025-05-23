package com.example.playgroundmusicplayer.domain.entity.commonentity

import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class Owner(
    var displayName: String? = DEFAULT_STRING,
    var externalUrls: ExternalUrls? = ExternalUrls(),
    var href: String? = DEFAULT_STRING,
    var id: String? = DEFAULT_STRING,
    var type: String? = DEFAULT_STRING,
    var uri: String? = DEFAULT_STRING
)
