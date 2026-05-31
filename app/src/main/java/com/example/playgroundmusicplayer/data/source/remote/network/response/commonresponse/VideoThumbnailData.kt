package com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse

import com.google.gson.annotations.SerializedName

data class VideoThumbnailData(
    @SerializedName("url")
    var url: String?
)
