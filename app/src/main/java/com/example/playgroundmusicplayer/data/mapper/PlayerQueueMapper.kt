package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.TrackMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.PlayerQueueData
import com.example.playgroundmusicplayer.domain.entity.PlayerQueueDTO
import javax.inject.Inject

class PlayerQueueMapper @Inject constructor(
    private val trackMapper: TrackMapper
) : BaseDataMapper<PlayerQueueDTO, PlayerQueueData>() {
    override fun mapToEntity(model: PlayerQueueData?): PlayerQueueDTO {
        return PlayerQueueDTO(
            currentlyPlaying = trackMapper.mapToEntity(model?.currentlyPlaying),
            queue = trackMapper.mapListToEntities(model?.queue)
        )
    }
}
