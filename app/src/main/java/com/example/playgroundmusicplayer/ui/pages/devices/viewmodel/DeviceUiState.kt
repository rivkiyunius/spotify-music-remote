package com.example.playgroundmusicplayer.ui.pages.devices.viewmodel

import com.example.playgroundmusicplayer.domain.entity.Devices

data class DeviceUiState(
    val activeDevice: Devices.Device? = Devices.Device(),
    val devices: List<Devices.Device>? = listOf()
)
