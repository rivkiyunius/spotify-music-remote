package com.example.playgroundmusicplayer.data.source.remote.network.response


import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalUrlsData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.FollowersData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ImageData
import com.google.gson.annotations.SerializedName

data class UserTopArtistData(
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
    var previous: String?,
    @SerializedName("total")
    var total: Int?
) {
    data class Item(
        @SerializedName("external_urls")
        var externalUrls: ExternalUrlsData?,
        @SerializedName("followers")
        var followers: FollowersData?,
        @SerializedName("genres")
        var genres: List<String?>?,
        @SerializedName("href")
        var href: String?,
        @SerializedName("id")
        var id: String?,
        @SerializedName("images")
        var images: List<ImageData>?,
        @SerializedName("name")
        var name: String?,
        @SerializedName("popularity")
        var popularity: Int?,
        @SerializedName("type")
        var type: String?,
        @SerializedName("uri")
        var uri: String?
    )
}