package com.example.playgroundmusicplayer.utils

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

fun tickerFlow(
    duration: Long,
    initialDuration: Long
): Flow<Long> = flow {
    for (i in initialDuration..duration) {
        emit(i)
        delay(1000.milliseconds)
    }
}

fun Int.millisecondsToSecond(): Int = this / 1000

fun Int.secondToMillisecond(): Int = this * 1000