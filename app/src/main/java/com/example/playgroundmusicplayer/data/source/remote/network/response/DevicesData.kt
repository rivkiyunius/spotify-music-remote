package com.example.playgroundmusicplayer.data.source.remote.network.response


import com.google.gson.annotations.SerializedName

data class DevicesData(
    @SerializedName("devices")
    var devices: List<DeviceData>?
) {
    data class DeviceData(
        @SerializedName("id")
        var id: String?,
        @SerializedName("is_active")
        var isActive: Boolean?,
        @SerializedName("is_private_session")
        var isPrivateSession: Boolean?,
        @SerializedName("is_restricted")
        var isRestricted: Boolean?,
        @SerializedName("name")
        var name: String?,
        @SerializedName("supports_volume")
        var supportsVolume: Boolean?,
        @SerializedName("type")
        var type: String?,
        @SerializedName("volume_percent")
        var volumePercent: Int?
    )
}