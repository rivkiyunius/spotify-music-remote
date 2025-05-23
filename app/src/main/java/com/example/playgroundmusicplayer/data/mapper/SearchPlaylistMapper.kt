package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.PlaylistMapper
import com.example.playgroundmusicplayer.data.source.response.SearchPlaylistData
import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistEntity
import javax.inject.Inject

class SearchPlaylistMapper @Inject constructor(private val playlistsMapper: PlaylistsMapper) :
    BaseDataMapper<SearchPlaylistEntity, SearchPlaylistData>() {
    override fun mapToEntity(model: SearchPlaylistData?): SearchPlaylistEntity {
        return SearchPlaylistEntity(playlists = playlistsMapper.mapToEntity(model?.playlists))
    }
}

class PlaylistsMapper @Inject constructor(private var playlistMapper: PlaylistMapper) :
    BaseDataMapper<SearchPlaylistEntity.Playlists, SearchPlaylistData.PlaylistsData>() {
    override fun mapToEntity(model: SearchPlaylistData.PlaylistsData?): SearchPlaylistEntity.Playlists {
        return SearchPlaylistEntity.Playlists(
            href = model?.href,
            items = playlistMapper.mapListToEntities(model?.items),
            limit = model?.limit,
            next = model?.next,
            offset = model?.offset,
            previous = model?.previous,
            total = model?.total
        )
    }
}