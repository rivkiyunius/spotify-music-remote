package com.example.playgroundmusicplayer.ui.pages.home.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.playgroundmusicplayer.domain.entity.UserTopArtist

@Composable
fun LastListenMusic(modifier: Modifier = Modifier, topArtist: List<UserTopArtist>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .padding(horizontal = 16.dp)
    ) {
        items(topArtist.size) { index ->
            ItemLastListen(
                title = topArtist[index].name ?: "",
                imageUrl = topArtist[index].images?.getOrNull(0)?.url ?: ""
            )
        }
    }
}