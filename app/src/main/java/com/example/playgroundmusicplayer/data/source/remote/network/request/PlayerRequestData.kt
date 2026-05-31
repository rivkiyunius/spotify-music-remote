package com.example.playgroundmusicplayer.data.source.remote.network.request


import com.google.gson.Gson
import com.google.gson.annotations.SerializedName

data class PlayerRequestData(
    @SerializedName("context_uri")
    var contextUri: String?,
    @SerializedName("uris")
    var uris: List<String>?,
    @SerializedName("offset")
    var offset: OffsetData?,
    @SerializedName("position_ms")
    var positionMs: Int?
) {
    companion object {
        fun PlayerRequestData.removeUnusedRequest(): PlayerRequestData {
            val gson = Gson()
            val json = gson.toJsonTree(this).asJsonObject
            if (this.uris?.isEmpty() == true) {
                json.remove("uris")
            } else {
                json.remove("context_uri")
                json.remove("offset")
            }
            return gson.fromJson(json, PlayerRequestData::class.java)
        }
    }

    data class OffsetData(
        @SerializedName("position")
        var position: Int?
    )
}