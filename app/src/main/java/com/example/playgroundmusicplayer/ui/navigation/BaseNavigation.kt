package com.example.playgroundmusicplayer.ui.navigation

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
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
import com.example.playgroundmusicplayer.utils.SYNC_PROGRESS_TRACK
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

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
    val lifecycleOwner = LocalLifecycleOwner.current
    val lifecycleState by lifecycleOwner.lifecycle.currentStateFlow.collectAsState()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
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

    val isShowBottomNav = remember(navBackStackEntry) {
        navBackStackEntry?.destination?.hasRoute<Routes.Login>() == false
    }

    val selectedIndex = remember(navBackStackEntry) {
        listBottomNavigation.indexOfFirst { item ->
            navBackStackEntry?.destination?.hasRoute(item.routes::class) == true
        }.coerceAtLeast(0)
    }

    var progressMusic by remember { mutableFloatStateOf(0f) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val sheetStateDevice = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    var isShowBottomSheet by remember { mutableStateOf(false) }
    var isShowBottomSheetDevice by remember { mutableStateOf(false) }

    LaunchedEffect(key1 = Unit) {
        navigatorVM.getToken()
    }

    LaunchedEffect(lifecycleState) {
        when (lifecycleState) {
            Lifecycle.State.DESTROYED -> {}
            Lifecycle.State.INITIALIZED -> {}
            Lifecycle.State.CREATED -> {}
            Lifecycle.State.STARTED -> {}
            Lifecycle.State.RESUMED -> {
                playbackVm.getCurrentlyPlaying(context)
            }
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
                val isShouldSyncProgress = p1?.getBooleanExtra(SYNC_PROGRESS_TRACK, false)
                progressMusic = progressElapsed?.toFloat() ?: 0f
                if (isShouldSyncProgress == true) {
                    playbackVm.getCurrentlyPlaying(context)
                }

                if (finishTrack == true) {
                    runBlocking {
                        delay(500.milliseconds)
                        playbackVm.getCurrentlyPlaying(context)
                    }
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
        bottomBar = {
            Column(
                modifier = Modifier
                    .background(Color.Transparent)
            ) {
                if (isShowBottomNav) {
                    if (progressMusic > 0f) {
                        MiniPlayer(
                            modifier = Modifier.clickable {
                                isShowBottomSheet = true
                            },
                            progressMusic = progressMusic,
                            playerEntity = playbackState.currentTrack ?: Track(),
                            isPlay = playbackState.isPlay,
                            currentDevice = playbackState.device?.name ?: DEFAULT_STRING,
                            onProgressChange = { progress -> progressMusic = progress },
                            onClickDevice = { isShowBottomSheetDevice = true },
                            onClickPlay = {
                                if (playbackState.isPlay) {
                                    playbackVm.pauseMusic(context, progressMusic)
                                } else {
                                    playbackVm.playOrResumeMusic(
                                        context = context,
                                        uri = playbackState.currentTrack?.uri ?: DEFAULT_STRING,
                                        progress = progressMusic,
                                        contextUri = playbackState.contextUri,
                                    )
                                }
                            }
                        )
                    }
                    CustomBottomNavigation(
                        modifier = Modifier.padding(WindowInsets.navigationBars.asPaddingValues()),
                        navigationItems = listBottomNavigation,
                        selectedIndex = selectedIndex
                    ) { _, route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        val paddingValues = PaddingValues(
            start = innerPadding.calculateStartPadding(LocalLayoutDirection.current),
            top = innerPadding.calculateTopPadding(),
            end = innerPadding.calculateEndPadding(LocalLayoutDirection.current),
            bottom = 0.dp
        )
        NavHost(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues),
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
                    playlistId = playlistId,
                    playbackVm = playbackVm,
                    openDevicesSheet = { uri, track ->
                        playbackVm.setTrackUri(uri, track)
                        isShowBottomSheetDevice = true
                    },
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
        if (isShowBottomSheet) {
            val playerVm = hiltViewModel<PlayerViewModel>()
            WithViewModelStoreOwner(sheetState.isVisible) {
                PlayerBottomSheet(
                    sheetState = sheetState,
                    track = playbackState.currentTrack ?: Track(),
                    contextUri = playbackState.contextUri,
                    playlistName = playbackState.playlistName ?: DEFAULT_STRING,
                    activeDevice = playbackState.device?.name ?: DEFAULT_STRING,
                    vm = playerVm,
                    isPlay = playbackState.isPlay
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
                        if (playbackState.isPlay) {
                            Log.d("TAG_DEVICES_ON_CLICK", device.id.toString())
                            playbackVm.transferPlayback(device.id.toString())
                        } else {
                            playbackVm.playOrResumeMusic(
                                context = context,
                                uri = playbackState.currentTrack?.uri.toString(),
                                contextUri = playbackState.contextUri,
                                progress = progressMusic,
                                device = device,
                            )
                        }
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