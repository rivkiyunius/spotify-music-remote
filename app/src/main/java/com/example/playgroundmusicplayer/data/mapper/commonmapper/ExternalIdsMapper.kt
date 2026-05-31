package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalIdsData
import com.example.playgroundmusicplayer.domain.entity.commonentity.ExternalIds
import javax.inject.Inject

class ExternalIdsMapper @Inject constructor() : BaseDataMapper<ExternalIds, ExternalIdsData>() {
    override fun mapToEntity(model: ExternalIdsData?): ExternalIds {
        return ExternalIds(isrc = model?.isrc)
    }
}