package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.AlbumMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ArtistMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ExternalIdsMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ExternalUrlsLocalDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopTracksData
import com.example.playgroundmusicplayer.domain.entity.UserTopTracks
import javax.inject.Inject

class UserTopTracksMapper @Inject constructor(
    private val externalUrlsMapper: ExternalUrlsLocalDataMapper,
    private val albumMapper: AlbumMapper,
    private val artistMapper: ArtistMapper,
    private val externalIdsMapper: ExternalIdsMapper,
) :
    BaseDataMapper<UserTopTracks, UserTopTracksData.Item>() {
    override fun mapToEntity(model: UserTopTracksData.Item?): UserTopTracks {
        return UserTopTracks(
            album = model?.album?.let { albumMapper.mapToEntity(it) },
            artists = artistMapper.mapListToEntities(model?.artists),
            availableMarkets = model?.availableMarkets,
            discNumber = model?.discNumber,
            durationMs = model?.durationMs,
            explicit = model?.explicit,
            externalIds = model?.externalIds?.let { externalIdsMapper.mapToEntity(it) },
            externalUrls = model?.externalUrls?.let { externalUrlsMapper.mapToEntity(it) },
            href = model?.href,
            id = model?.id,
            isLocal = model?.isLocal,
            isPlayable = model?.isPlayable,
            name = model?.name,
            popularity = model?.popularity,
            previewUrl = model?.previewUrl,
            trackNumber = model?.trackNumber,
            type = model?.type,
            uri = model?.uri
        )
    }
}