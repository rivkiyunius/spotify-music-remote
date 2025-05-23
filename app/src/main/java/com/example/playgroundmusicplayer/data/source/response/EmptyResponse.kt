package com.example.playgroundmusicplayer.data.source.response


import com.google.gson.annotations.SerializedName

data class EmptyResponse(
    @SerializedName("message")
    var message: String?,
    @SerializedName("status")
    var status: Int?
)