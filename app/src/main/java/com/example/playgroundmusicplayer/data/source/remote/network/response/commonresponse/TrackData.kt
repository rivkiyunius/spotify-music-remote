package com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse

import com.google.gson.annotations.SerializedName

data class TrackData(
    @SerializedName("album")
    var album: AlbumData,
    @SerializedName("artists")
    var artists: List<ArtistData>,
    @SerializedName("available_markets")
    var availableMarkets: List<String>,
    @SerializedName("disc_number")
    var discNumber: Int,
    @SerializedName("duration_ms")
    var durationMs: Int,
    @SerializedName("episode")
    var episode: Boolean,
    @SerializedName("explicit")
    var explicit: Boolean,
    @SerializedName("external_ids")
    var externalIds: ExternalIdsData,
    @SerializedName("external_urls")
    var externalUrls: ExternalUrlsData,
    @SerializedName("href")
    var href: String,
    @SerializedName("id")
    var id: String,
    @SerializedName("is_local")
    var isLocal: Boolean,
    @SerializedName("name")
    var name: String,
    @SerializedName("popularity")
    var popularity: Int,
    @SerializedName("preview_url")
    var previewUrl: String?,
    @SerializedName("track")
    var track: Boolean,
    @SerializedName("track_number")
    var trackNumber: Int,
    @SerializedName("type")
    var type: String,
    @SerializedName("uri")
    var uri: String
)
