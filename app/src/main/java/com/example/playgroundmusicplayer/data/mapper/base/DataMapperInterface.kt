package com.example.playgroundmusicplayer.data.mapper.base

interface DataMapperInterface<Entities, Data> {
    fun mapToEntity(model: Data?): Entities
}