package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest

interface SaveTokenUseCase: BaseUseCaseWithRequest<String, Unit> {
    override suspend fun invoke(param: String)
}

class SaveTokenUseCaseImpl(private val repository: Repository): SaveTokenUseCase {
    override suspend fun invoke(param: String) {
        return repository.saveToken(param)
    }
}