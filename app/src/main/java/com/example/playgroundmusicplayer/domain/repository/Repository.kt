package com.example.playgroundmusicplayer.domain.repository

import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.EmptyDTO
import com.example.playgroundmusicplayer.domain.entity.PlaybackDTO
import com.example.playgroundmusicplayer.domain.entity.PlayerQueueDTO
import com.example.playgroundmusicplayer.domain.entity.PlayerRequest
import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistDTO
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
    suspend fun playOrResumeMusic(deviceId: String, request: PlayerRequest): Flow<Resource<EmptyDTO>>
    suspend fun pauseMusic(): Flow<Resource<String>>
    suspend fun getSearchPlaylists(querySearch: String): Flow<Resource<SearchPlaylistDTO>>
    suspend fun getPlaylist(playlistId: String): Flow<Resource<Playlist>>
    suspend fun getPlaybackState(): Flow<Resource<PlaybackDTO>>
    suspend fun skipToNextSong(deviceId: String): Flow<Resource<EmptyDTO>>
    suspend fun previousSong(deviceId: String): Flow<Resource<EmptyDTO>>
    suspend fun getCurrentlyPlay(): Flow<Resource<PlaybackDTO>>
    suspend fun saveToActivePlaylist(playlist: Playlist)
    suspend fun getActivePlaylist(): Flow<Playlist>
    suspend fun getUserQueue(): Flow<Resource<PlayerQueueDTO>>
    suspend fun transferPlayback(playbackId: String): Flow<Resource<EmptyDTO>>
}