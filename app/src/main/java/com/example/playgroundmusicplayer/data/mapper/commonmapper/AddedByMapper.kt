package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.AddedByData
import com.example.playgroundmusicplayer.domain.entity.commonentity.AddedBy
import javax.inject.Inject

class AddedByMapper @Inject constructor(private val externalUrlsMapper: ExternalUrlsLocalDataMapper) :
    BaseDataMapper<AddedBy, AddedByData>() {
    override fun mapToEntity(model: AddedByData?): AddedBy {
        return AddedBy(
            externalUrls = externalUrlsMapper.mapToEntity(model?.externalUrls),
            href = model?.href,
            id = model?.id,
            type = model?.type,
            uri = model?.uri
        )
    }
}