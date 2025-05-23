package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface GetPlaylistUseCase : BaseUseCaseWithRequest<String, Flow<Resource<Playlist>>> {
    override suspend fun invoke(param: String): Flow<Resource<Playlist>>
}

class GetPlaylistUseCaseImpl(private val repository: Repository) : GetPlaylistUseCase {
    override suspend fun invoke(param: String): Flow<Resource<Playlist>> {
        return repository.getPlaylist(param)
    }
}