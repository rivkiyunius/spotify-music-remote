package com.example.playgroundmusicplayer.ui.pages.player

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetState
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
import coil3.compose.AsyncImage
import com.example.playgroundmusicplayer.R
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.ui.base.customviewmodel.WithViewModelStoreOwner
import com.example.playgroundmusicplayer.ui.pages.player.viewmodel.PlayerViewModel
import com.example.playgroundmusicplayer.ui.pages.trackqueue.TrackQueueBottomSheet
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import com.example.playgroundmusicplayer.utils.PLAYER_TICK
import com.example.playgroundmusicplayer.utils.PROGRESS_ELAPSED
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import com.example.playgroundmusicplayer.utils.minuteFormat

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerBottomSheet(
    modifier: Modifier = Modifier,
    sheetState: SheetState,
    contextUri: String?,
    track: Track,
    playlistName: String,
    activeDevice: String,
    vm: PlayerViewModel,
    isPlay: Boolean = false,
    onDismiss: (Boolean) -> Unit
) {
    val state = vm.uiState.collectAsState().value
    val context = LocalContext.current
    var progressMusic by remember { mutableFloatStateOf(0f) }
    val shQueueList = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    var isBottomSheetQueue by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        vm.initPlayer(track, isPlay)
        vm.getTracksQueue()
    }

    DisposableEffect(context) {
        val intentFilter = IntentFilter()
        intentFilter.addAction(PLAYER_TICK)
        val broadcast = object : BroadcastReceiver() {
            @RequiresApi(Build.VERSION_CODES.TIRAMISU)
            override fun onReceive(p0: Context?, p1: Intent?) {
                val progressElapsed = p1?.getLongExtra(PROGRESS_ELAPSED, 0L)
                val trackInfo = p1?.getParcelableExtra(TRACK_INFO, Track::class.java)
                progressMusic = progressElapsed?.toFloat() ?: 0f
                vm.updateTrackInfo(trackInfo ?: Track())
            }
        }

        ContextCompat.registerReceiver(
            context,
            broadcast,
            intentFilter,
            RECEIVER_NOT_EXPORTED
        )

        onDispose {
            context.unregisterReceiver(broadcast)
        }
    }

    ModalBottomSheet(
        modifier = modifier.fillMaxHeight(),
        onDismissRequest = { onDismiss(state.isPlay == true) },
        sheetState = sheetState,
        properties = ModalBottomSheetProperties(),
        dragHandle = {
            Box(
                modifier = modifier
            )
        },
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Column {
            Spacer(modifier.padding(vertical = 24.dp))
            Row(
                modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Rounded.KeyboardArrowDown,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable { onDismiss(state.isPlay == true) },
                    contentDescription = "",
                    tint = Color.White
                )
                if (playlistName != "") {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Playing from Playlist", style = MaterialTheme.typography.bodySmall)
                        Text(
                            playlistName,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.W700)
                        )
                    }
                }
                Icon(
                    Icons.Rounded.MoreVert,
                    modifier = Modifier.size(24.dp),
                    contentDescription = "",
                    tint = Color.White
                )
            }
            Spacer(modifier.padding(vertical = 64.dp))
            AsyncImage(
                state.track?.album?.images?.getOrNull(0)?.url,
                modifier = modifier
                    .fillMaxWidth()
                    .height(380.dp)
                    .padding(horizontal = 24.dp),
                contentScale = ContentScale.Fit,
                contentDescription = ""
            )
            Spacer(modifier.padding(vertical = 32.dp))
            Text(
                state.track?.name.toString(),
                modifier = Modifier.padding(horizontal = 24.dp),
                style = MaterialTheme.typography.titleLarge.copy(color = Color.White)
            )
            state.track?.artists?.let {
                Text(
                    it.joinToString(separator = ", ") { artist -> artist.name.toString() },
                    modifier = Modifier.padding(horizontal = 24.dp),
                    style = MaterialTheme.typography.titleMedium.copy(color = Color.White)
                )
            }
            Spacer(modifier.padding(vertical = 4.dp))
            CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
                Slider(
                    modifier = Modifier.padding(horizontal = 18.dp),
                    value = progressMusic,
                    onValueChange = { progressMusic = it },
                    valueRange = 0f..state.durationTrack,
                    thumb = {
                        Box(
                            Modifier
                                .size(13.dp)
                                .background(Color.White, CircleShape)
                        )
                    },
                    track = { sliderState ->
                        SliderDefaults.Track(
                            modifier = Modifier.height(4.dp),
                            sliderState = sliderState, colors = SliderDefaults.colors(
                                activeTrackColor = Color.White,
                                inactiveTrackColor = Color.Gray
                            ),
                            thumbTrackGapSize = 0.dp,
                            drawStopIndicator = null
                        )
                    },
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(progressMusic.minuteFormat(), style = MaterialTheme.typography.labelSmall)
                Text(
                    state.durationTrack.minuteFormat(),
                    style = MaterialTheme.typography.labelSmall
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_previous),
                    modifier = Modifier
                        .size(32.dp)
                        .clickable {
                            vm.previousTrack(context)
                        },
                    colorFilter = ColorFilter.tint(
                        color = Color.White,
                        blendMode = BlendMode.SrcIn
                    ),
                    contentDescription = ""
                )
                Spacer(modifier.padding(16.dp))
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .padding(8.dp)
                        .background(color = Color.White, shape = CircleShape)
                        .clickable {
                            if (state.isPlay!!) {
                                vm.pauseMusic(context, progressMusic)
                            } else {
                                vm.playOrPauseMusic(
                                    context = context,
                                    contextUri = contextUri,
                                    uri = track.uri ?: "",
                                    progress = progressMusic,
                                    isPlayed = true
                                )
                            }

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        modifier = Modifier.size(24.dp),
                        painter = if (state.isPlay == true)
                            painterResource(R.drawable.ic_pause)
                        else
                            painterResource(R.drawable.ic_play),
                        contentDescription = ""
                    )
                }
                Spacer(modifier.padding(16.dp))
                Image(
                    painter = painterResource(R.drawable.ic_previous),
                    modifier = Modifier
                        .size(32.dp)
                        .scale(scaleX = -1f, scaleY = 1f)
                        .clickable {
                            vm.nextTrack(context)
                        },
                    colorFilter = ColorFilter.tint(
                        color = Color.White,
                        blendMode = BlendMode.SrcIn
                    ),
                    contentDescription = ""
                )
            }
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        modifier = modifier
                            .padding(end = 2.dp)
                            .size(20.dp),
                        painter = painterResource(R.drawable.ic_device_laptop),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        activeDevice,
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Row {
                    Icon(
                        modifier = modifier
                            .padding(end = 2.dp)
                            .size(20.dp),
                        painter = painterResource(R.drawable.ic_share),
                        contentDescription = null,
                        tint = Color.White
                    )
                    Spacer(modifier.padding(horizontal = 8.dp))
                    Icon(
                        modifier = modifier
                            .padding(end = 2.dp)
                            .scale(scaleX = 1f, scaleY = -1f)
                            .size(20.dp)
                            .clickable {
                                isBottomSheetQueue = true
                            },
                        painter = painterResource(R.drawable.ic_queue),
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }
        }
        if (isBottomSheetQueue) {
            WithViewModelStoreOwner(shQueueList.isVisible) {
                TrackQueueBottomSheet(
                    modifier = modifier,
                    sheetState = shQueueList,
                    playerQueue = state.playerQueue,
                    isPlay = state.isPlay == true,
                    playbackName = if (playlistName != DEFAULT_STRING) playlistName else track.name,
                    currentDevice = activeDevice,
                    onDismiss = { isBottomSheetQueue = false },
                    onTrackTap = { tappedTrack ->
                        vm.playOrPauseMusic(
                            context = context,
                            contextUri = contextUri,
                            uri = tappedTrack.uri ?: "",
                            progress = 0f,
                            isPlayed = true,
                            newTrack = tappedTrack
                        )
                    },
                    onPlayMusic = {
                        if (state.isPlay == true) {
                            vm.pauseMusic(context, progressMusic)
                        } else {
                            vm.playOrPauseMusic(
                                context = context,
                                contextUri = contextUri,
                                uri = track.uri ?: "",
                                progress = progressMusic,
                                isPlayed = true
                            )
                        }
                    }
                )
            }
        }
    }
}