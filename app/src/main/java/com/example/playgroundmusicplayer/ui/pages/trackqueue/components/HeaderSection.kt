package com.example.playgroundmusicplayer.ui.pages.trackqueue.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.playgroundmusicplayer.R
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

@Composable
fun HeaderSection(modifier: Modifier, playbackName: String?, currentDevice: String) {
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
            Row {
                Text(
                    "Playing ",
                    style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray)
                )
                Text(
                    playbackName ?: DEFAULT_STRING,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White,
                        fontWeight = FontWeight.W600
                    )
                )
            }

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
                    currentDevice,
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