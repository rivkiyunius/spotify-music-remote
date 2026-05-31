package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ExternalUrlsLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.FollowersLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ImagesLocalDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserProfileData
import com.example.playgroundmusicplayer.domain.entity.UserProfile
import javax.inject.Inject

class UserProfileLocalDataMapper @Inject constructor(
    private val externalUriLocalDataMapper: ExternalUrlsLocalDataMapper,
    private val followersLocalDataMapper: FollowersLocalDataMapper,
    private val imagesLocalDataMapper: ImagesLocalDataMapper
) :
    BaseDataMapper<UserProfile, UserProfileData>() {

    override fun mapToEntity(model: UserProfileData?): UserProfile {
        return UserProfile(
            displayName = model?.displayName,
            href = model?.href,
            externalUrls = model?.externalUrls?.let { externalUriLocalDataMapper.mapToEntity(it) },
            followers = model?.followers?.let { followersLocalDataMapper.mapToEntity(it) },
            id = model?.id,
            images = imagesLocalDataMapper.mapListToEntities(model?.images),
            type = model?.type,
            uri = model?.uri,
        )
    }
}