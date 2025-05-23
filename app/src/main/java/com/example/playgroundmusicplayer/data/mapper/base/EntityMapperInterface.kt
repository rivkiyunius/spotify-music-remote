package com.example.playgroundmusicplayer.data.mapper.base

interface EntityMapperInterface<Entities, Data> {
    fun mapEntityToData(entity: Entities): Data
}