package com.example.playgroundmusicplayer.ui.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.playgroundmusicplayer.ui.navigation.viewmodel.NavigationViewModel
import com.example.playgroundmusicplayer.ui.pages.home.HomePage
import com.example.playgroundmusicplayer.ui.pages.login.LoginPage
import com.example.playgroundmusicplayer.ui.pages.playlist.PlaylistPage

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun BaseNavigation(
    modifier: Modifier,
    navController: NavHostController = rememberNavController(),
    navigatorVM: NavigationViewModel = hiltViewModel()
) {

    val state = navigatorVM.uiState.collectAsState().value

    LaunchedEffect(key1 = Unit) {
        navigatorVM.getToken()
    }

    LaunchedEffect(key1 = state.hasBeenLogin) {
        if (state.hasBeenLogin) {
            navController.navigate(MusicScreen.Home.name)
        }
    }

    NavHost(
        modifier = modifier.fillMaxSize(),
        navController = navController,
        startDestination = MusicScreen.Login.name
    ) {
        composable(MusicScreen.Login.name) {
            LoginPage()
        }
        composable(MusicScreen.Home.name) { _ ->
            HomePage(modifier = Modifier) { route ->
                navController.navigate(route)
            }
        }
        composable(
            route = "${MusicScreen.Playlist.name}/{playlistId}",
            arguments = listOf(navArgument("playlistId") { type = NavType.StringType })
        ) { backStackSentry ->
            val playlistId = backStackSentry.arguments?.getString("playlistId")
            playlistId?.let {
                PlaylistPage(playlistId = it) { route ->
                    navController.navigate(route)
                }
            }

        }
    }
}