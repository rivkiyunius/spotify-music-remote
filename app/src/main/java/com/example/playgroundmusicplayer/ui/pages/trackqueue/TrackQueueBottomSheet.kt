package com.example.playgroundmusicplayer.ui.pages.trackqueue

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.playgroundmusicplayer.R
import com.example.playgroundmusicplayer.ui.theme.PlaygroundMusicPlayerTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackQueueBottomSheet(modifier: Modifier) {
    Surface(modifier = modifier, color = MaterialTheme.colorScheme.surfaceContainer) {
        Column {
//            Spacer(modifier.padding(vertical = 12.dp))
            HeaderSection(modifier)

        }
    }

//    ModalBottomSheet(
//        modifier = modifier,
//        onDismissRequest = {},
//        properties = ModalBottomSheetProperties(),
//        containerColor = MaterialTheme.colorScheme.surfaceContainer
//    ) {
//        Column {
//            Spacer(modifier.padding(vertical = 12.dp))
//            HeaderTrackQueueSection(modifier)
//
//        }
//    }
}

@Composable
fun HeaderSection(modifier: Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column {
            Text(
                "Queue",
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = Color.White,
                    fontWeight = FontWeight.W700
                )
            )
            Text(
                "Playing Song",
                style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray)
            )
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
                    "Test Devices",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
        Button(
            colors = ButtonColors(
                containerColor = Color.Gray.copy(alpha = 0.4f),
                contentColor = Color.Gray,
                disabledContainerColor = Color.Gray,
                disabledContentColor = Color.Gray
            ),
            onClick = {

            }
        ) {
            Text(
                "Edit",
                color = Color.White
            )
        }
    }

}

@Composable
fun CurrentlyPlayingSection(modifier: Modifier) {

}

@Preview
@Composable
fun PreviewTracQueueBottomSheet() {
    PlaygroundMusicPlayerTheme {
        TrackQueueBottomSheet(modifier = Modifier)
    }

}