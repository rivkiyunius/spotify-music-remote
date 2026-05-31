package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.PlaybackDTO
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface SkipToNextSongUseCase : BaseUseCaseWithRequest<String, Flow<Resource<PlaybackDTO>>> {
    override suspend fun invoke(param: String): Flow<Resource<PlaybackDTO>>
}

class SkipToNextSongUseCaseImpl(private val repository: Repository) : SkipToNextSongUseCase {
    override suspend fun invoke(param: String): Flow<Resource<PlaybackDTO>> {
        return repository.skipToNextSong(param)
    }

}