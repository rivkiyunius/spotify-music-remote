package com.example.playgroundmusicplayer.service

import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import com.example.playgroundmusicplayer.domain.entity.PlayerEntity
import com.example.playgroundmusicplayer.utils.PAUSE
import com.example.playgroundmusicplayer.utils.PLAY
import com.example.playgroundmusicplayer.utils.PLAYBACK_ACTION
import com.example.playgroundmusicplayer.utils.PLAYER_TICK
import com.example.playgroundmusicplayer.utils.PROGRESS_ELAPSED
import com.example.playgroundmusicplayer.utils.TRACK_INFO
import com.example.playgroundmusicplayer.utils.tickerFlow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.cancellable
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.yield


class PlaybackService : Service() {
    private val serviceScope = CoroutineScope(Dispatchers.IO)
    private var job: Job? = null
    private var progressPlayback = 0L

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val action = intent?.getStringExtra(PLAYBACK_ACTION)
        when (action) {
            PLAY -> playPlayback(intent)
            PAUSE -> pausePlayback()
        }

        return START_STICKY
    }

    private fun playPlayback(intent: Intent?) {
        val data =
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.TIRAMISU) intent?.getParcelableExtra(
                TRACK_INFO,
                PlayerEntity::class.java
            ) else intent?.getParcelableExtra(TRACK_INFO)
        val progressIntent = Intent()
        job = serviceScope.launch {
            tickerFlow(
                data?.durationMs?.toLong() ?: 0L,
                data?.initialProgress?.toLong() ?: 0L
            )
                .onEach { currentCoroutineContext().ensureActive() }
                .collect {
                    progressIntent.action = PLAYER_TICK
                    progressIntent.putExtra(PROGRESS_ELAPSED, it)
                    progressPlayback = it
                    sendBroadcast(progressIntent)
                }
        }
    }

    private fun pausePlayback() {
        job?.cancel()
    }

    override fun onDestroy() {
        job?.cancel()
        super.onDestroy()
    }
}