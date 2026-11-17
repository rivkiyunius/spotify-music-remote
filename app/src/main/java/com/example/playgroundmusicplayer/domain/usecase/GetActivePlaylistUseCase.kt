package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

interface GetActivePlaylistUseCase: BaseUseCase<Flow<Playlist>> {
    override suspend fun invoke(): Flow<Playlist>
}

class GetActivePlaylistUseCaseImpl(private val repository: Repository): GetActivePlaylistUseCase {
    override suspend fun invoke(): Flow<Playlist>{
        return repository.getActivePlaylist()
    }
}