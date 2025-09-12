package com.example.playgroundmusicplayer.ui.pages.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.playgroundmusicplayer.ui.navigation.MusicScreen
import com.example.playgroundmusicplayer.ui.navigation.Routes
import com.example.playgroundmusicplayer.ui.pages.home.components.HeadersProfile
import com.example.playgroundmusicplayer.ui.pages.home.components.LastListenMusic
import com.example.playgroundmusicplayer.ui.pages.home.components.SectionHorizontalPlaylist
import com.example.playgroundmusicplayer.ui.pages.home.viewmodel.HomeViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomePage(
    modifier: Modifier = Modifier,
    homeVM: HomeViewModel = hiltViewModel(),
    navigateTo: (route: Routes) -> Unit
) {
    val state = homeVM.uiState.collectAsState().value
//    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
//    var showBottomSheet by remember { mutableStateOf(false) }
//    var selectedTrack by remember { mutableStateOf(UserTopTracks()) }

//    LaunchedEffect(key1 = Any()) {
//        if (state.selectedDevice?.id?.isNotEmpty() == true)
//            showBottomSheet = true
//    }

    Scaffold(
        topBar = {
            HeadersProfile(
                modifier = modifier,
                imageUrl = state.userProfile?.images?.get(0)?.url.toString(),
                audioType = state.audioType
            ) { type ->
                homeVM.audioTypeOnClick(type)
            }
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn {
                item {
                    state.userTopArtist?.let {
                        LastListenMusic(
                            modifier = Modifier
                                .height(250.dp)
                                .padding(top = 16.dp),
                            topArtist = it
                        )
                    }
                }
                item {
                    SectionHorizontalPlaylist(
                        modifier.padding(top = 16.dp),
                        titleSection = "Today's biggest hits",
                        playlist = state.biggestPlaylist?.playlists?.items ?: listOf()
                    ) { playlistId ->
//                        showBottomSheet = true
                        navigateTo(Routes.Playlist(playlistId = playlistId))
                    }
                }
//                if (showBottomSheet) {
//                    item {
//                        PlayerBottomSheet(
//                            sheetState = sheetState,
//                            track = Track()
//                        ) {
//                            showBottomSheet = false
//                        }
//                    }
//                }
//                item {
//                    SectionHorizontalPlaylist(
//                        modifier.padding(top = 16.dp),
//                        titleSection = "Made For You",
//                        state = state
//                    )
//                }
//                item {
//                    SectionHorizontalPlaylist(
//                        modifier.padding(top = 16.dp),
//                        titleSection = "Recommended Stations",
//                        state = state
//                    )
//                }
//                item {
//                    SectionHorizontalPlaylist(
//                        modifier.padding(top = 16.dp),
//                        titleSection = "Today's biggest hits"
//                    )
//                }
            }
        }
    }
}