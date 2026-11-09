package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.source.local.entity.VideoThumbnailEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.VideoThumbnail
import javax.inject.Inject

class VideoThumbnailLocalDataMapper @Inject constructor() {
    fun mapToEntity(domain: VideoThumbnail?): VideoThumbnailEntity {
        return VideoThumbnailEntity().apply {
            url = domain?.url
        }
    }

    fun mapToDomain(entity: VideoThumbnailEntity?): VideoThumbnail {
        return VideoThumbnail(
            url = entity?.url
        )
    }
}
