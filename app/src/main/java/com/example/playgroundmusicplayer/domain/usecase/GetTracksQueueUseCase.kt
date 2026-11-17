package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.PlayerQueueDTO
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface GetTracksQueueUseCase: BaseUseCase<Flow<Resource<PlayerQueueDTO>>> {
    override suspend fun invoke(): Flow<Resource<PlayerQueueDTO>>
}

class GetTracksQueueUseCaseImpl(private val repository: Repository): GetTracksQueueUseCase {
    override suspend fun invoke(): Flow<Resource<PlayerQueueDTO>> {
        return repository.getUserQueue()
    }
}