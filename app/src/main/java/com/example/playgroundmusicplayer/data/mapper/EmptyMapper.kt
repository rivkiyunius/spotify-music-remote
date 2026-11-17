package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.SpotifyErrorResponse
import com.example.playgroundmusicplayer.domain.entity.EmptyDTO
import javax.inject.Inject

class EmptyMapper @Inject constructor() : BaseDataMapper<EmptyDTO, SpotifyErrorResponse>() {
    override fun mapToEntity(model: SpotifyErrorResponse?): EmptyDTO {
        return EmptyDTO(status = model?.error?.status, message = model?.error?.message)
    }
}