package com.example.playgroundmusicplayer.domain.entity

import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING

data class SearchPlaylistEntity(
    var playlists: Playlists = Playlists()
) {
    data class Playlists(
        var href: String? = DEFAULT_STRING,
        var items: List<Playlist?>? = listOf(),
        var limit: Int? = DEFAULT_INT,
        var next: String? = DEFAULT_STRING,
        var offset: Int? = DEFAULT_INT,
        var previous: Int? = DEFAULT_INT,
        var total: Int? = DEFAULT_INT
    )
}
