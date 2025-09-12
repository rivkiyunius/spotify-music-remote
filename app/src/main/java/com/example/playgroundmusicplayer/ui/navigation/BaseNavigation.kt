package com.example.playgroundmusicplayer.ui.navigation

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.ui.base.customviewmodel.WithViewModelStoreOwner
import com.example.playgroundmusicplayer.ui.navigation.bottomnavigation.BottomNavigationItem
import com.example.playgroundmusicplayer.ui.navigation.bottomnavigation.CustomBottomNavigation
import com.example.playgroundmusicplayer.ui.navigation.viewmodel.navigation.NavigationViewModel
import com.example.playgroundmusicplayer.ui.navigation.viewmodel.playback.PlaybackViewModel
import com.example.playgroundmusicplayer.ui.pages.devices.DevicesBottomSheet
import com.example.playgroundmusicplayer.ui.pages.devices.viewmodel.DevicesViewModel
import com.example.playgroundmusicplayer.ui.pages.home.HomePage
import com.example.playgroundmusicplayer.ui.pages.login.LoginPage
import com.example.playgroundmusicplayer.ui.pages.player.PlayerBottomSheet
import com.example.playgroundmusicplayer.ui.pages.player.viewmodel.PlayerViewModel
import com.example.playgroundmusicplayer.ui.pages.playlist.PlaylistPage
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import com.example.playgroundmusicplayer.utils.FINISH_TRACK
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
    navigatorVM: NavigationViewModel = hiltViewModel(),
    playbackVm: PlaybackViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val navigationState = navigatorVM.uiState.collectAsState().value
    val playbackState = playbackVm.uiState.collectAsState().value

    var selectedIndex by remember { mutableIntStateOf(0) }
    var isShowBottomNav by remember { mutableStateOf(false) }
    var progressMusic by remember { mutableFloatStateOf(0f) }
    val navBackSentry by navController.currentBackStackEntryAsState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val sheetStateDevice = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    var isShowBottomSheet by remember { mutableStateOf(false) }
    var isShowBottomSheetDevice by remember { mutableStateOf(false) }


    val listBottomNavigation = listOf(
        BottomNavigationItem(
            title = stringResource(MusicScreen.Home.title),
            icon = Icons.Rounded.Home,
            routes = Routes.Home
        ),
        BottomNavigationItem(
            title = stringResource(MusicScreen.Search.title),
            icon = Icons.Rounded.Search,
            routes = Routes.Search
        )
    )

    LaunchedEffect(key1 = Unit) {
        navigatorVM.getToken()
        navBackSentry?.destination?.let {
            isShowBottomNav = it.route != Routes.Login.toString()
        }
    }

    LaunchedEffect(key1 = navigationState.hasBeenLogin) {
        if (navigationState.hasBeenLogin) {
            navController.navigate(Routes.Home) {
                popUpTo(Routes.Login) {
                    inclusive = true
                }
            }
        }
    }

    LaunchedEffect(key1 = navigationState.hasBeenLogin) {
        playbackVm.getDevice()
        playbackVm.getCurrentlyPlaying(context)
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
                val finishTrack = p1?.getBooleanExtra(FINISH_TRACK, false)
                progressMusic = progressElapsed?.toFloat() ?: 0f
                Log.d("TAG_FINISH_TRACK", "onReceive: $finishTrack")
                if (finishTrack == true) {
                    playbackVm.getCurrentlyPlaying(context)
                } else {
                    playbackVm.savePlayerInfo(trackInfo ?: Track())
                    playbackVm.updatePlaybackAction(playbackAction == PLAY)
                }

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
                            playerEntity = playbackState.playerInfo ?: Track(),
                            isPlay = playbackState.isPlay,
                            onProgressChange = { progress -> progressMusic = progress },
                            onClickDevice = { isShowBottomSheetDevice = true },
                            onClickPlay = {
                                if (playbackState.isPlay) {
                                    playbackVm.pauseMusic(context, progressMusic)
                                } else {
                                    playbackVm.playOrResumeMusic(
                                        context = context,
                                        uri = playbackState.playerInfo?.uri ?: DEFAULT_STRING,
                                        progress = progressMusic,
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
        NavHost(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            navController = navController,
            startDestination = navigationState.initialNavigation,
        ) {

            composable<Routes.Login> {
                LoginPage()
            }
            composable<Routes.Home> { _ ->
                HomePage(modifier = Modifier) { route ->
                    navController.navigate(route)
                }
            }
            composable<Routes.Playlist> { backStackSentry ->
                val playlistId = backStackSentry.toRoute<Routes.Playlist>().playlistId
                PlaylistPage(
                    playlistId = playlistId, playbackVm = playbackVm,
                    openDevicesSheet = {
                        isShowBottomSheetDevice = true
                    }) { route ->
                    navController.navigate(route)

                }
            }
        }
        if (isShowBottomSheet) {
            val playerVm = hiltViewModel<PlayerViewModel>()
            WithViewModelStoreOwner(sheetState.isVisible) {
                PlayerBottomSheet(
                    sheetState = sheetState,
                    track = playbackState.playerInfo ?: Track(),
                    vm = playerVm,
                    isFromMiniPlayer = true
                ) { isPlay ->
                    isShowBottomSheet = false
                    playbackVm.updatePlaybackAction(isPlay)
                }
            }
        }
        if (isShowBottomSheetDevice) {
            val devicesVm = hiltViewModel<DevicesViewModel>()
            WithViewModelStoreOwner(sheetStateDevice.isVisible) {
                DevicesBottomSheet(
                    sheetState = sheetStateDevice,
                    viewModel = devicesVm,
                    onClickDevice = { device ->
                        playbackVm.playOrResumeMusic(
                            context = context,
                            uri = playbackState.playerInfo?.uri.toString(),
                            progress = progressMusic,
                            device = device,
                            isPlayed = true,
                        )
                        isShowBottomSheetDevice = false
                    },
                    onDismiss = {
                        isShowBottomSheetDevice = false
                    },
                )
            }
        }
    }
}