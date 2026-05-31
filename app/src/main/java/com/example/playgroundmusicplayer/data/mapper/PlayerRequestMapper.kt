package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.EntityMapperInterface
import com.example.playgroundmusicplayer.data.source.remote.network.request.PlayerRequestData
import com.example.playgroundmusicplayer.domain.entity.PlayerRequest
import javax.inject.Inject

class PlayerRequestMapper @Inject constructor(private val offsetMapper: OffsetMapper) :
    EntityMapperInterface<PlayerRequest, PlayerRequestData> {
    override fun mapEntityToData(entity: PlayerRequest): PlayerRequestData {
        return PlayerRequestData(
            contextUri = entity.contextUri,
            positionMs = entity.positionMs,
            uris = entity.uris,
            offset = entity.offset?.let { offsetMapper.mapEntityToData(it) }
        )
    }
}

class OffsetMapper @Inject constructor() :
    EntityMapperInterface<PlayerRequest.OffsetData, PlayerRequestData.OffsetData> {
    override fun mapEntityToData(entity: PlayerRequest.OffsetData): PlayerRequestData.OffsetData {
        return PlayerRequestData.OffsetData(entity.position)
    }
}

