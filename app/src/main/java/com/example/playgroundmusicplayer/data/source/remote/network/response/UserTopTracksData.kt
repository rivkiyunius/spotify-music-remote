package com.example.playgroundmusicplayer.data.source.remote.network.response

import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.AlbumData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ArtistData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalIdsData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalUrlsData
import com.google.gson.annotations.SerializedName

data class UserTopTracksData(
    @SerializedName("href")
    var href: String?,
    @SerializedName("items")
    var items: List<Item>?,
    @SerializedName("limit")
    var limit: Int?,
    @SerializedName("next")
    var next: String?,
    @SerializedName("offset")
    var offset: Int?,
    @SerializedName("previous")
    var previous: Any?,
    @SerializedName("total")
    var total: Int?
) {
    data class Item(
        @SerializedName("album")
        var album: AlbumData?,
        @SerializedName("artists")
        var artists: List<ArtistData>?,
        @SerializedName("available_markets")
        var availableMarkets: List<String?>?,
        @SerializedName("disc_number")
        var discNumber: Int?,
        @SerializedName("duration_ms")
        var durationMs: Int?,
        @SerializedName("explicit")
        var explicit: Boolean?,
        @SerializedName("external_ids")
        var externalIds: ExternalIdsData?,
        @SerializedName("external_urls")
        var externalUrls: ExternalUrlsData?,
        @SerializedName("href")
        var href: String?,
        @SerializedName("id")
        var id: String?,
        @SerializedName("is_local")
        var isLocal: Boolean?,
        @SerializedName("is_playable")
        var isPlayable: Boolean?,
        @SerializedName("name")
        var name: String?,
        @SerializedName("popularity")
        var popularity: Int?,
        @SerializedName("preview_url")
        var previewUrl: String?,
        @SerializedName("track_number")
        var trackNumber: Int?,
        @SerializedName("type")
        var type: String?,
        @SerializedName("uri")
        var uri: String?
    )
}