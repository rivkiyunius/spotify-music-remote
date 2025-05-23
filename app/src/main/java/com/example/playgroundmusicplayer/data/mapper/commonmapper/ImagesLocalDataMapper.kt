package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.response.commonresponse.ImageData
import com.example.playgroundmusicplayer.domain.entity.commonentity.Image
import javax.inject.Inject

class ImagesLocalDataMapper @Inject constructor() :
    BaseDataMapper<Image, ImageData>() {
    override fun mapToEntity(model: ImageData?): Image {
        return Image(height = model?.height, url = model?.url, width = model?.width)
    }
}