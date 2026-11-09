package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.source.local.entity.ArtistEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.Artist
import javax.inject.Inject

class ArtistLocalDataMapper @Inject constructor() {
    fun mapToEntity(domain: Artist?): ArtistEntity {
        return ArtistEntity().apply {
            id = domain?.id
            name = domain?.name
            uri = domain?.uri
        }
    }

    fun mapToDomain(entity: ArtistEntity?): Artist {
        return Artist(
            externalUrls = null,
            href = null,
            id = entity?.id,
            name = entity?.name,
            type = null,
            uri = entity?.uri
        )
    }

    fun mapListToEntities(domains: List<Artist>?): List<ArtistEntity> {
        return domains?.map { mapToEntity(it) } ?: emptyList()
    }

    fun mapListToDomains(entities: List<ArtistEntity>?): List<Artist> {
        return entities?.map { mapToDomain(it) } ?: emptyList()
    }
}
