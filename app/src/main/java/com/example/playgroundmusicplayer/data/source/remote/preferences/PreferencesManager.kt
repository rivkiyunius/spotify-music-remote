package com.example.playgroundmusicplayer.data.source.remote.preferences

import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.playgroundmusicplayer.utils.CURRENT_QUEUE_URI
import com.example.playgroundmusicplayer.utils.DEVICE_ID
import com.example.playgroundmusicplayer.utils.PLAYLIST_POSITION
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

    fun setPositionItemPlaylist(position: Int) {
        preference.edit { putInt(PLAYLIST_POSITION, position) }
    }

    fun getPositionItemPlaylist(): Int = preference.getInt(PLAYLIST_POSITION, -1)

    fun setCurrentQueueUri(uri: String) {
        preference.edit { putString(CURRENT_QUEUE_URI, uri) }
    }

    fun getCurrentQueueUri(): String? = preference.getString(CURRENT_QUEUE_URI, "")

    fun clearToken() {
        preference.edit {
            remove(TOKEN)
            remove(DEVICE_ID)
        }
    }
}