package com.example.playgroundmusicplayer.data.source.remote

import com.example.playgroundmusicplayer.data.di.DefaultDispatcher
import com.example.playgroundmusicplayer.data.utils.getResponse
import com.example.playgroundmusicplayer.utils.PLAYLIST
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RemoteDataSourceImpl @Inject constructor(
    @DefaultDispatcher private val dispatcher: CoroutineDispatcher,
    private val apiService: com.example.playgroundmusicplayer.data.source.remote.network.ApiService
) : RemoteDataSource {
    override suspend fun getUserProfile(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.UserProfileData?>> =
        getResponse(dispatcher) { apiService.getUserProfile() }

    override suspend fun getUserTopArtist(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopArtistData?>> =
        getResponse(dispatcher) { apiService.getUserTopArtist("short_term", "8") }

    override suspend fun getUserTopTracks(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopTracksData?>> =
        getResponse(dispatcher) { apiService.getUserTopTracks("short_term", "12") }

    override suspend fun getDevices(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.DevicesData?>> =
        getResponse(dispatcher) { apiService.getDevices() }

    override suspend fun playOrResumeMusic(deviceId: String, playerRequest: com.example.playgroundmusicplayer.data.source.remote.network.request.PlayerRequestData): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.EmptyResponse?>> =
        getResponse(dispatcher) { apiService.playOrResumeMusic(deviceId, playerRequest) }

    override suspend fun pauseMusic(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<String?>> =
        getResponse(dispatcher) { apiService.pauseMusic() }

    override suspend fun getSearchPlaylists(querySearch: String): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.SearchPlaylistData?>> =
        getResponse(dispatcher) { apiService.getSearchPlaylists(searchQuery = querySearch, type = PLAYLIST, limit = 8) }

    override suspend fun getPlaylist(playlistId: String): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.PlaylistData?>> =
        getResponse(dispatcher) { apiService.getPlaylist(playlistId) }

    override suspend fun getPlaybackState(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData?>> =
        getResponse(dispatcher) { apiService.getPlaybackState() }

    override suspend fun skipToNextSong(deviceId: String): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.EmptyResponse?>> =
        getResponse(dispatcher) { apiService.skipToNextSong(deviceId) }

    override suspend fun getCurrentlyPlay(): Flow<com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse<com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData?>> =
        getResponse(dispatcher) { apiService.getCurrentlyPlay() }
}