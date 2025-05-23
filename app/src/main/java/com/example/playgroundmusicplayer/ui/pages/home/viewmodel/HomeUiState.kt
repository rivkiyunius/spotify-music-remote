package com.example.playgroundmusicplayer.ui.pages.home.viewmodel

import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistEntity
import com.example.playgroundmusicplayer.domain.entity.UserProfile
import com.example.playgroundmusicplayer.domain.entity.UserTopArtist
import com.example.playgroundmusicplayer.domain.entity.UserTopTracks
import com.example.playgroundmusicplayer.utils.AudioTypeEnum

data class HomeUiState(
    val userProfile: UserProfile? = null,
    val audioType: AudioTypeEnum = AudioTypeEnum.All,
    val userTopArtist: List<UserTopArtist>? = listOf(),
    val userTopTracks: List<UserTopTracks>? = listOf(),
    val biggestPlaylist: SearchPlaylistEntity? = SearchPlaylistEntity(),
    val devices: Devices? = Devices(),
    val selectedDevice: Devices.Device? = Devices.Device()
)
