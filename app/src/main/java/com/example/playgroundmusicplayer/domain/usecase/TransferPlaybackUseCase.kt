package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.EmptyDTO
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface TransferPlaybackUseCase : BaseUseCaseWithRequest<String, Flow<Resource<EmptyDTO>>> {
    override suspend fun invoke(param: String): Flow<Resource<EmptyDTO>>
}

class TransferPlaybackUseCaseImpl(private val repository: Repository) : TransferPlaybackUseCase {
    override suspend fun invoke(param: String): Flow<Resource<EmptyDTO>> =
        repository.transferPlayback(param)
}