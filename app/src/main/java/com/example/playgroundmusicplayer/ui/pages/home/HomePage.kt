package com.example.playgroundmusicplayer.ui.pages.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.playgroundmusicplayer.ui.navigation.Routes
import com.example.playgroundmusicplayer.ui.pages.home.components.HeadersProfile
import com.example.playgroundmusicplayer.ui.pages.home.components.LastListenSkeleton
import com.example.playgroundmusicplayer.ui.pages.home.components.LastListenMusic
import com.example.playgroundmusicplayer.ui.pages.home.components.SectionHorizontalPlaylist
import com.example.playgroundmusicplayer.ui.pages.home.components.SectionSkeleton
import com.example.playgroundmusicplayer.ui.pages.home.viewmodel.HomeViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomePage(
    modifier: Modifier = Modifier,
    homeVM: HomeViewModel = hiltViewModel(),
    navigateTo: (route: Routes) -> Unit
) {
    val state = homeVM.uiState.collectAsState().value

    Scaffold(
        topBar = {
            HeadersProfile(
                imageUrl = state.userProfile?.images?.getOrNull(0)?.url ?: "",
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
            LazyColumn(
                contentPadding = PaddingValues(
                    bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
                )
            ) {
                item {
                    val lastListenModifier = Modifier
                        .height(250.dp)
                        .padding(top = 16.dp)
                    if (state.isLoadingLastListen) {
                        LastListenSkeleton(modifier = lastListenModifier)
                    } else {
                        state.userTopArtist?.let {
                            LastListenMusic(
                                modifier = lastListenModifier,
                                topArtist = it
                            )
                        }
                    }

                }
                item {
                    if (state.isLoadingSectionOne) {
                        SectionSkeleton()
                        return@item
                    }

                    SectionHorizontalPlaylist(
                        modifier.padding(top = 16.dp),
                        titleSection = "Today's biggest hits",
                        playlist = state.playlistSectionOne?.playlists?.items ?: listOf()
                    ) { playlistId ->
                        navigateTo(Routes.Playlist(playlistId = playlistId))
                    }
                }
                item {
                    if (state.isLoadingSectionTwo) {
                        SectionSkeleton()
                        return@item
                    }

                    SectionHorizontalPlaylist(
                        modifier.padding(top = 16.dp),
                        titleSection = "Throwback",
                        playlist = state.playlistSectionTwo?.playlists?.items ?: listOf()
                    ) { playlistId ->
                        navigateTo(Routes.Playlist(playlistId = playlistId))
                    }
                }
                item {
                    if (state.isLoadingSectionThree) {
                        SectionSkeleton()
                        return@item
                    }

                    SectionHorizontalPlaylist(
                        modifier.padding(top = 16.dp),
                        titleSection = "Chill",
                        playlist = state.playlistSectionThree?.playlists?.items ?: listOf()
                    ) { playlistId ->
                        navigateTo(Routes.Playlist(playlistId = playlistId))
                    }
                }
                item {
                    Spacer(
                        modifier = Modifier.height(
                            WindowInsets.navigationBars.asPaddingValues()
                                .calculateBottomPadding() + 110.dp
                        )
                    )
                }
            }
        }
    }
}