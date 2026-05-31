package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.PlaybackDTO
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface GetCurrentlyPlayUseCase : BaseUseCase<Flow<Resource<PlaybackDTO>>> {
    override suspend fun invoke(): Flow<Resource<PlaybackDTO>>
}

class GetCurrentlyPlayUseCaseImpl(private val repository: Repository) : GetCurrentlyPlayUseCase {
    override suspend fun invoke(): Flow<Resource<PlaybackDTO>> {
        return repository.getCurrentlyPlay()
    }
}