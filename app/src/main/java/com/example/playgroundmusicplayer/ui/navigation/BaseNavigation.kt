package com.example.playgroundmusicplayer.ui.navigation

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.ui.navigation.bottomnavigation.BottomNavigationItem
import com.example.playgroundmusicplayer.ui.navigation.bottomnavigation.CustomBottomNavigation
import com.example.playgroundmusicplayer.ui.navigation.viewmodel.NavigationViewModel
import com.example.playgroundmusicplayer.ui.pages.devices.DevicesBottomSheet
import com.example.playgroundmusicplayer.ui.pages.home.HomePage
import com.example.playgroundmusicplayer.ui.pages.login.LoginPage
import com.example.playgroundmusicplayer.ui.pages.player.PlayerBottomSheet
import com.example.playgroundmusicplayer.ui.pages.playlist.PlaylistPage
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import com.example.playgroundmusicplayer.utils.PLAY
import com.example.playgroundmusicplayer.utils.PLAYBACK_ACTION
import com.example.playgroundmusicplayer.utils.PLAYER_TICK
import com.example.playgroundmusicplayer.utils.PROGRESS_ELAPSED
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import com.example.playgroundmusicplayer.utils.millisecondsToSecond

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun BaseNavigation(
    modifier: Modifier,
    navController: NavHostController = rememberNavController(),
    navigatorVM: NavigationViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state = navigatorVM.uiState.collectAsState().value
    var selectedIndex by remember { mutableIntStateOf(0) }
    var isShowBottomNav by remember { mutableStateOf(false) }
    var progressMusic by remember { mutableFloatStateOf(0f) }
    val navBackSentry by navController.currentBackStackEntryAsState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val sheetStateDevice = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    var isShowBottomSheet by remember { mutableStateOf(false) }
    var isShowBottomSheetDevice by remember { mutableStateOf(false) }

    navBackSentry?.destination?.let {
        isShowBottomNav = it.route != MusicScreen.Login.name
    }

    val listBottomNavigation = listOf(
        BottomNavigationItem(
            title = stringResource(MusicScreen.Home.title),
            icon = Icons.Rounded.Home,
            route = stringResource(MusicScreen.Home.route)
        ),
        BottomNavigationItem(
            title = stringResource(MusicScreen.Search.title),
            icon = Icons.Rounded.Search,
            route = stringResource(MusicScreen.Search.route)
        )
    )

    LaunchedEffect(key1 = Unit) {
        navigatorVM.getToken()
    }

    LaunchedEffect(key1 = state.hasBeenLogin) {
        if (state.hasBeenLogin) {
            navController.navigate(MusicScreen.Home.name) {
                popUpTo(MusicScreen.Login.name) {
                    inclusive = true
                }
            }
        }
    }

    DisposableEffect(context) {
        val intentFilter = IntentFilter()
        intentFilter.addAction(PLAYER_TICK)
        val broadcast = object : BroadcastReceiver() {
            @RequiresApi(Build.VERSION_CODES.TIRAMISU)
            override fun onReceive(p0: Context?, p1: Intent?) {
                val progressElapsed = p1?.getLongExtra(PROGRESS_ELAPSED, 0L)
                val trackInfo = p1?.getParcelableExtra(TRACK_INFO, Track::class.java)
                val playbackAction = p1?.getStringExtra(PLAYBACK_ACTION)
                progressMusic = progressElapsed?.toFloat() ?: 0f
                navigatorVM.savePlayerInfo(trackInfo ?: Track())
                navigatorVM.updatePlaybackAction(playbackAction == PLAY)
            }
        }

        ContextCompat.registerReceiver(
            context,
            broadcast,
            intentFilter,
            RECEIVER_NOT_EXPORTED
        )

        onDispose {
            context.unregisterReceiver(broadcast)
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            Column {
                if (isShowBottomNav) {
                    if (progressMusic > 0f) {
                        MiniPlayer(
                            modifier = Modifier.clickable {
                                isShowBottomSheet = true
                            },
                            progressMusic = progressMusic,
                            playerEntity = state.playerInfo ?: Track(),
                            isPlay = state.isPlay,
                            onProgressChange = { progress -> progressMusic = progress },
                            onClickDevice = { isShowBottomSheetDevice = true },
                            onClickPlay = {
                                if (state.isPlay) {
                                    navigatorVM.pauseMusic(context, progressMusic)
                                } else {
                                    navigatorVM.playOrPauseMusic(
                                        context = context,
                                        uri = state.playerInfo?.uri ?: DEFAULT_STRING,
                                        progress = progressMusic,
                                        duration = state.playerInfo?.durationMs?.millisecondsToSecond()
                                            ?: 0,
                                        isPlayed = true
                                    )
                                }
                            }
                        )
                    }
                    CustomBottomNavigation(
                        navigationItems = listBottomNavigation,
                        selectedIndex = selectedIndex
                    ) { index, route ->
                        selectedIndex = index
                        navController.navigate(route)
                    }
                }
            }
        }
    ) { innerPadding ->
        Box {
            NavHost(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding),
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
            if (isShowBottomSheet) {
                PlayerBottomSheet(
                    sheetState = sheetState,
                    track = state.playerInfo ?: Track(),
                    isFromMiniPlayer = true
                ) { isPlay ->
                    isShowBottomSheet = false
                    navigatorVM.updatePlaybackAction(isPlay)
                }
            }
            if (isShowBottomSheetDevice) {
                DevicesBottomSheet(sheetState = sheetStateDevice) {
                    isShowBottomSheetDevice = false
                }
            }
        }
    }
}