package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.VideoThumbnailData
import com.example.playgroundmusicplayer.domain.entity.commonentity.VideoThumbnail
import javax.inject.Inject

class VideoThumbnailMapper @Inject constructor() :
    BaseDataMapper<VideoThumbnail, VideoThumbnailData>() {
    override fun mapToEntity(model: VideoThumbnailData?): VideoThumbnail {
        return VideoThumbnail(url = model?.url)
    }
}