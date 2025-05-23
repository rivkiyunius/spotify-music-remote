package com.example.playgroundmusicplayer.data.source.response


import com.google.gson.annotations.SerializedName

data class TracksData(
    @SerializedName("tracks")
    var tracks: List<Track?>?
) {
    data class Track(
        @SerializedName("album")
        var album: Album?,
        @SerializedName("artists")
        var artists: List<Artist?>?,
        @SerializedName("available_markets")
        var availableMarkets: List<String?>?,
        @SerializedName("disc_number")
        var discNumber: Int?,
        @SerializedName("duration_ms")
        var durationMs: Int?,
        @SerializedName("explicit")
        var explicit: Boolean?,
        @SerializedName("external_ids")
        var externalIds: ExternalIds?,
        @SerializedName("external_urls")
        var externalUrls: ExternalUrls?,
        @SerializedName("href")
        var href: String?,
        @SerializedName("id")
        var id: String?,
        @SerializedName("is_local")
        var isLocal: Boolean?,
        @SerializedName("is_playable")
        var isPlayable: Boolean?,
        @SerializedName("linked_from")
        var linkedFrom: LinkedFrom?,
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
        data class Album(
            @SerializedName("album_type")
            var albumType: String?,
            @SerializedName("artists")
            var artists: List<Artist?>?,
            @SerializedName("available_markets")
            var availableMarkets: List<String?>?,
            @SerializedName("external_urls")
            var externalUrls: ExternalUrls?,
            @SerializedName("href")
            var href: String?,
            @SerializedName("id")
            var id: String?,
            @SerializedName("images")
            var images: List<Image?>?,
            @SerializedName("name")
            var name: String?,
            @SerializedName("release_date")
            var releaseDate: String?,
            @SerializedName("release_date_precision")
            var releaseDatePrecision: String?,
            @SerializedName("restrictions")
            var restrictions: Restrictions?,
            @SerializedName("total_tracks")
            var totalTracks: Int?,
            @SerializedName("type")
            var type: String?,
            @SerializedName("uri")
            var uri: String?
        ) {
            data class Artist(
                @SerializedName("external_urls")
                var externalUrls: ExternalUrls?,
                @SerializedName("href")
                var href: String?,
                @SerializedName("id")
                var id: String?,
                @SerializedName("name")
                var name: String?,
                @SerializedName("type")
                var type: String?,
                @SerializedName("uri")
                var uri: String?
            ) {
                data class ExternalUrls(
                    @SerializedName("spotify")
                    var spotify: String?
                )
            }

            data class ExternalUrls(
                @SerializedName("spotify")
                var spotify: String?
            )

            data class Image(
                @SerializedName("height")
                var height: Int?,
                @SerializedName("url")
                var url: String?,
                @SerializedName("width")
                var width: Int?
            )

            data class Restrictions(
                @SerializedName("reason")
                var reason: String?
            )
        }

        data class Artist(
            @SerializedName("external_urls")
            var externalUrls: ExternalUrls?,
            @SerializedName("href")
            var href: String?,
            @SerializedName("id")
            var id: String?,
            @SerializedName("name")
            var name: String?,
            @SerializedName("type")
            var type: String?,
            @SerializedName("uri")
            var uri: String?
        ) {
            data class ExternalUrls(
                @SerializedName("spotify")
                var spotify: String?
            )
        }

        data class ExternalIds(
            @SerializedName("ean")
            var ean: String?,
            @SerializedName("isrc")
            var isrc: String?,
            @SerializedName("upc")
            var upc: String?
        )

        data class ExternalUrls(
            @SerializedName("spotify")
            var spotify: String?
        )

        class LinkedFrom

        data class Restrictions(
            @SerializedName("reason")
            var reason: String?
        )
    }
}