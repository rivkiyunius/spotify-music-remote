package com.example.playgroundmusicplayer.ui.pages.playlist.viewmodel

import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist

data class PlaylistUiState(
    var isLoading: Boolean = true,
    var playlist: Playlist? = Playlist(),
)
