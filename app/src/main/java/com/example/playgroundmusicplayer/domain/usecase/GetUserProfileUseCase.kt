package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.UserProfile
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface GetUserProfileUseCase: BaseUseCase<Flow<Resource<UserProfile>>> {
    override suspend fun invoke(): Flow<Resource<UserProfile>>
}

class GetUserProfileUseCaseImpl(private val repository: Repository): GetUserProfileUseCase {
    override suspend fun invoke(): Flow<Resource<UserProfile>> {
        return repository.getUserProfile()
    }
}