package com.example.playgroundmusicplayer.ui.pages.home.viewmodel

import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistDTO
import com.example.playgroundmusicplayer.domain.entity.UserProfile
import com.example.playgroundmusicplayer.domain.entity.UserTopArtist
import com.example.playgroundmusicplayer.domain.entity.UserTopTracks
import com.example.playgroundmusicplayer.utils.AudioTypeEnum

data class HomeUiState(
    val userProfile: UserProfile? = null,
    val audioType: AudioTypeEnum = AudioTypeEnum.All,
    val userTopArtist: List<UserTopArtist>? = listOf(),
    val userTopTracks: List<UserTopTracks>? = listOf(),
    val playlistSectionOne: SearchPlaylistDTO? = SearchPlaylistDTO(),
    val playlistSectionTwo: SearchPlaylistDTO? = SearchPlaylistDTO(),
    val playlistSectionThree: SearchPlaylistDTO? = SearchPlaylistDTO(),
    val devices: Devices? = Devices(),
    val selectedDevice: Devices.Device? = Devices.Device(),
    val isLoadingLastListen: Boolean = false,
    val isLoadingSectionOne: Boolean = false,
    val isLoadingSectionTwo: Boolean = false,
    val isLoadingSectionThree: Boolean = false,
)
