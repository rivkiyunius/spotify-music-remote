package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.response.EmptyResponse
import com.example.playgroundmusicplayer.domain.entity.EmptyEntity
import javax.inject.Inject

class EmptyMapper @Inject constructor() : BaseDataMapper<EmptyEntity, EmptyResponse>() {
    override fun mapToEntity(model: EmptyResponse?): EmptyEntity {
        return EmptyEntity(status = model?.status, message = model?.message)
    }
}