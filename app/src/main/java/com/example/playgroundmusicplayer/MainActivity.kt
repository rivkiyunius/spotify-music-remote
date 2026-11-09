package com.example.playgroundmusicplayer

import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.playgroundmusicplayer.ui.navigation.BaseNavigation
import com.example.playgroundmusicplayer.ui.navigation.viewmodel.navigation.NavigationViewModel
import com.example.playgroundmusicplayer.ui.theme.PlaygroundMusicPlayerTheme
import com.example.playgroundmusicplayer.utils.SpotifyAuth
import com.spotify.sdk.android.auth.AuthorizationClient
import com.spotify.sdk.android.auth.AuthorizationResponse
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val navViewModel: NavigationViewModel by viewModels()

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            navigationBarStyle = SystemBarStyle.auto(lightScrim = Color.TRANSPARENT, darkScrim = Color.TRANSPARENT)
        )
        setContent {
            PlaygroundMusicPlayerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0f)
                ) {
                    BaseNavigation(modifier = Modifier)
                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        val response: AuthorizationResponse = AuthorizationClient.getResponse(resultCode, data)
        if (SpotifyAuth.AUTH_TOKEN_REQUEST_CODE == requestCode) {
            when (response.type) {
                AuthorizationResponse.Type.TOKEN -> {
                    navViewModel.saveToken(response.accessToken ?: "")
                }

                AuthorizationResponse.Type.ERROR -> {
                    navViewModel.handleErrorLogin(response.error ?: "")
                }

                else -> {}
            }
        }
    }
}