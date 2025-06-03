package com.example.playgroundmusicplayer.domain.entity.commonentity

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Artist(
    var externalUrls: ExternalUrls?,
    var href: String?,
    var id: String?,
    var name: String?,
    var type: String?,
    var uri: String?
): Parcelable