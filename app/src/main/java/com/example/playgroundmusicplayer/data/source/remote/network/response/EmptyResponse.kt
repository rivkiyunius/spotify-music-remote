package com.example.playgroundmusicplayer.data.source.remote.network.response


import com.google.gson.annotations.SerializedName

data class EmptyResponse(
    @SerializedName("message")
    var message: String?,
    @SerializedName("status")
    var status: Int?
)