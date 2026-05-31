package com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse


import com.google.gson.annotations.SerializedName

data class PlaylistData(
    @SerializedName("collaborative")
    var collaborative: Boolean,
    @SerializedName("description")
    var description: String,
    @SerializedName("external_urls")
    var externalUrls: ExternalUrlsData,
    @SerializedName("followers")
    var followers: FollowersData,
    @SerializedName("href")
    var href: String,
    @SerializedName("id")
    var id: String,
    @SerializedName("images")
    var images: List<ImageData>,
    @SerializedName("name")
    var name: String,
    @SerializedName("owner")
    var owner: OwnerData,
    @SerializedName("primary_color")
    var primaryColor: String?,
    @SerializedName("public")
    var `public`: Boolean,
    @SerializedName("snapshot_id")
    var snapshotId: String,
    @SerializedName("tracks")
    var tracks: TracksData,
    @SerializedName("type")
    var type: String,
    @SerializedName("uri")
    var uri: String
)