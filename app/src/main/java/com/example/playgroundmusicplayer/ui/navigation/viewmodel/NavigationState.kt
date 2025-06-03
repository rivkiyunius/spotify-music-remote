package com.example.playgroundmusicplayer.ui.navigation.viewmodel

import com.example.playgroundmusicplayer.domain.entity.commonentity.Track

data class NavigationState(
    val hasBeenLogin: Boolean = false,
    val errorMessage: String? = "",
    val playerInfo: Track? = Track(),
    val isPlay: Boolean = false
)
