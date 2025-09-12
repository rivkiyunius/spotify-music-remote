package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ExternalUrlsLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.TrackMapper
import com.example.playgroundmusicplayer.data.source.response.PlaybackData
import com.example.playgroundmusicplayer.domain.entity.PlaybackEntity
import javax.inject.Inject

class PlaybackMapper @Inject constructor(
    private val deviceMapper: DeviceMapper,
    private val trackMapper: TrackMapper,
    private val actionsMapper: ActionsMapper,
    private val contextMapper: ContextMapper
) : BaseDataMapper<PlaybackEntity, PlaybackData>() {
    override fun mapToEntity(model: PlaybackData?): PlaybackEntity {
        return PlaybackEntity(
            device = deviceMapper.mapToEntity(model?.device),
            repeatState = model?.repeatState ?: "",
            shuffleState = model?.shuffleState ?: false,
            timestamp = model?.timestamp ?: 0,
            item = trackMapper.mapToEntity(model?.item),
            actions = actionsMapper.mapToEntity(model?.actions),
            context = contextMapper.mapToEntity(model?.context),
            progressMs = model?.progressMs ?: 0,
            isPlaying = model?.isPlaying ?: false,
            smartShuffle = model?.smartShuffle ?: false,
            currentlyPlayingType = model?.currentlyPlayingType ?: ""
        )
    }
}

class ActionsMapper @Inject constructor(private val disallowsMapper: DisallowsMapper) :
    BaseDataMapper<PlaybackEntity.Actions, PlaybackData.Actions>() {
    override fun mapToEntity(model: PlaybackData.Actions?): PlaybackEntity.Actions {
        return PlaybackEntity.Actions(
            disallows = disallowsMapper.mapToEntity(model?.disallows)
        )
    }
}

class DisallowsMapper @Inject constructor() :
    BaseDataMapper<PlaybackEntity.Actions.Disallows, PlaybackData.Actions.Disallows>() {
    override fun mapToEntity(model: PlaybackData.Actions.Disallows?): PlaybackEntity.Actions.Disallows {
        return PlaybackEntity.Actions.Disallows(
            resuming = model?.resuming ?: false,
        )
    }

}

class ContextMapper @Inject constructor(private val externalUrlsLocalDataMapper: ExternalUrlsLocalDataMapper) :
    BaseDataMapper<PlaybackEntity.Context, PlaybackData.Context>() {
    override fun mapToEntity(model: PlaybackData.Context?): PlaybackEntity.Context {
        return PlaybackEntity.Context(
            externalUrlsLocalDataMapper.mapToEntity(model?.externalUrls),
            model?.href ?: "",
            model?.type ?: "",
            model?.uri ?: ""
        )
    }
}