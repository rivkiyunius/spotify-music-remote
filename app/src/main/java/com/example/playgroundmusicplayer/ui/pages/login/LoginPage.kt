package com.example.playgroundmusicplayer.ui.pages.login

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.example.playgroundmusicplayer.R
import com.example.playgroundmusicplayer.utils.SpotifyAuth
import com.spotify.sdk.android.auth.AuthorizationClient
import com.spotify.sdk.android.auth.AuthorizationRequest

@Composable
fun LoginPage(modifier: Modifier = Modifier) {
    val activityContext = LocalActivity.current
    Scaffold(containerColor = MaterialTheme.colorScheme.onSecondary) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    imageVector = ImageVector.vectorResource(R.drawable.playground_logo),
                    modifier = Modifier,
                    contentDescription = ""
                )
                Button(
                    onClick = {
                        activityContext?.let { activity ->
                            val request: AuthorizationRequest = SpotifyAuth.getAuthRequest()
                            AuthorizationClient.openLoginActivity(
                                activity,
                                SpotifyAuth.AUTH_TOKEN_REQUEST_CODE,
                                request
                            )
                        }
                    }, modifier = Modifier
                ) {
                    Text(text = "Login")
                }
            }
        }
    }
}