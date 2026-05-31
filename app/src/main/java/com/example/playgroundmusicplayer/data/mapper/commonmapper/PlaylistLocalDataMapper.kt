package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.source.local.entity.PlaylistEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.Image
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.entity.commonentity.Tracks
import com.example.playgroundmusicplayer.domain.entity.commonentity.Owner
import com.example.playgroundmusicplayer.utils.DEFAULT_STRING
import io.realm.kotlin.ext.realmListOf
import javax.inject.Inject

class PlaylistLocalDataMapper @Inject constructor() {
    fun mapToEntity(domain: Playlist): PlaylistEntity {
        return PlaylistEntity().apply {
            collaborative = domain.collaborative
            description = domain.description
            href = domain.href
            name = domain.name
            primaryColor = domain.primaryColor
            `public` = domain.`public`
            snapshotId = domain.snapshotId
            type = domain.type
            uri = domain.id // Use domain.id as the URI for lookup
            owner = domain.owner?.displayName
            images = realmListOf<String>().apply {
                domain.images.forEach { image ->
                    image.url?.let { add(it) }
                }
            }
            tracks = domain.tracks?.total?.toString()
        }
    }

    fun mapToDomain(entity: PlaylistEntity): Playlist {
        return Playlist(
            collaborative = entity.collaborative,
            description = entity.description,
            href = entity.href,
            name = entity.name,
            primaryColor = entity.primaryColor,
            public = entity.`public`,
            snapshotId = entity.snapshotId,
            type = entity.type,
            uri = entity.uri,
            owner = Owner(displayName = entity.owner),
            images = entity.images.map { Image(url = it, height = null, width = null) },
            tracks = Tracks(total = entity.tracks?.toIntOrNull())
        )
    }
}
