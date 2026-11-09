package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseWithRequest

interface SaveActivePlaylistUseCase: BaseUseCaseWithRequest<Playlist, Unit> {
    override suspend fun invoke(param: Playlist)
}

class SaveActivePlaylistUseCaseImpl(private  val repository: Repository): SaveActivePlaylistUseCase {
    override suspend fun invoke(param: Playlist) {
        return repository.saveToActivePlaylist(param)
    }

}