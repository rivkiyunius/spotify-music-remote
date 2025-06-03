package com.example.playgroundmusicplayer.utils

import java.util.Locale

fun Float.minuteFormat(): String {
    val minute = (this.toInt() % 3600) / 60
    val seconds = this.toInt() % 60
    val timeFormat = String.format(Locale.ENGLISH, "%02d:%02d", minute, seconds)
    return timeFormat
}