package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistEntity
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter

interface SearchPlaylistUseCase :
    BaseUseCaseWithRequest<String, Flow<Resource<SearchPlaylistEntity>>> {
    override suspend fun invoke(param: String): Flow<Resource<SearchPlaylistEntity>>
}

class SearchPlaylistUseCaseImpl(private val repository: Repository) : SearchPlaylistUseCase {
    override suspend fun invoke(param: String): Flow<Resource<SearchPlaylistEntity>> {
        val result = repository.getSearchPlaylists(param).filter { it.data?.playlists?.items != null }
        return result
    }
}