package com.example.playgroundmusicplayer.data.source.response


import com.example.playgroundmusicplayer.data.source.response.commonresponse.AlbumData
import com.example.playgroundmusicplayer.data.source.response.commonresponse.ArtistData
import com.example.playgroundmusicplayer.data.source.response.commonresponse.ExternalIdsData
import com.example.playgroundmusicplayer.data.source.response.commonresponse.ExternalUrlsData
import com.google.gson.annotations.SerializedName

data class TracksData(
    @SerializedName("tracks")
    var tracks: List<Track?>?
) {
    data class Track(
        @SerializedName("album")
        var album: AlbumData?,
        @SerializedName("artists")
        var artists: List<ArtistData?>?,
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