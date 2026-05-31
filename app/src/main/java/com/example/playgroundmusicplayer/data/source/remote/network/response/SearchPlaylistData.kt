package com.example.playgroundmusicplayer.data.source.remote.network.response

import com.google.gson.annotations.SerializedName

data class SearchPlaylistData(
    @SerializedName("playlists")
    var playlists: PlaylistsData
) {
    data class PlaylistsData(
        @SerializedName("href")
        var href: String,
        @SerializedName("items")
        var items: List<com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.PlaylistData?>?,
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