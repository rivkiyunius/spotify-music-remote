package com.example.playgroundmusicplayer.domain.entity

import android.os.Parcelable
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import kotlinx.parcelize.Parcelize

@Parcelize
data class PlayerDTO(
    var title: String = DEFAULT_STRING,
    var artist: String = DEFAULT_STRING,
    var imageUrl: String = DEFAULT_STRING,
    var initialProgress: Float = 0f,
    var durationMs: Float = 0f
) : Parcelable
