package com.example.playgroundmusicplayer.data.mapper.commonmapper

import com.example.playgroundmusicplayer.data.source.local.entity.AddedByEntity
import com.example.playgroundmusicplayer.domain.entity.commonentity.AddedBy
import javax.inject.Inject

class AddedByLocalDataMapper @Inject constructor() {
    fun mapToEntity(domain: AddedBy?): AddedByEntity {
        return AddedByEntity().apply {
            href = domain?.href
            id = domain?.id
            type = domain?.type
            uri = domain?.uri
        }
    }

    fun mapToDomain(entity: AddedByEntity?): AddedBy {
        return AddedBy(
            href = entity?.href,
            id = entity?.id,
            type = entity?.type,
            uri = entity?.uri
        )
    }
}
