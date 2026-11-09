package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.source.local.entity.TracksEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.Tracks
import io.realm.kotlin.ext.toRealmList
import javax.inject.Inject

class TracksLocalDataMapper @Inject constructor(
    private val itemTracksLocalDataMapper: ItemTracksLocalDataMapper
) {
    fun mapToEntity(domain: Tracks?): TracksEntity {
        return TracksEntity().apply {
            href = domain?.href
            limit = domain?.limit
            next = domain?.next
            offset = domain?.offset
            previous = domain?.previous
            total = domain?.total
            items = itemTracksLocalDataMapper.mapListToEntities(domain?.items).toRealmList()
        }
    }

    fun mapToDomain(entity: TracksEntity?): Tracks {
        return Tracks(
            href = entity?.href,
            limit = entity?.limit,
            next = entity?.next,
            offset = entity?.offset,
            previous = entity?.previous,
            total = entity?.total,
            items = itemTracksLocalDataMapper.mapListToDomains(entity?.items)
        )
    }
}
