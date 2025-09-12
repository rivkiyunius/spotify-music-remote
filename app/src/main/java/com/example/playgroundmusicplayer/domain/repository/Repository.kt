package com.example.playgroundmusicplayer.domain.repository

import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.EmptyEntity
import com.example.playgroundmusicplayer.domain.entity.PlaybackEntity
import com.example.playgroundmusicplayer.domain.entity.PlayerRequest
import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistEntity
import com.example.playgroundmusicplayer.domain.entity.UserProfile
import com.example.playgroundmusicplayer.domain.entity.UserTopArtist
import com.example.playgroundmusicplayer.domain.entity.UserTopTracks
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface Repository {
    fun saveToken(token: String)
    fun getToken(): String?
    suspend fun getUserProfile(): Flow<Resource<UserProfile>>
    suspend fun getUserTopArtist(): Flow<Resource<List<UserTopArtist>>>
    suspend fun getUserTopTracks(): Flow<Resource<List<UserTopTracks>>>
    suspend fun getDevices(): Flow<Resource<Devices>>
    suspend fun playOrResumeMusic(deviceId: String, request: PlayerRequest): Flow<Resource<EmptyEntity>>
    suspend fun pauseMusic(): Flow<Resource<String>>
    suspend fun getSearchPlaylists(querySearch: String): Flow<Resource<SearchPlaylistEntity>>
    suspend fun getPlaylist(playlistId: String): Flow<Resource<Playlist>>
    suspend fun getCurrentlyPlaying(): Flow<Resource<PlaybackEntity>>
}