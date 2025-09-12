package com.example.playgroundmusicplayer.ui.pages.devices.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playgroundmusicplayer.domain.usecase.GetDevicesUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DevicesViewModel @Inject constructor(private val getDevicesUseCase: GetDevicesUseCase) :
    ViewModel() {

    private val _uiState = MutableStateFlow(DeviceUiState())
    val uiState: StateFlow<DeviceUiState> = _uiState

    init {
        getDevices()
    }

    fun getDevices() {
        viewModelScope.launch {
            getDevicesUseCase().collect {
                when (it) {
                    is Resource.Success -> {
                        val activeDevice =
                            it.data?.devices?.find { device -> device.isActive == true }
                        val devices = it.data?.devices?.filter { device -> device.isActive != true }
                        _uiState.update { state ->
                            state.copy(
                                activeDevice = activeDevice,
                                devices = devices
                            )
                        }
                    }

                    is Resource.Error -> {
                        Log.e("Error load devices", it.message.toString())
                    }

                    is Resource.Empty -> {
                        Log.d("TAG_EMPTY", "empty")
                    }
                }
            }
        }
    }
}