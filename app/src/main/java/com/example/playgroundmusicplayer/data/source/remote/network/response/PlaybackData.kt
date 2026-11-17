package com.example.playgroundmusicplayer.data.source.remote.network.response


import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalUrlsData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.TrackData
import com.google.gson.annotations.SerializedName

data class PlaybackData(
    @SerializedName("actions")
    var actions: Actions,
    @SerializedName("context")
    var context: Context?,
    @SerializedName("currently_playing_type")
    var currentlyPlayingType: String,
    @SerializedName("device")
    var device: DevicesData.DeviceData,
    @SerializedName("is_playing")
    var isPlaying: Boolean,
    @SerializedName("item")
    var item: TrackData,
    @SerializedName("progress_ms")
    var progressMs: Int,
    @SerializedName("repeat_state")
    var repeatState: String,
    @SerializedName("shuffle_state")
    var shuffleState: Boolean,
    @SerializedName("smart_shuffle")
    var smartShuffle: Boolean,
    @SerializedName("timestamp")
    var timestamp: Long
) {
    data class Actions(
        @SerializedName("disallows")
        var disallows: Disallows
    ) {
        data class Disallows(
            @SerializedName("resuming")
            var resuming: Boolean
        )
    }

    data class Context(
        @SerializedName("external_urls")
        var externalUrls: ExternalUrlsData,
        @SerializedName("href")
        var href: String,
        @SerializedName("type")
        var type: String,
        @SerializedName("uri")
        var uri: String
    )
}