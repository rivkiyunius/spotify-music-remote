package com.example.playgroundmusicplayer.service

import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import com.example.playgroundmusicplayer.domain.entity.commonentity.Track
import com.example.playgroundmusicplayer.utils.FINISH_TRACK
import com.example.playgroundmusicplayer.utils.NEXT
import com.example.playgroundmusicplayer.utils.PAUSE
import com.example.playgroundmusicplayer.utils.PLAY
import com.example.playgroundmusicplayer.utils.PLAYBACK_ACTION
import com.example.playgroundmusicplayer.utils.PLAYER_TICK
import com.example.playgroundmusicplayer.utils.PREVIOUS
import com.example.playgroundmusicplayer.utils.PROGRESS_ELAPSED
import com.example.playgroundmusicplayer.utils.SYNC_PROGRESS_TRACK
import com.example.playgroundmusicplayer.utils.TRACK_INFO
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
            NEXT, PREVIOUS -> nextAndPreviousTrack(intent, action)
            PAUSE -> pausePlayback(intent, action)
        }

        return START_STICKY
    }

    override fun onDestroy() {
        job?.cancel()
        super.onDestroy()
    }

    private fun playTrack(intent: Intent?, playbackAction: String) {
        progressPlayback = intent?.getLongExtra(PROGRESS_ELAPSED, 0L) ?: 0L
        val data =
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.TIRAMISU) intent?.getParcelableExtra(
                TRACK_INFO,
                Track::class.java
            ) else intent?.getParcelableExtra(TRACK_INFO)
        val isFromCurrentlyPlay = data?.isCurrentlyPlaying ?: false
        val durationMs = data?.durationMs?.millisecondsToSecond()?.toLong() ?: 0L
        val progressIntent = Intent().apply {
            setPackage(packageName)
            putExtra(TRACK_INFO, data)
            putExtra(PLAYBACK_ACTION, playbackAction)
        }
        val sequenceListProgress = syncSequence(durationMs)

        job = serviceScope.launch {
            tickerFlow(durationMs, progressPlayback)
                .onEach { currentCoroutineContext().ensureActive() }
                .collect {
                    if (it == durationMs) {
                        progressIntent.putExtra(FINISH_TRACK, true)
                        progressIntent.putExtra(SYNC_PROGRESS_TRACK, false)
                        if (!isFromCurrentlyPlay) job?.cancel()
                    } else {
                        val isShouldSyncProgress = sequenceListProgress.contains(it)
                        progressIntent.putExtra(SYNC_PROGRESS_TRACK, isShouldSyncProgress)
                        progressIntent.action = PLAYER_TICK
                        progressIntent.putExtra(PROGRESS_ELAPSED, it)
                        progressPlayback = it
                    }
                    sendBroadcast(progressIntent)
                }
        }
    }

    private fun nextAndPreviousTrack(intent: Intent?, playbackAction: String) {
        progressPlayback = 0L
        val data =
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.TIRAMISU) intent?.getParcelableExtra(
                TRACK_INFO,
                Track::class.java
            ) else intent?.getParcelableExtra(TRACK_INFO)
        val durationMs = data?.durationMs?.millisecondsToSecond()?.toLong() ?: 0L
        val progressIntent = Intent().apply {
            setPackage(packageName)
            putExtra(TRACK_INFO, data)
            putExtra(PLAYBACK_ACTION, playbackAction)
        }
        val sequenceListProgress = syncSequence(durationMs)

        job = serviceScope.launch {
            tickerFlow(durationMs, progressPlayback)
                .onEach { currentCoroutineContext().ensureActive() }
                .collect {
                    if (it == durationMs) {
                        progressIntent.putExtra(FINISH_TRACK, true)
                        progressIntent.putExtra(SYNC_PROGRESS_TRACK, false)
                        job?.cancel()
                    } else {
                        val isShouldSyncProgress = sequenceListProgress.contains(it)
                        progressIntent.putExtra(SYNC_PROGRESS_TRACK, isShouldSyncProgress)
                        progressIntent.action = PLAYER_TICK
                        progressIntent.putExtra(PROGRESS_ELAPSED, it)
                        progressPlayback = it
                        sendBroadcast(progressIntent)
                    }
                }
        }
    }

    private fun pausePlayback(intent: Intent?, playbackAction: String) {
        progressPlayback = intent?.getLongExtra(PROGRESS_ELAPSED, 0L) ?: 0L
        val data =
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.TIRAMISU) intent?.getParcelableExtra(
                TRACK_INFO,
                Track::class.java
            ) else intent?.getParcelableExtra(TRACK_INFO)
        val progressIntent = Intent().apply {
            setPackage(packageName)
            putExtra(TRACK_INFO, data)
            putExtra(PLAYBACK_ACTION, playbackAction)
        }
        Log.d("TAG_PROGRESS_PLAYBACK", progressPlayback.toString())
        progressIntent.action = PLAYER_TICK
        progressIntent.putExtra(PROGRESS_ELAPSED, progressPlayback)

        job?.cancel()
        sendBroadcast(progressIntent)
    }

    private fun syncSequence(progressMs: Long): List<Long> {
        val progressSequence = mutableListOf<Long>()
        val initialSequence = progressMs / 10
        var sequenceValue = 0L
        for (i in 0..10) {
            sequenceValue += initialSequence
            progressSequence.add(i, sequenceValue)
        }
        return progressSequence
    }
}