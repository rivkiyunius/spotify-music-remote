package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.PlaybackDTO
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface GetPlaybackStateUseCase : BaseUseCase<Flow<Resource<PlaybackDTO>>> {
    override suspend fun invoke(): Flow<Resource<PlaybackDTO>>
}

class GetPlaybackStateUseCaseImpl(private val repository: Repository) : GetPlaybackStateUseCase {
    override suspend fun invoke(): Flow<Resource<PlaybackDTO>> = repository.getPlaybackState()
}