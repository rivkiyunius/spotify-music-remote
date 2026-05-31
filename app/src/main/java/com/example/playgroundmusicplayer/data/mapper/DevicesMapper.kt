package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.DevicesData
import com.example.playgroundmusicplayer.domain.entity.Devices
import javax.inject.Inject

class DevicesMapper @Inject constructor(private val deviceMapper: DeviceMapper) :
    BaseDataMapper<Devices, DevicesData>() {
    override fun mapToEntity(model: DevicesData?): Devices {
        return Devices(devices = deviceMapper.mapListToEntities(model?.devices))
    }
}

class DeviceMapper @Inject constructor() :
    BaseDataMapper<Devices.Device, DevicesData.DeviceData>() {
    override fun mapToEntity(model: DevicesData.DeviceData?): Devices.Device {
        return Devices.Device(
            id = model?.id,
            isActive = model?.isActive,
            type = model?.type,
            name = model?.name,
            isRestricted = model?.isRestricted,
            volumePercent = model?.volumePercent,
            supportsVolume = model?.supportsVolume,
            isPrivateSession = model?.isPrivateSession
        )
    }

}