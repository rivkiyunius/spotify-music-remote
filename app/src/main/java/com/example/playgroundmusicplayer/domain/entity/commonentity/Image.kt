package com.example.playgroundmusicplayer.domain.entity.commonentity

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Image(
    var height: Int?,
    var url: String?,
    var width: Int?
): Parcelable