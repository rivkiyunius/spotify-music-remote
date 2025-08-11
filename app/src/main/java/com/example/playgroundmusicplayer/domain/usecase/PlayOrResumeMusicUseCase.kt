package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.EmptyEntity
import com.example.playgroundmusicplayer.domain.entity.PlayerRequest
import com.example.playgroundmusicplayer.domain.entity.TracksRequest
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PlayOrResumeMusicUseCase :
    BaseUseCaseWithRequest<TracksRequest, Flow<Resource<EmptyEntity>>> {
    override suspend fun invoke(param: TracksRequest): Flow<Resource<EmptyEntity>>
}

class PlayOrPauseMusicUseCaseImpl(private val repository: Repository) : PlayOrResumeMusicUseCase {
    override suspend fun invoke(param: TracksRequest): Flow<Resource<EmptyEntity>> {
        val request = PlayerRequest(positionMs = param.progress).also {
            if (param.uri.contains(Regex.fromLiteral("track"))) {
                it.uris = listOf(param.uri)
            } else {
                it.contextUri = param.uri
                it.offset = PlayerRequest.OffsetData(param.offset)
            }
        }
        return repository.playOrResumeMusic(param.deviceId, request)
    }

}