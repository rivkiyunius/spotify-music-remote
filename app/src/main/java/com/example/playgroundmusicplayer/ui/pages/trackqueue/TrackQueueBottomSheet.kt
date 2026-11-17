package com.example.playgroundmusicplayer.ui.pages.trackqueue

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.playgroundmusicplayer.domain.entity.PlayerQueueDTO
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.ui.pages.trackqueue.components.CurrentlyPlayingSection
import com.example.playgroundmusicplayer.ui.pages.trackqueue.components.HeaderSection
import com.example.playgroundmusicplayer.ui.pages.trackqueue.components.TracksListSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackQueueBottomSheet(
    modifier: Modifier = Modifier,
    sheetState: SheetState,
    playerQueue: PlayerQueueDTO?,
    playbackName: String?,
    currentDevice: String,
    isPlay: Boolean,
    onPlayMusic: () -> Unit,
    onTrackTap: (Track) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        properties = ModalBottomSheetProperties(),
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Column {
            HeaderSection(modifier, playbackName, currentDevice)
            CurrentlyPlayingSection(
                modifier,
                isPlay,
                playerQueue?.currentlyPlaying ?: Track(),
                onPlayTrack = onPlayMusic
            )
            TracksListSection(
                modifier.padding(horizontal = 16.dp),
                playerQueue?.queue ?: listOf(),
                onTrackTap
            )
        }
    }
}