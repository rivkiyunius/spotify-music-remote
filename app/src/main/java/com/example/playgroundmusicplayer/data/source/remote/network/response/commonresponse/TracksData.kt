package com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse

import com.google.gson.annotations.SerializedName

data class TracksData(
    @SerializedName("href")
    var href: String,
    @SerializedName("items")
    var items: List<Item>,
    @SerializedName("limit")
    var limit: Int,
    @SerializedName("next")
    var next: String?,
    @SerializedName("offset")
    var offset: Int,
    @SerializedName("previous")
    var previous: Int?,
    @SerializedName("total")
    var total: Int
) {
    data class Item(
        @SerializedName("added_at")
        var addedAt: String,
        @SerializedName("added_by")
        var addedBy: AddedByData,
        @SerializedName("is_local")
        var isLocal: Boolean,
        @SerializedName("primary_color")
        var primaryColor: String?,
        @SerializedName("track")
        var track: TrackData,
        @SerializedName("video_thumbnail")
        var videoThumbnail: VideoThumbnailData
    )
}
