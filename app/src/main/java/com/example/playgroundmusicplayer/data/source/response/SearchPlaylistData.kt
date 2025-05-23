package com.example.playgroundmusicplayer.data.source.response

import com.example.playgroundmusicplayer.data.source.response.commonresponse.PlaylistData
import com.google.gson.annotations.SerializedName

data class SearchPlaylistData(
    @SerializedName("playlists")
    var playlists: PlaylistsData
) {
    data class PlaylistsData(
        @SerializedName("href")
        var href: String,
        @SerializedName("items")
        var items: List<PlaylistData?>?,
        @SerializedName("limit")
        var limit: Int,
        @SerializedName("next")
        var next: String,
        @SerializedName("offset")
        var offset: Int,
        @SerializedName("previous")
        var previous: Int?,
        @SerializedName("total")
        var total: Int
    )
}