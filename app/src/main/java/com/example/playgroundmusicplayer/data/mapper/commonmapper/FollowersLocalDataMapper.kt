package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.FollowersData
import com.example.playgroundmusicplayer.domain.entity.commonentity.Followers
import javax.inject.Inject

class FollowersLocalDataMapper @Inject constructor() :
    BaseDataMapper<Followers, FollowersData>() {
    override fun mapToEntity(model: FollowersData?): Followers {
        return Followers(href = model?.href, total = model?.total)
    }
}