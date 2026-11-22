package com.example.playgroundmusicplayer.ui.pages.playlist

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.domain.entity.commonentity.Tracks
import com.example.playgroundmusicplayer.ui.navigation.viewmodel.playback.PlaybackViewModel
import com.example.playgroundmusicplayer.ui.pages.playlist.components.ItemPlaylist
import com.example.playgroundmusicplayer.ui.pages.playlist.components.PlaylistSkeleton
import com.example.playgroundmusicplayer.ui.pages.playlist.viewmodel.PlaylistViewModel
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PlaylistPage(
    modifier: Modifier = Modifier,
    viewModel: PlaylistViewModel = hiltViewModel(),
    playbackVm: PlaybackViewModel,
    playlistId: String,
    openDevicesSheet: (String, Track) -> Unit,
    onBackClick: () -> Unit,
) {
    val context = LocalContext.current
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val state = viewModel.uiState.collectAsState().value
    val playbackState = playbackVm.uiState.collectAsState().value
    var dynamicImageSize by remember { mutableFloatStateOf(350f) }

    LaunchedEffect(playlistId) {
        viewModel.getPlaylist(playlistId)
    }

    LaunchedEffect(scrollBehavior.state.collapsedFraction) {
        val fraction = scrollBehavior.state.collapsedFraction * 100
        dynamicImageSize = if (fraction < 80f) dynamicImageSize - fraction else 80f
    }

    PlaylistLayout(
        modifier = modifier,
        isLoading = state.isLoading,
        playlist = state.playlist,
        scrollBehavior = scrollBehavior,
        imageSize = dynamicImageSize.toInt(),
        onBackClick = onBackClick
    ) { uri, track ->
        if (playbackState.device == null) {
            openDevicesSheet(uri, track)
        } else {
            viewModel.saveActivePlaylist(state.playlist ?: Playlist())
            viewModel.playOrPauseMusic(
                context = context,
                progress = 0f,
                contextUri = uri,
                track = track,
                uri = track.uri ?: "",
                deviceId = playbackState.device.id
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistLayout(
    modifier: Modifier = Modifier,
    isLoading: Boolean,
    playlist: Playlist?,
    scrollBehavior: TopAppBarScrollBehavior,
    imageSize: Int,
    onBackClick: () -> Unit,
    onClickPlaylist: (String, Track) -> Unit
) {
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            playlist?.name.toString(),
                            style = MaterialTheme.typography.titleMedium
                        )

                    },
                    windowInsets = WindowInsets(0),
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        scrolledContainerColor = MaterialTheme.colorScheme.surface
                    )
                )
                CollapsingHeaderPlaylist(
                    modifier = modifier,
                    scrollBehavior = scrollBehavior,
                    imgUrl = playlist?.images?.getOrNull(0)?.url ?: DEFAULT_STRING,
                    imageSize = imageSize
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = modifier.padding(innerPadding)) {
            if (isLoading) {
                PlaylistSkeleton()
            } else {
                LazyColumn(
                    modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {
                    item {
                        playlist?.let {
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(
                                it.description.toString(),
                                style = MaterialTheme.typography.labelMedium,
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                it.owner?.displayName.toString(),
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.W500)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    showTracks(playlist?.tracks?.items ?: listOf()) { track ->
                        onClickPlaylist(playlist?.uri ?: DEFAULT_STRING, track)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollapsingHeaderPlaylist(
    modifier: Modifier = Modifier,
    imgUrl: String,
    imageSize: Int,
    scrollBehavior: TopAppBarScrollBehavior
) {
    val expandedAppBarHeight = 400.dp
    TopAppBar(
        modifier = modifier,
        title = {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                AsyncImage(
                    imgUrl,
                    modifier = Modifier
                        .animateContentSize()
                        .size(350.dp),
                    contentScale = ContentScale.Fit,
                    contentDescription = ""
                )
            }
        },
        scrollBehavior = scrollBehavior,
        expandedHeight = expandedAppBarHeight,
        windowInsets = WindowInsets(0, 0, 0, 0),
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = MaterialTheme.colorScheme.surface
        )
    )

}

fun LazyListScope.showTracks(items: List<Tracks.Item>, onClick: (Track) -> Unit) {
    items(items.size) { index ->
        items[index].track?.let {
            ItemPlaylist(
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable { onClick(it) },
                imageUrl = it.album?.images?.getOrNull(0)?.url ?: DEFAULT_STRING,
                titleTracks = it.name.toString(),
                artist = it.artists?.joinToString(separator = ", ") { artist -> artist.name.toString() }
                    ?: DEFAULT_STRING
            )
        }

    }
}
