package com.example.playgroundmusicplayer.ui.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.playgroundmusicplayer.R
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import com.example.playgroundmusicplayer.utils.millisecondsToSecond

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiniPlayer(
    modifier: Modifier = Modifier,
    playerEntity: Track,
    progressMusic: Float,
    isPlay: Boolean,
    currentDevice: String,
    onProgressChange: (Float) -> Unit,
    onClickPlay: () -> Unit,
    onClickDevice: () -> Unit
) {
    Surface(
        color = Color.DarkGray,
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp)
            .clip(RoundedCornerShape(4.dp))
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .padding(start = 6.dp, end = 6.dp, top = 6.dp, bottom = 8.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    playerEntity.album?.images?.getOrNull(0)?.url ?: DEFAULT_STRING,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    contentDescription = null
                )
                Spacer(Modifier.padding(4.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth(0.65f)
                        .weight(1f)
                ) {
                    Row(
                        modifier = Modifier.basicMarquee(repeatDelayMillis = 500),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            playerEntity.name.toString(),
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                        Text(
                            "·",
                            modifier = Modifier.padding(horizontal = 2.dp),
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontSize = 20.sp,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                        Text(
                            playerEntity.artists?.joinToString(separator = ", ") { it.name.toString() }
                                ?: DEFAULT_STRING,
                            style = MaterialTheme.typography.labelMedium.copy(color = Color.White)
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            modifier = Modifier
                                .padding(end = 2.dp)
                                .size(20.dp),
                            painter = painterResource(R.drawable.ic_device_laptop),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            currentDevice,
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                Row {
                    Icon(
                        modifier = Modifier
                            .size(28.dp)
                            .clickable { onClickDevice() },
                        painter = painterResource(R.drawable.ic_device_speaker),
                        tint = Color.White,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Image(
                        painter = if (isPlay)
                            painterResource(R.drawable.ic_pause)
                        else
                            painterResource(R.drawable.ic_play),
                        modifier = Modifier
                            .size(28.dp)
                            .padding(end = 8.dp)
                            .clickable { onClickPlay() },
                        colorFilter = ColorFilter.tint(
                            color = Color.White,
                            blendMode = BlendMode.SrcIn
                        ),
                        contentDescription = ""
                    )
                }
            }

            CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
                Slider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp)
                        .align(Alignment.BottomCenter)
                        .offset(y = 7.dp),
                    value = progressMusic,
                    onValueChange = { onProgressChange(it) },
                    valueRange = 0f..playerEntity.durationMs.millisecondsToSecond().toFloat(),
                    thumb = {
                        Box(Modifier.size(2.dp))
                    },
                    track = { sliderState ->
                        SliderDefaults.Track(
                            modifier = Modifier.height(2.dp),
                            sliderState = sliderState,
                            colors = SliderDefaults.colors(
                                activeTrackColor = Color.White,
                                inactiveTrackColor = Color.Gray
                            ),
                            thumbTrackGapSize = 0.dp,
                            drawStopIndicator = null
                        )
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun MiniPlayerPreview() {
    MiniPlayer(
        playerEntity = Track(name = "Test Track", durationMs = 180000),
        progressMusic = 60f,
        isPlay = true,
        currentDevice = "MacBook Pro",
        onProgressChange = {},
        onClickPlay = {},
        onClickDevice = {}
    )
}