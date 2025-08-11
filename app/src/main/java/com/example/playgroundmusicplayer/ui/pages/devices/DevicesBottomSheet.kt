package com.example.playgroundmusicplayer.ui.pages.devices

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetState
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.playgroundmusicplayer.R
import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.ui.pages.devices.viewmodel.DeviceUiState
import com.example.playgroundmusicplayer.ui.pages.devices.viewmodel.DevicesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DevicesBottomSheet(
    modifier: Modifier = Modifier,
    sheetState: SheetState,
    viewModel: DevicesViewModel,
    onClickDevice: (Devices.Device) -> Unit,
    onDismiss: () -> Unit
) {
    val state = viewModel.uiState.collectAsState().value

    LaunchedEffect(Unit) {
        viewModel.getDevices()
    }

    DevicesLayout(
        sheetState = sheetState,
        uiState = state,
        onDismiss = onDismiss,
        onClickDevice = onClickDevice
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DevicesLayout(
    modifier: Modifier = Modifier,
    sheetState: SheetState,
    uiState: DeviceUiState,
    onClickDevice: (Devices.Device) -> Unit,
    onDismiss: () -> Unit,
) {
    ModalBottomSheet(
        sheetState = sheetState,
        properties = ModalBottomSheetProperties(),
        onDismissRequest = { onDismiss() }) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Connect",
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        "Start a Jam",
                        style = MaterialTheme.typography.titleSmall.copy(color = Color.White)
                    )
                }
            }
            item {
                Surface(
                    color = Color.DarkGray,
                    modifier = modifier
                        .padding(vertical = 16.dp, horizontal = 8.dp)
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    Column {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = if (uiState.activeDevice?.type.equals("smartphone", ignoreCase = false))
                                    painterResource(R.drawable.ic_device_mobile)
                                else
                                    painterResource(R.drawable.ic_device_laptop),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(
                                uiState.activeDevice?.name.toString(),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                        HorizontalDivider(modifier = Modifier.fillMaxWidth(), color = Color.Gray)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_volume),
                                tint = Color.White,
                                contentDescription = "device volume",
                                modifier = Modifier.size(24.dp)
                            )
                            CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
                                Slider(
                                    value = 50f,
                                    onValueChange = {},
                                    valueRange = 0f..100f,
                                    thumb = {
                                        Box(
                                            Modifier
                                                .size(14.dp)
                                                .background(Color.White, CircleShape)
                                        )
                                    },
                                    track = { sliderState ->
                                        SliderDefaults.Track(
                                            modifier = Modifier.height(6.dp),
                                            sliderState = sliderState,
                                            colors = SliderDefaults.colors(
                                                activeTrackColor = MaterialTheme.colorScheme.primary,
                                                inactiveTrackColor = Color.DarkGray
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
            }
            item {
                Text(
                    "Speakers and Jams",
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp),
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = Color.LightGray,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
            devicesItem(uiState.devices ?: listOf()) { onClickDevice(it) }
        }
    }
}

fun LazyListScope.devicesItem(
    devices: List<Devices.Device>,
    onClickDevice: (Devices.Device) -> Unit
) {
    items(devices.size) { index ->
        Row(
            modifier = Modifier
                .padding(vertical = 8.dp, horizontal = 16.dp)
                .clickable {
                    onClickDevice(devices[index])
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_device_mobile),
                modifier = Modifier.size(24.dp),
                contentDescription = null,
                tint = Color.LightGray
            )
            Spacer(modifier = Modifier.size(12.dp))
            Text(
                devices[index].name.toString(),
                style = MaterialTheme.typography.titleMedium.copy(Color.White)
            )
        }
    }
}