package com.example.playgroundmusicplayer.ui.pages.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.playgroundmusicplayer.utils.AudioTypeEnum

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeadersProfile(
    modifier: Modifier = Modifier,
    audioType: AudioTypeEnum,
    imageUrl: String,
    onChangeType: (AudioTypeEnum) -> Unit,
) {
    TopAppBar(
        modifier = modifier.background(MaterialTheme.colorScheme.background),
        windowInsets = WindowInsets(0.dp),
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = imageUrl,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop,
                    contentDescription = "Profile Photo"
                )
                CustomChip(
                    text = "All",
                    isActive = AudioTypeEnum.All == audioType,
                    type = AudioTypeEnum.All
                ) { type ->
                    onChangeType(type)
                }
                CustomChip(
                    text = "Music",
                    isActive = AudioTypeEnum.Music == audioType,
                    type = AudioTypeEnum.Music
                ) { type ->
                    onChangeType(type)
                }
                CustomChip(
                    text = "Podcast",
                    isActive = AudioTypeEnum.Podcast == audioType,
                    type = AudioTypeEnum.Podcast
                ) { type ->
                    onChangeType(type)
                }
            }
        }
    )
}

@Composable
fun <T> CustomChip(
    modifier: Modifier = Modifier,
    text: String,
    isActive: Boolean,
    type: T,
    onClick: (T) -> Unit
) {
    Surface(
        modifier = modifier
            .padding(start = 8.dp)
            .clickable { onClick(type) },
        shape = RoundedCornerShape(24.dp),
        color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSecondary
    ) {
        Text(
            text,
            modifier = Modifier.padding(vertical = 2.dp, horizontal = 14.dp),
            fontSize = 14.sp
        )
    }
}