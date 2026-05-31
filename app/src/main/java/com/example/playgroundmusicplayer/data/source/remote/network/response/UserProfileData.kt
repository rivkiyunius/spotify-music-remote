package com.example.playgroundmusicplayer.data.source.remote.network.response


import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalUrlsData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.FollowersData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ImageData
import com.google.gson.annotations.SerializedName

data class UserProfileData(
    @SerializedName("display_name")
    var displayName: String?,
    @SerializedName("external_urls")
    var externalUrls: ExternalUrlsData?,
    @SerializedName("followers")
    var followers: FollowersData?,
    @SerializedName("href")
    var href: String?,
    @SerializedName("id")
    var id: String?,
    @SerializedName("images")
    var images: List<ImageData>?,
    @SerializedName("type")
    var type: String?,
    @SerializedName("uri")
    var uri: String?
)