package com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse

import com.google.gson.annotations.SerializedName

data class ImageData(
    @SerializedName("height")
    var height: Int?,
    @SerializedName("url")
    var url: String?,
    @SerializedName("width")
    var width: Int?
)