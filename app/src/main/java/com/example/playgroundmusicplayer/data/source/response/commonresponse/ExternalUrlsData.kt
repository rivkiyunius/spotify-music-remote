package com.example.playgroundmusicplayer.data.source.response.commonresponse

import com.google.gson.annotations.SerializedName

data class ExternalUrlsData(
    @SerializedName("spotify")
    var spotify: String?
)