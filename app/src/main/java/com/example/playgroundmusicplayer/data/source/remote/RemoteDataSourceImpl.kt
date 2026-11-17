package com.example.playgroundmusicplayer.data.source.remote

import com.example.playgroundmusicplayer.data.di.DefaultDispatcher
import com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse
import com.example.playgroundmusicplayer.data.source.remote.network.ApiService
import com.example.playgroundmusicplayer.data.source.remote.network.request.PlayerRequestData
import com.example.playgroundmusicplayer.data.source.remote.network.request.TransferPlaybackRequestData
import com.example.playgroundmusicplayer.data.source.remote.network.response.DevicesData
import com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData
import com.example.playgroundmusicplayer.data.source.remote.network.response.PlayerQueueData
import com.example.playgroundmusicplayer.data.source.remote.network.response.SearchPlaylistData
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserProfileData
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopArtistData
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopTracksData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.PlaylistData
import com.example.playgroundmusicplayer.data.utils.getResponse
import com.example.playgroundmusicplayer.utils.PLAYLIST
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import okhttp3.ResponseBody
import javax.inject.Inject

class RemoteDataSourceImpl @Inject constructor(
    @param:DefaultDispatcher private val dispatcher: CoroutineDispatcher,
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

    override suspend fun playOrResumeMusic(
        deviceId: String,
        playerRequest: PlayerRequestData
    ): Flow<ApiResponse<ResponseBody?>> =
        getResponse(dispatcher) { apiService.playOrResumeMusic(deviceId, playerRequest) }

    override suspend fun pauseMusic(): Flow<ApiResponse<String?>> =
        getResponse(dispatcher) { apiService.pauseMusic() }

    override suspend fun getSearchPlaylists(querySearch: String): Flow<ApiResponse<SearchPlaylistData?>> =
        getResponse(dispatcher) {
            apiService.getSearchPlaylists(searchQuery = querySearch, type = PLAYLIST, limit = 8)
        }

    override suspend fun getPlaylist(playlistId: String): Flow<ApiResponse<PlaylistData?>> =
        getResponse(dispatcher) { apiService.getPlaylist(playlistId) }

    override suspend fun getPlaybackState(): Flow<ApiResponse<PlaybackData?>> =
        getResponse(dispatcher) { apiService.getPlaybackState() }

    override suspend fun skipToNextSong(deviceId: String): Flow<ApiResponse<ResponseBody?>> =
        getResponse(dispatcher) { apiService.skipToNextSong(deviceId) }

    override suspend fun skipToPreviousSong(deviceId: String): Flow<ApiResponse<ResponseBody?>> =
        getResponse(dispatcher) { apiService.skipToPreviousSong(deviceId) }

    override suspend fun getCurrentlyPlay(): Flow<ApiResponse<PlaybackData?>> =
        getResponse(dispatcher) { apiService.getCurrentlyPlay() }

    override suspend fun getUserQueue(): Flow<ApiResponse<PlayerQueueData?>> =
        getResponse(dispatcher) { apiService.getUserQueue() }

    override suspend fun transferPlayback(deviceIds: List<String>): Flow<ApiResponse<ResponseBody?>> =
        getResponse(dispatcher) {
            val request = TransferPlaybackRequestData(deviceIds = deviceIds)
            apiService.transferPlayback(request)
        }

}