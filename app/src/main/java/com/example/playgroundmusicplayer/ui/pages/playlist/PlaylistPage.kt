package com.example.playgroundmusicplayer.ui.pages.playlist

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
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
import com.example.playgroundmusicplayer.domain.entity.commonentity.Owner
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.domain.entity.commonentity.Tracks
import com.example.playgroundmusicplayer.ui.navigation.viewmodel.playback.PlaybackViewModel
import com.example.playgroundmusicplayer.ui.pages.playlist.components.ItemPlaylist
import com.example.playgroundmusicplayer.ui.pages.playlist.components.PlaylistSkeleton
import com.example.playgroundmusicplayer.ui.pages.playlist.viewmodel.PlaylistViewModel
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PlaylistPage(
    modifier: Modifier = Modifier,
    viewModel: PlaylistViewModel = hiltViewModel(),
    playbackVm: PlaybackViewModel,
    playlistId: String,
    openDevicesSheet: () -> Unit,
    onBackClick: () -> Unit,
) {
    val context = LocalContext.current
    val state = viewModel.uiState.collectAsState().value
    val playbackState = playbackVm.uiState.collectAsState().value

    LaunchedEffect(playlistId) {
        viewModel.getPlaylist(playlistId)
    }

    PlaylistLayout(
        modifier = modifier,
        isLoading = state.isLoading,
        playlist = state.playlist,
        onBackClick = onBackClick
    ) { uri, offset, track ->
        if (playbackState.device == null) {
            openDevicesSheet()
        } else {
            viewModel.saveActivePlaylist(state.playlist ?: Playlist())
            viewModel.playOrPauseMusic(
                context = context,
                progress = 0f,
                offset = offset,
                track = track,
                uri = uri,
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
    onBackClick: () -> Unit,
    onClickPlaylist: (String, Int, Track) -> Unit
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        playlist?.name.toString(),
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    scrolledContainerColor = MaterialTheme.colorScheme.surface
                )
            )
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
                            HeaderPlaylist(
                                imgUrl = it.images.getOrNull(0)?.url ?: DEFAULT_STRING,
                                description = it.description.toString(),
                                owner = it.owner ?: Owner()
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    showTracks(playlist?.tracks?.items ?: listOf()) { offset, track ->
                        onClickPlaylist(playlist?.uri ?: DEFAULT_STRING, offset, track)
                    }
                }
            }
        }
    }
}

@Composable
fun HeaderPlaylist(
    modifier: Modifier = Modifier,
    imgUrl: String,
    description: String,
    owner: Owner
) {
    Column(modifier) {
        AsyncImage(
            imgUrl,
            modifier = Modifier
                .size(450.dp)
                .align(Alignment.CenterHorizontally),
            contentScale = ContentScale.Fit,
            contentDescription = ""
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            description,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            owner.displayName.toString(),
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.W500)
        )
    }
}

fun LazyListScope.showTracks(items: List<Tracks.Item>, onClick: (Int, Track) -> Unit) {
    items(items.size) { index ->
        items[index].track?.let {
            ItemPlaylist(
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable { onClick(index, it) },
                imageUrl = it.album?.images?.getOrNull(0)?.url ?: DEFAULT_STRING,
                titleTracks = it.name.toString(),
                artist = it.artists?.joinToString(separator = ", ") { artist -> artist.name.toString() }
                    ?: DEFAULT_STRING
            )
        }

    }
}
