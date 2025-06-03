package com.example.playgroundmusicplayer.ui.navigation

import androidx.annotation.StringRes
import com.example.playgroundmusicplayer.R

enum class MusicScreen(@StringRes val title: Int, @StringRes val route: Int) {
    Search(title = R.string.search, route = R.string.search),
    Login(title = R.string.title_login, route = R.string.title_login),
    Home(title = R.string.home, route = R.string.home),
    Playlist(title = R.string.playlist, route = R.string.playlist),
}