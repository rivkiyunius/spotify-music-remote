package com.example.playgroundmusicplayer.data.mapper

import com.example.playgroundmusicplayer.data.mapper.base.BaseDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.PlaylistMapper
import com.example.playgroundmusicplayer.data.source.remote.network.response.SearchPlaylistData
import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistDTO
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import javax.inject.Inject

class SearchPlaylistMapper @Inject constructor(private val playlistsMapper: PlaylistsMapper) :
    BaseDataMapper<SearchPlaylistDTO, SearchPlaylistData>() {
    override fun mapToEntity(model: SearchPlaylistData?): SearchPlaylistDTO {
        return SearchPlaylistDTO(playlists = playlistsMapper.mapToEntity(model?.playlists))
    }
}

class PlaylistsMapper @Inject constructor(private var playlistMapper: PlaylistMapper) :
    BaseDataMapper<SearchPlaylistDTO.Playlists, SearchPlaylistData.PlaylistsData>() {
    override fun mapToEntity(model: SearchPlaylistData.PlaylistsData?): SearchPlaylistDTO.Playlists {
        return SearchPlaylistDTO.Playlists(
            href = model?.href,
            items = filterNullPlaylist(playlistMapper.mapListToEntities(model?.items)),
            limit = model?.limit,
            next = model?.next,
            offset = model?.offset,
            previous = model?.previous,
            total = model?.total
        )
    }

    private fun filterNullPlaylist(playlist: List<Playlist>): List<Playlist> {
        return playlist.filter { data -> data.collaborative != null }
    }
}