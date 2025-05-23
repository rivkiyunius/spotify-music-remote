package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.UserTopArtist
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetUserTopArtistUseCase : BaseUseCase<Flow<Resource<List<UserTopArtist>>>> {
    override suspend fun invoke(): Flow<Resource<List<UserTopArtist>>>
}

class GetUserTopArtistUseCaseImpl @Inject constructor(private val repository: Repository) :
    GetUserTopArtistUseCase {
    override suspend fun invoke(): Flow<Resource<List<UserTopArtist>>> {
        return repository.getUserTopArtist()
    }
}