package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.AlbumData
import com.example.playgroundmusicplayer.domain.entity.commonentity.Album
import javax.inject.Inject

class AlbumMapper @Inject constructor(
    private val artistMapper: ArtistMapper,
    private val externalUrlsLocalDataMapper: ExternalUrlsLocalDataMapper,
    private val imageMapper: ImagesLocalDataMapper
) : BaseDataMapper<Album, AlbumData>() {
    override fun mapToEntity(model: AlbumData?): Album {
        return Album(
            albumType = model?.albumType,
            artists = artistMapper.mapListToEntities(model?.artists),
            availableMarkets = model?.availableMarkets,
            externalUrls = model?.externalUrls?.let { externalUrlsLocalDataMapper.mapToEntity(it) },
            href = model?.href,
            id = model?.id,
            images = imageMapper.mapListToEntities(model?.images),
            isPlayable = model?.isPlayable,
            name = model?.name,
            releaseDate = model?.releaseDate,
            releaseDatePrecision = model?.releaseDatePrecision,
            totalTracks = model?.totalTracks,
            type = model?.type,
            uri = model?.uri
        )
    }
}