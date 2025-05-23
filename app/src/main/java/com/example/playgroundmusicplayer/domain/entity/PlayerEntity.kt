package com.example.playgroundmusicplayer.domain.entity

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PlayerEntity(
    var title: String,
    var artist: String,
    var initialProgress: Float,
    var durationMs: Float
) : Parcelable
