package com.example.playgroundmusicplayer.data.source.preferences

import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.playgroundmusicplayer.utils.TOKEN
import javax.inject.Inject

class PreferencesManager @Inject constructor(private val preference: SharedPreferences) {
    fun setTokenLogin(token: String) {
        preference.edit { putString(TOKEN, token) }
    }

    fun getTokenLogin(): String? = preference.getString(TOKEN, "")
}