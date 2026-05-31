package com.example.playgroundmusicplayer.ui.pages.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist

@Composable
fun SectionHorizontalPlaylist(
    modifier: Modifier = Modifier,
    titleSection: String,
    playlist: List<Playlist?>,
    onClick: (String) -> Unit
) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text(
            titleSection,
            modifier = Modifier.padding(bottom = 16.dp),
            style = MaterialTheme.typography.headlineMedium.copy(color = Color.White)
        )
        LazyRow {
            items(playlist.size) { index ->
                ItemMusic(
                    modifier = Modifier
                        .width(150.dp)
                        .clickable {
                            onClick(playlist[index]?.id.toString())
                        },
                    title = playlist[index]?.name.toString(),
                    imageUrl = playlist[index]?.images?.getOrNull(0)?.url ?: ""
                )
            }
        }
    }
}