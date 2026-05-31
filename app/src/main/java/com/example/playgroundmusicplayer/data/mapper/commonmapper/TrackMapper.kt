package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.TrackData
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import javax.inject.Inject

class TrackMapper @Inject constructor(
    private val albumMapper: AlbumMapper,
    private val artistMapper: ArtistMapper,
    private val externalIdsMapper: ExternalIdsMapper,
    private val externalUrlsMapper: ExternalUrlsLocalDataMapper
) : BaseDataMapper<Track, TrackData>() {
    override fun mapToEntity(model: TrackData?): Track {
        return Track(
            album = albumMapper.mapToEntity(model?.album),
            artists = artistMapper.mapListToEntities(model?.artists),
            availableMarkets = model?.availableMarkets,
            discNumber = model?.discNumber,
            durationMs = model?.durationMs ?: DEFAULT_INT,
            episode = model?.episode,
            explicit = model?.explicit,
            externalIds = externalIdsMapper.mapToEntity(model?.externalIds),
            externalUrls = externalUrlsMapper.mapToEntity(model?.externalUrls),
            href = model?.href,
            id = model?.id,
            isLocal = model?.isLocal,
            name = model?.name,
            popularity = model?.popularity,
            previewUrl = model?.previewUrl,
            track = model?.track,
            trackNumber = model?.trackNumber,
            type = model?.type,
            uri = model?.uri
        )
    }
}