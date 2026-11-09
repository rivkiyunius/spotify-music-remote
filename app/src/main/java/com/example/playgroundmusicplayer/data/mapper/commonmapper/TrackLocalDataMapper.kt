package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.source.local.entity.TrackEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import io.realm.kotlin.ext.toRealmList
import javax.inject.Inject

class TrackLocalDataMapper @Inject constructor(
    private val albumLocalDataMapper: AlbumLocalDataMapper,
    private val artistLocalDataMapper: ArtistLocalDataMapper
) {
    fun mapToEntity(domain: Track?): TrackEntity {
        return TrackEntity().apply {
            id = domain?.id
            name = domain?.name
            uri = domain?.uri
            durationMs = domain?.durationMs ?: 0
            previewUrl = domain?.previewUrl
            popularity = domain?.popularity
            isCurrentlyPlaying = domain?.isCurrentlyPlaying
            episode = domain?.episode
            explicit = domain?.explicit
            isLocal = domain?.isLocal
            track = domain?.track
            trackNumber = domain?.trackNumber
            type = domain?.type
            album = albumLocalDataMapper.mapToEntity(domain?.album)
            artists = artistLocalDataMapper.mapListToEntities(domain?.artists).toRealmList()
        }
    }

    fun mapToDomain(entity: TrackEntity?): Track {
        return Track(
            id = entity?.id,
            name = entity?.name,
            uri = entity?.uri,
            durationMs = entity?.durationMs ?: 0,
            previewUrl = entity?.previewUrl,
            popularity = entity?.popularity,
            isCurrentlyPlaying = entity?.isCurrentlyPlaying,
            episode = entity?.episode,
            explicit = entity?.explicit,
            isLocal = entity?.isLocal,
            track = entity?.track,
            trackNumber = entity?.trackNumber,
            type = entity?.type,
            album = albumLocalDataMapper.mapToDomain(entity?.album),
            artists = artistLocalDataMapper.mapListToDomains(entity?.artists)
        )
    }
}
