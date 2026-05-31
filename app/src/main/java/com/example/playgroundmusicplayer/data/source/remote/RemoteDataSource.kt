package com.example.playgroundmusicplayer.data.source.remote

import kotlinx.coroutines.flow.Flow

interface RemoteDataSource {
    suspend fun getUserProfile(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.UserProfileData?>>
    suspend fun getUserTopArtist(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopArtistData?>>
    suspend fun getUserTopTracks(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopTracksData?>>
    suspend fun getDevices(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.DevicesData?>>
    suspend fun playOrResumeMusic(deviceId: String, playerRequest: com.example.playgroundmusicplayer.data.source.remote.network.request.PlayerRequestData): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.EmptyResponse?>>
    suspend fun pauseMusic(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<String?>>
    suspend fun getSearchPlaylists(querySearch: String): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.SearchPlaylistData?>>
    suspend fun getPlaylist(playlistId: String): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.PlaylistData?>>
    suspend fun getPlaybackState(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData?>>
    suspend fun skipToNextSong(deviceId: String): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.EmptyResponse?>>
    suspend fun getCurrentlyPlay(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData?>>
}