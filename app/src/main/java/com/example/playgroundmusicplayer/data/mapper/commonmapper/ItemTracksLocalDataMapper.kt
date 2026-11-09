package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.source.local.entity.ItemEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.Tracks
import javax.inject.Inject

class ItemTracksLocalDataMapper @Inject constructor(
    private val trackLocalDataMapper: TrackLocalDataMapper,
    private val addedByLocalDataMapper: AddedByLocalDataMapper,
    private val videoThumbnailLocalDataMapper: VideoThumbnailLocalDataMapper
) {
    fun mapToEntity(domain: Tracks.Item?): ItemEntity {
        return ItemEntity().apply {
            addedAt = domain?.addedAt
            addedBy = addedByLocalDataMapper.mapToEntity(domain?.addedBy)
            isLocal = domain?.isLocal
            primaryColor = domain?.primaryColor
            track = trackLocalDataMapper.mapToEntity(domain?.track)
            videoThumbnail = videoThumbnailLocalDataMapper.mapToEntity(domain?.videoThumbnail)
        }
    }

    fun mapToDomain(entity: ItemEntity?): Tracks.Item {
        return Tracks.Item(
            addedAt = entity?.addedAt,
            addedBy = addedByLocalDataMapper.mapToDomain(entity?.addedBy),
            isLocal = entity?.isLocal,
            primaryColor = entity?.primaryColor,
            track = trackLocalDataMapper.mapToDomain(entity?.track),
            videoThumbnail = videoThumbnailLocalDataMapper.mapToDomain(entity?.videoThumbnail)
        )
    }

    fun mapListToEntities(domains: List<Tracks.Item>?): List<ItemEntity> {
        return domains?.map { mapToEntity(it) } ?: emptyList()
    }

    fun mapListToDomains(entities: List<ItemEntity>?): List<Tracks.Item> {
        return entities?.map { mapToDomain(it) } ?: emptyList()
    }
}
