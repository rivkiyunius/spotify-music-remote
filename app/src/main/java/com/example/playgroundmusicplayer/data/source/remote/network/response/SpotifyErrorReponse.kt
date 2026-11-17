package com.example.playgroundmusicplayer.data.source.remote.network.response


import com.google.gson.annotations.SerializedName

data class SpotifyErrorResponse(
    @SerializedName("error")
    val error: ErrorDetails?
) {
    data class ErrorDetails(
        @SerializedName("status")
        val status: Int?,
        @SerializedName("message")
        val message: String?
    )
}