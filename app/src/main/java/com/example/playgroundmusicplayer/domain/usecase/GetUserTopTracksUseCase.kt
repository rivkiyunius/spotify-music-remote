package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.UserTopTracks
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetUserTopTracksUseCase : BaseUseCase<Flow<Resource<List<UserTopTracks>>>> {
    override suspend fun invoke(): Flow<Resource<List<UserTopTracks>>>
}

class GetUserTopTracksUseCaseImpl @Inject constructor(private val repository: Repository) :
    GetUserTopTracksUseCase {
    override suspend fun invoke(): Flow<Resource<List<UserTopTracks>>> {
        return repository.getUserTopTracks()
    }

}