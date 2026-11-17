package com.example.playgroundmusicplayer.ui.pages.trackqueue.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.playgroundmusicplayer.R
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track

@Composable
fun CurrentlyPlayingSection(
    modifier: Modifier,
    isPlay: Boolean,
    currentlyPlay: Track,
    onPlayTrack: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            AsyncImage(
                currentlyPlay.album?.images?.first()?.url,
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(4.dp)),
                contentDescription = null
            )
            Spacer(modifier = Modifier.padding(horizontal = 6.dp))
            Column {
                Text(
                    currentlyPlay.name.toString(),
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
                currentlyPlay.artists?.let {
                    Text(
                        it.joinToString(separator = ", ") { artist -> artist.name.toString() },
                        color = Color.Gray,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        Button(
            modifier = Modifier.size(42.dp),
            shape = CircleShape,
            contentPadding = PaddingValues(0.dp),
            colors = ButtonColors(
                containerColor = Color.White,
                contentColor = Color.White,
                disabledContainerColor = Color.Gray,
                disabledContentColor = Color.Gray
            ),
            onClick = onPlayTrack,
        ) {
            Image(
                modifier = Modifier.size(24.dp),
                painter = if (isPlay)
                    painterResource(R.drawable.ic_pause)
                else
                    painterResource(R.drawable.ic_play),
                contentDescription = ""
            )
        }
    }
}