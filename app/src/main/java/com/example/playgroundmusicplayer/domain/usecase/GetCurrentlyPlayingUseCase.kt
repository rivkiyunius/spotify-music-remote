package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.PlaybackEntity
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface GetCurrentlyPlayingUseCase : BaseUseCase<Flow<Resource<PlaybackEntity>>> {
    override suspend fun invoke(): Flow<Resource<PlaybackEntity>>
}

class GetCurrentlyPlayingUseCaseImpl(private val repository: Repository) : GetCurrentlyPlayingUseCase {
    override suspend fun invoke(): Flow<Resource<PlaybackEntity>> = repository.getCurrentlyPlaying()
}