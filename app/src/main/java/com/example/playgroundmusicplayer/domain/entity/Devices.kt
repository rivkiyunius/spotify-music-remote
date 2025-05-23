package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class Devices(
    var devices: List<Device>? = listOf()
) {
    data class Device(
        var id: String? = DEFAULT_STRING,
        var isActive: Boolean? = false,
        var isPrivateSession: Boolean? = false,
        var isRestricted: Boolean? = false,
        var name: String? = DEFAULT_STRING,
        var supportsVolume: Boolean? = false,
        var type: String? = DEFAULT_STRING,
        var volumePercent: Int? = DEFAULT_INT
    )
}
