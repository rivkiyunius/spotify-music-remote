package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PauseMusicUseCase : BaseUseCase<Flow<Resource<String>>> {
    override suspend fun invoke(): Flow<Resource<String>>
}

class PauseMusicUseCaseImpl(private val repository: Repository) : PauseMusicUseCase {
    override suspend fun invoke(): Flow<Resource<String>> {
        return repository.pauseMusic()
    }
}