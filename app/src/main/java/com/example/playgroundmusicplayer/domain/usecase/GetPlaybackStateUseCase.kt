package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.PlaybackDTO
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import com.example.playgroundmusicplayer.utils.PLAYLIST
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf

interface GetPlaybackStateUseCase : BaseUseCase<Flow<Resource<PlaybackDTO>>> {
    override suspend fun invoke(): Flow<Resource<PlaybackDTO>>
}

class GetPlaybackStateUseCaseImpl(private val repository: Repository) : GetPlaybackStateUseCase {
    @OptIn(ExperimentalCoroutinesApi::class)
    override suspend fun invoke(): Flow<Resource<PlaybackDTO>> {
        return repository.getPlaybackState().flatMapLatest { resource ->
            when (resource) {
                is Resource.Success -> {
                    val playbackData = resource.data
                    val context = playbackData?.context

                    if (playbackData != null && context?.type == PLAYLIST && context.uri.isNotBlank()) {
                        val playlistId = extractPlaylistId(context.uri)
                        val playlistName = getPlaylistName(playlistId)
                        flowOf(Resource.Success(playbackData.copy(playlistName = playlistName)))
                    } else {
                        flowOf(resource)
                    }
                }

                is Resource.Error -> flowOf(Resource.Error(resource.message, resource.data))

                is Resource.Empty -> flowOf(Resource.Empty())
            }
        }
    }

    private fun extractPlaylistId(uri: String): String {
        return uri.substringAfterLast(":")
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private suspend fun getPlaylistName(playlistId: String): String {
        val result = repository.getPlaylist(playlistId).flatMapLatest { resource ->
            when (resource) {
                is Resource.Success -> {
                    flowOf(resource)
                }

                is Resource.Empty -> flowOf(Resource.Empty())
                is Resource.Error -> flowOf(Resource.Error(resource.message, resource.data))
            }
        }
        val playlistName = result.firstOrNull()?.data?.name
        return playlistName ?: DEFAULT_STRING
    }
}