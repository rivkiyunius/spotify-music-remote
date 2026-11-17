package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.EmptyDTO
import com.example.playgroundmusicplayer.domain.entity.PlayerRequest
import com.example.playgroundmusicplayer.domain.entity.TracksRequest
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PlayOrResumeMusicUseCase :
    BaseUseCaseWithRequest<TracksRequest, Flow<Resource<EmptyDTO>>> {
    override suspend fun invoke(param: TracksRequest): Flow<Resource<EmptyDTO>>
}

class PlayOrPauseMusicUseCaseImpl(private val repository: Repository) : PlayOrResumeMusicUseCase {
    override suspend fun invoke(param: TracksRequest): Flow<Resource<EmptyDTO>> {
        val request = PlayerRequest(positionMs = param.progress).also {
            if (param.contextUri != null && param.contextUri != "") {
                it.contextUri = param.contextUri
                it.offset = PlayerRequest.OffsetData(uri = param.uri)
            } else {
                it.uris = listOf(param.uri)
            }
        }
        return repository.playOrResumeMusic(param.deviceId, request)
    }

}