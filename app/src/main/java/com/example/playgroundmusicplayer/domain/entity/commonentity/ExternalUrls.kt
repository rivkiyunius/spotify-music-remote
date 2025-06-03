package com.example.playgroundmusicplayer.domain.entity.commonentity

import android.os.Parcelable
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import kotlinx.parcelize.Parcelize

@Parcelize
data class ExternalUrls(
    var spotify: String? = DEFAULT_STRING
): Parcelable