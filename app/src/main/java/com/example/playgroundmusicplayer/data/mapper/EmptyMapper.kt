package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.EmptyResponse
import com.example.playgroundmusicplayer.domain.entity.EmptyDTO
import javax.inject.Inject

class EmptyMapper @Inject constructor() : BaseDataMapper<EmptyDTO, EmptyResponse>() {
    override fun mapToEntity(model: EmptyResponse?): EmptyDTO {
        return EmptyDTO(status = model?.status, message = model?.message)
    }
}