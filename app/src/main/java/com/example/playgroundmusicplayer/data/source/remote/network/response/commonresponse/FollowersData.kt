package com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse

import com.google.gson.annotations.SerializedName

data class FollowersData(
    @SerializedName("href")
    var href: String?,
    @SerializedName("total")
    var total: Int?
)