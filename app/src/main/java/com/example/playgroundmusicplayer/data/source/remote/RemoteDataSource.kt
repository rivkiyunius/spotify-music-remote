package com.example.playgroundmusicplayer.data.source.remote

import com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse
import com.example.playgroundmusicplayer.data.source.remote.network.request.PlayerRequestData
import com.example.playgroundmusicplayer.data.source.remote.network.response.DevicesData
import com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData
import com.example.playgroundmusicplayer.data.source.remote.network.response.PlayerQueueData
import com.example.playgroundmusicplayer.data.source.remote.network.response.SearchPlaylistData
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserProfileData
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopArtistData
import com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopTracksData
import com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.PlaylistData
import kotlinx.coroutines.flow.Flow
import okhttp3.ResponseBody

interface RemoteDataSource {
    suspend fun getUserProfile(): Flow<ApiResponse<UserProfileData?>>
    suspend fun getUserTopArtist(): Flow<ApiResponse<UserTopArtistData?>>
    suspend fun getUserTopTracks(): Flow<ApiResponse<UserTopTracksData?>>
    suspend fun getDevices(): Flow<ApiResponse<DevicesData?>>
    suspend fun playOrResumeMusic(deviceId: String, playerRequest: PlayerRequestData): Flow<ApiResponse<ResponseBody?>>
    suspend fun pauseMusic(): Flow<ApiResponse<String?>>
    suspend fun getSearchPlaylists(querySearch: String): Flow<ApiResponse<SearchPlaylistData?>>
    suspend fun getPlaylist(playlistId: String): Flow<ApiResponse<PlaylistData?>>
    suspend fun getPlaybackState(): Flow<ApiResponse<PlaybackData?>>
    suspend fun skipToNextSong(deviceId: String): Flow<ApiResponse<ResponseBody?>>
    suspend fun skipToPreviousSong(deviceId: String): Flow<ApiResponse<ResponseBody?>>
    suspend fun getCurrentlyPlay(): Flow<ApiResponse<PlaybackData?>>
    suspend fun getUserQueue(): Flow<ApiResponse<PlayerQueueData?>>
    suspend fun transferPlayback(deviceIds: List<String>): Flow<ApiResponse<ResponseBody?>>
}