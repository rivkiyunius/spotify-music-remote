package com.example.playgroundmusicplayer.data.source.response.commonresponse

import com.google.gson.annotations.SerializedName

data class ExternalIdsData(
    @SerializedName("isrc")
    var isrc: String?
)