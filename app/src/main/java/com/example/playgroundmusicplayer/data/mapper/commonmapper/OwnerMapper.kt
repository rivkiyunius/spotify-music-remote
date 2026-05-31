package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.OwnerData
import com.example.playgroundmusicplayer.domain.entity.commonentity.Owner
import javax.inject.Inject

class OwnerMapper @Inject constructor(private val externalUrlMapper: ExternalUrlsLocalDataMapper) :
    BaseDataMapper<Owner, OwnerData>() {
    override fun mapToEntity(model: OwnerData?): Owner {
        return Owner(
            displayName = model?.displayName,
            externalUrls = externalUrlMapper.mapToEntity(model?.externalUrls),
            href = model?.href,
            id = model?.id,
            type = model?.type,
            uri = model?.uri
        )
    }
}