package com.example.playgroundmusicplayer.domain.entity.commonentity

import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class Followers(
    var href: String? = DEFAULT_STRING,
    var total: Int? = DEFAULT_INT
)