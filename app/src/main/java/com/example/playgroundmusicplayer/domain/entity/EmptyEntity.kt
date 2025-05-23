package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING


data class EmptyEntity(
    var message: String? = DEFAULT_STRING,
    var status: Int? = DEFAULT_INT
)