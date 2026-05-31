package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.TracksData
import com.example.playgroundmusicplayer.domain.entity.commonentity.Tracks
import javax.inject.Inject

class TracksMapper @Inject constructor(private val itemTracksMapper: ItemTracksMapper) :
    BaseDataMapper<Tracks, TracksData>() {
    override fun mapToEntity(model: TracksData?): Tracks {
        return Tracks(
            href = model?.href,
            total = model?.total,
            items = itemTracksMapper.mapListToEntities(model?.items),
            limit = model?.limit,
            next = model?.next,
            offset = model?.offset,
            previous = model?.previous
        )
    }
}

class ItemTracksMapper @Inject constructor(
    private val trackMapper: TrackMapper,
    private val addedByMapper: AddedByMapper,
    private val videoThumbnailMapper: VideoThumbnailMapper
) :
    BaseDataMapper<Tracks.Item, TracksData.Item>() {
    override fun mapToEntity(model: TracksData.Item?): Tracks.Item {
        return Tracks.Item(
            track = trackMapper.mapToEntity(model?.track),
            addedAt = model?.addedAt,
            addedBy = addedByMapper.mapToEntity(model?.addedBy),
            isLocal = model?.isLocal,
            primaryColor = model?.primaryColor,
            videoThumbnail = videoThumbnailMapper.mapToEntity(model?.videoThumbnail)
        )
    }

}