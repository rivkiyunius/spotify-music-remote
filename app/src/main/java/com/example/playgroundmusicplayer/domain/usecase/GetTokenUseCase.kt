package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase

interface GetTokenUseCase : BaseUseCase<String> {
    override suspend fun invoke(): String
}

class GetTokenUseCaseImpl(private val repository: Repository) : GetTokenUseCase {
    override suspend fun invoke(): String {
        return repository.getToken() ?: ""
    }
}