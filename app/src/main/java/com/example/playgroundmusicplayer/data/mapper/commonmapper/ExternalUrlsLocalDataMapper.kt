package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.ExternalUrlsData
import com.example.playgroundmusicplayer.domain.entity.commonentity.ExternalUrls
import javax.inject.Inject

class ExternalUrlsLocalDataMapper @Inject constructor() :
    BaseDataMapper<ExternalUrls, ExternalUrlsData>() {
    override fun mapToEntity(model: ExternalUrlsData?): ExternalUrls {
        return ExternalUrls(spotify = model?.spotify)
    }
}