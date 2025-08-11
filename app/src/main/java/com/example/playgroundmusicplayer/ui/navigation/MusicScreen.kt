package com.example.playgroundmusicplayer.ui.navigation

import androidx.annotation.StringRes
import com.example.playgroundmusicplayer.R
import kotlinx.serialization.Serializable
import okhttp3.Route

enum class MusicScreen(@StringRes val title: Int, @StringRes val route: Int) {
    Search(title = R.string.search, route = R.string.search),
    Login(title = R.string.title_login, route = R.string.title_login),
    Home(title = R.string.home, route = R.string.home),
    Playlist(title = R.string.playlist, route = R.string.playlist),
}

@Serializable
sealed class Routes {
    @Serializable
    data object Login : Routes()

    @Serializable
    data object Home : Routes()

    @Serializable
    data class Playlist(val playlistId: String) : Routes()

    @Serializable
    data object Search : Routes()

    @Serializable
    data object Devices : Routes()
}