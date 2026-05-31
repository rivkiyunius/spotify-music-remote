package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ArtistData
import com.example.playgroundmusicplayer.domain.entity.commonentity.Artist
import javax.inject.Inject

class ArtistMapper @Inject constructor(private val externalUrlsMapper: ExternalUrlsLocalDataMapper) :
    BaseDataMapper<Artist, ArtistData>() {
    override fun mapToEntity(model: ArtistData?): Artist {
        return Artist(
            externalUrls = model?.externalUrls?.let { externalUrlsMapper.mapToEntity(it) },
            href = model?.href,
            id = model?.id,
            name = model?.name,
            type = model?.type,
            uri = model?.uri
        )
    }

}