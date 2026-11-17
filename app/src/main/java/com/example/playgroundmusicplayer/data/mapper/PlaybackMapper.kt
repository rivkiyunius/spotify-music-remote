package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.ExternalUrlsLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.TrackMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData
import com.example.playgroundmusicplayer.domain.entity.PlaybackDTO
import javax.inject.Inject

class PlaybackMapper @Inject constructor(
    private val deviceMapper: DeviceMapper,
    private val trackMapper: TrackMapper,
    private val actionsMapper: ActionsMapper,
    private val contextMapper: ContextMapper
) : BaseDataMapper<PlaybackDTO, PlaybackData>() {
    override fun mapToEntity(model: PlaybackData?): PlaybackDTO {
        return PlaybackDTO(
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
            currentlyPlayingType = model?.currentlyPlayingType ?: "",
            playlistName = ""
        )
    }
}

class ActionsMapper @Inject constructor(private val disallowsMapper: DisallowsMapper) :
    BaseDataMapper<PlaybackDTO.Actions, PlaybackData.Actions>() {
    override fun mapToEntity(model: PlaybackData.Actions?): PlaybackDTO.Actions {
        return PlaybackDTO.Actions(
            disallows = disallowsMapper.mapToEntity(model?.disallows)
        )
    }
}

class DisallowsMapper @Inject constructor() :
    BaseDataMapper<PlaybackDTO.Actions.Disallows, PlaybackData.Actions.Disallows>() {
    override fun mapToEntity(model: PlaybackData.Actions.Disallows?): PlaybackDTO.Actions.Disallows {
        return PlaybackDTO.Actions.Disallows(
            resuming = model?.resuming ?: false,
        )
    }

}

class ContextMapper @Inject constructor(private val externalUrlsLocalDataMapper: ExternalUrlsLocalDataMapper) :
    BaseDataMapper<PlaybackDTO.Context, PlaybackData.Context>() {
    override fun mapToEntity(model: PlaybackData.Context?): PlaybackDTO.Context {
        return PlaybackDTO.Context(
            externalUrlsLocalDataMapper.mapToEntity(model?.externalUrls),
            model?.href ?: "",
            model?.type ?: "",
            model?.uri ?: ""
        )
    }
}