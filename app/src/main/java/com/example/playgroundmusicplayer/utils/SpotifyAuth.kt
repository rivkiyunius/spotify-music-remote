package com.example.playgroundmusicplayer.utils

import com.example.playgroundmusicplayer.BuildConfig
import com.spotify.sdk.android.auth.AuthorizationRequest
import com.spotify.sdk.android.auth.AuthorizationResponse

object SpotifyAuth {
    const val AUTH_TOKEN_REQUEST_CODE: Int = 0x10
    const val AUTH_CODE_REQUEST_CODE: Int = 0x11
    const val REDIRECT_URI = "playgroundmusicplayer://callback"

    fun getAuthRequest(): AuthorizationRequest {
        return AuthorizationRequest.Builder(
            BuildConfig.CLIENT_ID,
            AuthorizationResponse.Type.TOKEN,
            REDIRECT_URI
        )
            .setShowDialog(false)
            .setScopes(
                arrayOf(
                    "user-read-email",
                    "user-read-private",
                    "user-top-read",
                    "user-read-playback-state",
                    "user-read-currently-playing",
                    "user-modify-playback-state"
                )
            )
            .build()
    }
}