package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ExternalUrlsLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.FollowersLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ImagesLocalDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopArtistData
import com.example.playgroundmusicplayer.domain.entity.UserTopArtist
import javax.inject.Inject

class UserTopArtistMapper @Inject constructor(
    private val externalUrlsMapper: ExternalUrlsLocalDataMapper,
    private val followersMapper: FollowersLocalDataMapper,
    private val imagesLocalDataMapper: ImagesLocalDataMapper
) :
    BaseDataMapper<UserTopArtist, UserTopArtistData.Item>() {
    override fun mapToEntity(model: UserTopArtistData.Item?): UserTopArtist {
        return UserTopArtist(
            externalUrls = model?.externalUrls?.let { externalUrlsMapper.mapToEntity(it) },
            followers = model?.followers?.let { followersMapper.mapToEntity(it) },
            genres = model?.genres,
            href = model?.href,
            id = model?.id,
            images = imagesLocalDataMapper.mapListToEntities(model?.images),
            name = model?.name,
            popularity = model?.popularity,
            type = model?.type,
            uri = model?.uri
        )
    }

}