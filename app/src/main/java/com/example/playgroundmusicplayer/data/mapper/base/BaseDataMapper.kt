package com.example.playgroundmusicplayer.data.mapper.base

abstract class BaseDataMapper<Entities, Data> : DataMapperInterface<Entities, Data> {
    fun mapListToEntities(data: List<Data?>?): List<Entities> {
        return data?.map { mapToEntity(it) }?.toList() ?: listOf()
    }
}