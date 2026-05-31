package com.example.playgroundmusicplayer.data.source.remote.network.response

import com.google.gson.annotations.SerializedName

data class TracksData(
    @SerializedName("tracks")
    var tracks: List<Track?>?
) {
    data class Track(
        @SerializedName("album")
        var album: com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.AlbumData?,
        @SerializedName("artists")
        var artists: List<com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ArtistData?>?,
        @SerializedName("available_markets")
        var availableMarkets: List<String?>?,
        @SerializedName("disc_number")
        var discNumber: Int?,
        @SerializedName("duration_ms")
        var durationMs: Int?,
        @SerializedName("explicit")
        var explicit: Boolean?,
        @SerializedName("external_ids")
        var externalIds: com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalIdsData?,
        @SerializedName("external_urls")
        var externalUrls: com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalUrlsData?,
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
        @SerializedName("restrictions")
        var restrictions: Restrictions?,
        @SerializedName("track_number")
        var trackNumber: Int?,
        @SerializedName("type")
        var type: String?,
        @SerializedName("uri")
        var uri: String?
    ) {

        data class Restrictions(
            @SerializedName("reason")
            var reason: String?
        )
    }
}