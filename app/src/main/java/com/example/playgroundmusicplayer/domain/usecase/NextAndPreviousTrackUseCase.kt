package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.PlaybackDTO
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.utils.NEXT
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf

interface NextAndPreviousTrackUseCase : BaseUseCaseWithRequest<Pair<String, String>, Flow<Resource<PlaybackDTO>>> {
    override suspend fun invoke(param: Pair<String, String>): Flow<Resource<PlaybackDTO>>
}

class NextAndPreviousTrackUseCaseImpl(private val repository: Repository) : NextAndPreviousTrackUseCase {
    override suspend fun invoke(param: Pair<String, String>): Flow<Resource<PlaybackDTO>> {
        val result = if (param.second == NEXT) {
            repository.skipToNextSong(param.first).first()
        } else {
            repository.previousSong(param.first).first()
        }

        delay(timeMillis = 500L)
        return if (result is Resource.Success<*>) repository.getCurrentlyPlay() else flowOf(
            Resource.Error("Failed to skip to next song")
        )
    }

}