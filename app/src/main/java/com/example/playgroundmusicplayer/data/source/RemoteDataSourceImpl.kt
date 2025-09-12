package com.example.playgroundmusicplayer.data.source

import com.example.playgroundmusicplayer.data.di.DefaultDispatcher
import com.example.playgroundmusicplayer.data.source.network.ApiResponse
import com.example.playgroundmusicplayer.data.source.network.ApiService
import com.example.playgroundmusicplayer.data.source.request.PlayerRequestData
import com.example.playgroundmusicplayer.data.source.response.DevicesData
import com.example.playgroundmusicplayer.data.source.response.EmptyResponse
import com.example.playgroundmusicplayer.data.source.response.PlaybackData
import com.example.playgroundmusicplayer.data.source.response.SearchPlaylistData
import com.example.playgroundmusicplayer.data.utils.getResponse
import com.example.playgroundmusicplayer.data.source.response.UserProfileData
import com.example.playgroundmusicplayer.data.source.response.UserTopArtistData
import com.example.playgroundmusicplayer.data.source.response.UserTopTracksData
import com.example.playgroundmusicplayer.data.source.response.commonresponse.PlaylistData
import com.example.playgroundmusicplayer.utils.PLAYLIST
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RemoteDataSourceImpl @Inject constructor(
    @DefaultDispatcher private val dispatcher: CoroutineDispatcher,
    private val apiService: ApiService
) : RemoteDataSource {
    override suspend fun getUserProfile(): Flow<ApiResponse<UserProfileData?>> =
        getResponse(dispatcher) { apiService.getUserProfile() }

    override suspend fun getUserTopArtist(): Flow<ApiResponse<UserTopArtistData?>> =
        getResponse(dispatcher) { apiService.getUserTopArtist("short_term", "8") }

    override suspend fun getUserTopTracks(): Flow<ApiResponse<UserTopTracksData?>> =
        getResponse(dispatcher) { apiService.getUserTopTracks("short_term", "12") }

    override suspend fun getDevices(): Flow<ApiResponse<DevicesData?>> =
        getResponse(dispatcher) { apiService.getDevices() }

    override suspend fun playOrResumeMusic(deviceId: String, playerRequest: PlayerRequestData): Flow<ApiResponse<EmptyResponse?>> =
        getResponse(dispatcher) { apiService.playOrResumeMusic(deviceId, playerRequest) }

    override suspend fun pauseMusic(): Flow<ApiResponse<String?>> =
        getResponse(dispatcher) { apiService.pauseMusic() }

    override suspend fun getSearchPlaylists(querySearch: String): Flow<ApiResponse<SearchPlaylistData?>> =
        getResponse(dispatcher) { apiService.getSearchPlaylists(searchQuery = querySearch, type = PLAYLIST, limit = 8) }

    override suspend fun getPlaylist(playlistId: String): Flow<ApiResponse<PlaylistData?>> =
        getResponse(dispatcher) { apiService.getPlaylist(playlistId) }

    override suspend fun getCurrentlyPlaying(): Flow<ApiResponse<PlaybackData?>> =
        getResponse(dispatcher) {apiService.getPlaybackState()}

}