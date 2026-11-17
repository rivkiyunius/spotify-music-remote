package com.example.playgroundmusicplayer.ui.pages.trackqueue.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.ui.pages.playlist.components.ItemPlaylist
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING


@Composable
fun TracksListSection(modifier: Modifier, tracks: List<Track>, onItemTap: (Track) -> Unit) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        itemTrack(tracks, onItemTap)
    }
}

fun LazyListScope.itemTrack(tracks: List<Track>, onTap: (Track) -> Unit) {
    items(tracks.size) { index ->
        tracks[index].let {
            ItemPlaylist(
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable {
                        onTap(tracks[index])
                    },
                imageUrl = it.album?.images?.getOrNull(0)?.url ?: DEFAULT_STRING,
                titleTracks = it.name.toString(),
                artist = it.artists?.joinToString(separator = ", ") { artist -> artist.name.toString() }
                    ?: DEFAULT_STRING
            )
        }
    }
}