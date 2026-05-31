package com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse


import com.google.gson.annotations.SerializedName

data class AlbumData(
    @SerializedName("album_type")
    var albumType: String?,
    @SerializedName("artists")
    var artists: List<ArtistData>?,
    @SerializedName("available_markets")
    var availableMarkets: List<String?>?,
    @SerializedName("external_urls")
    var externalUrls: ExternalUrlsData?,
    @SerializedName("href")
    var href: String?,
    @SerializedName("id")
    var id: String?,
    @SerializedName("images")
    var images: List<ImageData>?,
    @SerializedName("is_playable")
    var isPlayable: Boolean?,
    @SerializedName("name")
    var name: String?,
    @SerializedName("release_date")
    var releaseDate: String?,
    @SerializedName("release_date_precision")
    var releaseDatePrecision: String?,
    @SerializedName("total_tracks")
    var totalTracks: Int?,
    @SerializedName("type")
    var type: String?,
    @SerializedName("uri")
    var uri: String?
)