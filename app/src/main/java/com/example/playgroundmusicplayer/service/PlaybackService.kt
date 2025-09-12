package com.example.playgroundmusicplayer.service

import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.utils.*
import com.example.playgroundmusicplayer.utils.millisecondsToSecond
import com.example.playgroundmusicplayer.utils.tickerFlow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch


class PlaybackService : Service() {
    private val serviceScope = CoroutineScope(Dispatchers.IO)
    private var job: Job? = null
    private var progressPlayback = 0L

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (val action = intent?.getStringExtra(PLAYBACK_ACTION)) {
            PLAY -> playTrack(intent, action)
            NEXT -> nextTrack(intent, action)
            PAUSE -> pausePlayback()
        }

        return START_STICKY
    }

    private fun playTrack(intent: Intent?, playbackAction: String) {
        progressPlayback = intent?.getLongExtra(PROGRESS_ELAPSED, 0L) ?: 0L
        val data =
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.TIRAMISU) intent?.getParcelableExtra(
                TRACK_INFO,
                Track::class.java
            ) else intent?.getParcelableExtra(TRACK_INFO)
        val isFromCurrentlyPlay = intent?.getBooleanExtra(FROM_API_CURRENTLY_PLAY, false) ?: false
        val durationMs = data?.durationMs?.millisecondsToSecond()?.toLong() ?: 0L
        val progressIntent = Intent()
        progressIntent.putExtra(TRACK_INFO, data)
        progressIntent.putExtra(PLAYBACK_ACTION, playbackAction)
        job = serviceScope.launch {
            tickerFlow(durationMs, progressPlayback)
                .onEach { currentCoroutineContext().ensureActive() }
                .collect {
                    if (it == durationMs) {
                        progressIntent.putExtra(FINISH_TRACK, true)
                        if (!isFromCurrentlyPlay) job?.cancel()
                    } else {
                        progressIntent.action = PLAYER_TICK
                        progressIntent.putExtra(PROGRESS_ELAPSED, it)
                        progressPlayback = it
                        sendBroadcast(progressIntent)
                    }
                }
        }
    }

    private fun nextTrack(intent: Intent?, playbackAction: String) {
        progressPlayback = 0L
        val data =
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.TIRAMISU) intent?.getParcelableExtra(
                TRACK_INFO,
                Track::class.java
            ) else intent?.getParcelableExtra(TRACK_INFO)
        val durationMs = data?.durationMs?.millisecondsToSecond()?.toLong() ?: 0L
        val progressIntent = Intent()
        progressIntent.putExtra(TRACK_INFO, data)
        progressIntent.putExtra(PLAYBACK_ACTION, playbackAction)
        job = serviceScope.launch {
            tickerFlow(durationMs, progressPlayback)
                .onEach { currentCoroutineContext().ensureActive() }
                .collect {
                    if (it == durationMs) {
                        job?.cancel()
                    } else {
                        progressIntent.action = PLAYER_TICK
                        progressIntent.putExtra(PROGRESS_ELAPSED, it)
                        progressPlayback = it
                        sendBroadcast(progressIntent)
                    }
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