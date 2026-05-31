package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistDTO
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface SearchPlaylistUseCase :
    BaseUseCaseWithRequest<String, Flow<Resource<SearchPlaylistDTO>>> {
    override suspend fun invoke(param: String): Flow<Resource<SearchPlaylistDTO>>
}

class SearchPlaylistUseCaseImpl(private val repository: Repository) : SearchPlaylistUseCase {
    override suspend fun invoke(param: String): Flow<Resource<SearchPlaylistDTO>> {
        val result = repository.getSearchPlaylists(param)
        return result
    }
}