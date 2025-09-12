package com.example.playgroundmusicplayer.data.source

import com.example.playgroundmusicplayer.data.source.network.ApiResponse
import com.example.playgroundmusicplayer.data.source.request.PlayerRequestData
import com.example.playgroundmusicplayer.data.source.response.DevicesData
import com.example.playgroundmusicplayer.data.source.response.EmptyResponse
import com.example.playgroundmusicplayer.data.source.response.PlaybackData
import com.example.playgroundmusicplayer.data.source.response.SearchPlaylistData
import com.example.playgroundmusicplayer.data.source.response.UserProfileData
import com.example.playgroundmusicplayer.data.source.response.UserTopArtistData
import com.example.playgroundmusicplayer.data.source.response.UserTopTracksData
import com.example.playgroundmusicplayer.data.source.response.commonresponse.PlaylistData
import kotlinx.coroutines.flow.Flow

interface RemoteDataSource {
    suspend fun getUserProfile(): Flow<ApiResponse<UserProfileData?>>
    suspend fun getUserTopArtist(): Flow<ApiResponse<UserTopArtistData?>>
    suspend fun getUserTopTracks(): Flow<ApiResponse<UserTopTracksData?>>
    suspend fun getDevices(): Flow<ApiResponse<DevicesData?>>
    suspend fun playOrResumeMusic(deviceId: String, playerRequest: PlayerRequestData): Flow<ApiResponse<EmptyResponse?>>
    suspend fun pauseMusic(): Flow<ApiResponse<String?>>
    suspend fun getSearchPlaylists(querySearch: String): Flow<ApiResponse<SearchPlaylistData?>>
    suspend fun getPlaylist(playlistId: String): Flow<ApiResponse<PlaylistData?>>
    suspend fun getCurrentlyPlaying(): Flow<ApiResponse<PlaybackData?>>
}