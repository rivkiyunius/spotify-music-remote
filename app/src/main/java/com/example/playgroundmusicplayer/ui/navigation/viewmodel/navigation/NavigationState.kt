package com.example.playgroundmusicplayer.ui.navigation.viewmodel.navigation

import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.ui.navigation.Routes
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class NavigationState(
    val hasBeenLogin: Boolean = false,
    val errorMessage: String? = "",
    val playerInfo: Track? = Track(),
    val isPlay: Boolean = false,
    val deviceId: String? = DEFAULT_STRING,
    val initialNavigation: Routes = Routes.Login
)
