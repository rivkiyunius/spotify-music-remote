package com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse

import com.google.gson.annotations.SerializedName

data class OwnerData(
    @SerializedName("display_name")
    var displayName: String,
    @SerializedName("external_urls")
    var externalUrls: ExternalUrlsData,
    @SerializedName("href")
    var href: String,
    @SerializedName("id")
    var id: String,
    @SerializedName("type")
    var type: String,
    @SerializedName("uri")
    var uri: String
)
