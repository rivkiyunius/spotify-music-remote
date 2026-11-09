package com.example.playgroundmusicplayer.data.source.local.entity

import com.example.playgroundmusicplayer.utils.DEFAULT_INT
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import io.realm.kotlin.ext.realmListOf
import io.realm.kotlin.types.RealmList
import io.realm.kotlin.types.RealmObject

class TracksEntity : RealmObject {
    var href: String? = DEFAULT_STRING
    var items: RealmList<ItemEntity> = realmListOf()
    var limit: Int? = DEFAULT_INT
    var next: String? = DEFAULT_STRING
    var offset: Int? = DEFAULT_INT
    var previous: Int? = DEFAULT_INT
    var total: Int? = DEFAULT_INT
}

// Matching Tracks.Item
class ItemEntity : RealmObject {
    var addedAt: String? = DEFAULT_STRING
    var addedBy: AddedByEntity? = null
    var isLocal: Boolean? = false
    var primaryColor: String? = DEFAULT_STRING
    var track: TrackEntity? = null
    var videoThumbnail: VideoThumbnailEntity? = null
}

// Matching AddedBy.kt
class AddedByEntity : RealmObject {
    var href: String? = DEFAULT_STRING
    var id: String? = DEFAULT_STRING
    var type: String? = DEFAULT_STRING
    var uri: String? = DEFAULT_STRING
}

// Matching VideoThumbnail.kt
class VideoThumbnailEntity : RealmObject {
    var url: String? = DEFAULT_STRING
}

class TrackEntity : RealmObject {
    var id: String? = DEFAULT_STRING
    var name: String? = DEFAULT_STRING
    var uri: String? = DEFAULT_STRING
    var durationMs: Int = DEFAULT_INT
    var previewUrl: String? = DEFAULT_STRING
    var popularity: Int? = DEFAULT_INT
    var isCurrentlyPlaying: Boolean? = false
    var episode: Boolean? = false
    var explicit: Boolean? = false
    var isLocal: Boolean? = false
    var track: Boolean? = false
    var trackNumber: Int? = DEFAULT_INT
    var type: String? = DEFAULT_STRING
    var album: AlbumEntity? = null
    var artists: RealmList<ArtistEntity> = realmListOf()
}

// Matching Album.kt
class AlbumEntity : RealmObject {
    var id: String? = DEFAULT_STRING
    var name: String? = DEFAULT_STRING
    var uri: String? = DEFAULT_STRING
    var images: RealmList<String> = realmListOf()
}

// Matching Artist.kt
class ArtistEntity : RealmObject {
    var id: String? = DEFAULT_STRING
    var name: String? = DEFAULT_STRING
    var uri: String? = DEFAULT_STRING
}