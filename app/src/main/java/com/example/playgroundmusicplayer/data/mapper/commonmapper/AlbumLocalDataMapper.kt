package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.source.local.entity.AlbumEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.Album
import com.example.playgroundmusicplayer.domain.entity.commonentity.Image
import io.realm.kotlin.ext.realmListOf
import javax.inject.Inject

class AlbumLocalDataMapper @Inject constructor() {
    fun mapToEntity(domain: Album?): AlbumEntity {
        return AlbumEntity().apply {
            id = domain?.id
            name = domain?.name
            uri = domain?.uri
            images = realmListOf<String>().apply {
                domain?.images?.forEach { image ->
                    image.url?.let { add(it) }
                }
            }
        }
    }

    fun mapToDomain(entity: AlbumEntity?): Album {
        return Album(
            id = entity?.id,
            name = entity?.name,
            uri = entity?.uri,
            images = entity?.images?.map { Image(url = it, height = null, width = null) } ?: emptyList()
        )
    }
}
