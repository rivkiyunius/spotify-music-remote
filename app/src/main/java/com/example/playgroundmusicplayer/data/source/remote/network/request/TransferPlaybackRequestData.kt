package com.example.playgroundmusicplayer.data.source.remote.network.request

import com.google.gson.annotations.SerializedName

data class TransferPlaybackRequestData(
    @SerializedName("device_ids")
    val deviceIds: List<String>
)
