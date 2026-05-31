package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.PlaylistData
import com.example.playgroundmusicplayer.domain.entity.commonentity.Image
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import javax.inject.Inject

class PlaylistMapper @Inject constructor(
    private val externalUrlMapper: ExternalUrlsLocalDataMapper,
    private val imageMapper: ImagesLocalDataMapper,
    private val ownerMapper: OwnerMapper,
    private val tracksMapper: TracksMapper
) : BaseDataMapper<Playlist, PlaylistData>() {
    override fun mapToEntity(model: PlaylistData?): Playlist {
        return Playlist(
            collaborative = model?.collaborative,
            description = model?.description,
            externalUrls = externalUrlMapper.mapToEntity(model?.externalUrls),
            href = model?.href,
            id = model?.id,
            images = nullImageFilter(imageMapper.mapListToEntities(model?.images)),
            name = model?.name,
            owner = ownerMapper.mapToEntity(model?.owner),
            primaryColor = model?.primaryColor,
            public = model?.public,
            snapshotId = model?.snapshotId,
            tracks = tracksMapper.mapToEntity(model?.tracks),
            type = model?.type,
            uri = model?.uri
        )
    }

    private fun nullImageFilter(images: List<Image>): List<Image> {
        val result = images.filter { it.url != null }
        return result
    }
}