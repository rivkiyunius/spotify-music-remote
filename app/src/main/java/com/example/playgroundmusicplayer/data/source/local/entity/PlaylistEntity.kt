package com.example.playgroundmusicplayer.data.source.local.entity

import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import io.realm.kotlin.ext.realmListOf
import io.realm.kotlin.types.RealmList
import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.Ignore
import io.realm.kotlin.types.annotations.PrimaryKey
import org.mongodb.kbson.ObjectId

class PlaylistEntity() : RealmObject {
    @PrimaryKey
    var _id: ObjectId = ObjectId()
    var collaborative: Boolean? = false
    var description: String? = DEFAULT_STRING

    @Ignore
    var externalUrls: String? = DEFAULT_STRING

    @Ignore
    var followers: String? = DEFAULT_STRING

    var href: String? = DEFAULT_STRING

    var images: RealmList<String> = realmListOf()

    var name: String? = DEFAULT_STRING

    var owner: String? = DEFAULT_STRING

    var primaryColor: String? = DEFAULT_STRING
    var `public`: Boolean? = false
    var snapshotId: String? = DEFAULT_STRING

    var tracks: String? = DEFAULT_STRING

    var type: String? = DEFAULT_STRING
    var uri: String? = DEFAULT_STRING

    constructor(
        _id: ObjectId = ObjectId(),
        collaborative: Boolean? = false,
        description: String? = DEFAULT_STRING,
        href: String? = DEFAULT_STRING,
        name: String? = DEFAULT_STRING,
        images: RealmList<String> = realmListOf(),
        tracks: String? = DEFAULT_STRING,
        primaryColor: String? = DEFAULT_STRING,
        `public`: Boolean? = false,
        snapshotId: String? = DEFAULT_STRING,
        type: String? = DEFAULT_STRING,
        uri: String? = DEFAULT_STRING,
        owner: String? = DEFAULT_STRING
    ) : this() {
        this._id = _id
        this.collaborative = collaborative
        this.description = description
        this.href = href
        this.name = name
        this.primaryColor = primaryColor
        this.`public` = `public`
        this.snapshotId = snapshotId
        this.type = type
        this.uri = uri
        this.images = images
        this.tracks = tracks
        this.owner = owner
    }
}