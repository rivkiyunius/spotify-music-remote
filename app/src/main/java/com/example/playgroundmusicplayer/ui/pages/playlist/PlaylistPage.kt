package com.example.playgroundmusicplayer.ui.pages.playlist

import android.os.Build
import android.util.Log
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.example.playgroundmusicplayer.domain.entity.commonentity.Owner
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.domain.entity.commonentity.Tracks
import com.example.playgroundmusicplayer.ui.pages.player.PlayerBottomSheet
import com.example.playgroundmusicplayer.ui.pages.playlist.components.ItemPlaylist
import com.example.playgroundmusicplayer.ui.pages.playlist.viewmodel.PlaylistViewModel
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistPage(
    modifier: Modifier = Modifier,
    viewModel: PlaylistViewModel = hiltViewModel(),
    playlistId: String,
    navigateTo: (route: String) -> Unit
) {
    val state = viewModel.uiState.collectAsState().value
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var isShowBottomSheet by remember { mutableStateOf(false) }
    var selectedTrack by remember { mutableStateOf(Track()) }

    LaunchedEffect(Unit) {
        viewModel.getPlaylist(playlistId)
    }

    PlaylistLayout(
        modifier = modifier,
        isLoading = state.isLoading,
        playlist = state.playlist,
        sheetState = sheetState,
        isShowBottomSheet = isShowBottomSheet,
        selectedTrack = selectedTrack,
        statusShowBottomSheet = { status ->
            isShowBottomSheet = status
        },
        onSelectedTrack = { track ->
            selectedTrack = track
        }
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistLayout(
    modifier: Modifier = Modifier,
    isLoading: Boolean,
    playlist: Playlist?,
    sheetState: SheetState,
    isShowBottomSheet: Boolean,
    selectedTrack: Track? = Track(),
    statusShowBottomSheet: (Boolean) -> Unit,
    onSelectedTrack: (Track) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = {}, navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = ""
                    )
                }
            })
        }
    ) { innerPadding ->
        Box(modifier = modifier.padding(innerPadding)) {
            if (isLoading) {
                CircularProgressIndicator()
            } else {
                LazyColumn(
                    modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {
                    item {
                        playlist?.let {
                            HeaderPlaylist(
                                imgUrl = it.images?.get(0)?.url.toString(),
                                description = it.description.toString(),
                                owner = it.owner ?: Owner()
                            )
                        }
                    }
                    showTracks(playlist?.tracks?.items ?: listOf()) {
                        onSelectedTrack(it)
                        statusShowBottomSheet(true)
                    }
                }
            }
            if (isShowBottomSheet) {
                PlayerBottomSheet(
                    sheetState = sheetState,
                    track = selectedTrack ?: Track()
                ) {
                    statusShowBottomSheet(false)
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
                .size(150.dp)
                .align(Alignment.CenterHorizontally),
            contentScale = ContentScale.Fit,
            contentDescription = ""
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(description, style = MaterialTheme.typography.labelMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            owner.displayName.toString(),
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.W500)
        )
    }
}

fun LazyListScope.showTracks(items: List<Tracks.Item>, onClick: (Track) -> Unit) {
    items(items.size) { index ->
        items[index].track?.let {
            ItemPlaylist(
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable { onClick(it) },
                imageUrl = it.album?.images?.get(0)?.url.toString(),
                titleTracks = it.name.toString(),
                artist = it.artists?.joinToString(separator = ", ") { artist -> artist.name.toString() }
                    ?: DEFAULT_STRING
            )
        }

    }
}

