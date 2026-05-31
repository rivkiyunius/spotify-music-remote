package com.example.playgroundmusicplayer.data.source.remote.preferences

import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.playgroundmusicplayer.utils.DEVICE_ID
import com.example.playgroundmusicplayer.utils.TOKEN
import javax.inject.Inject

class PreferencesManager @Inject constructor(private val preference: SharedPreferences) {
    fun setTokenLogin(token: String) {
        preference.edit { putString(TOKEN, token) }
    }

    fun getTokenLogin(): String? = preference.getString(TOKEN, "")

    fun setDeviceID(deviceId: String) {
        preference.edit { putString(DEVICE_ID, deviceId) }
    }

    fun getDeviceID(): String? = preference.getString(DEVICE_ID, "")
}