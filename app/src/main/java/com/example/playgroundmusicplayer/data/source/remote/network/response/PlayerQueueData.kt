package com.example.playgroundmusicplayer.data.source.remote.network.response

import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.TrackData
import com.google.gson.annotations.SerializedName

data class PlayerQueueData(
    @SerializedName("currently_playing")
    var currentlyPlaying: TrackData?,
    @SerializedName("queue")
    var queue: List<TrackData>?
)
