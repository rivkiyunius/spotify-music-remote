package com.example.playgroundmusicplayer.data.source.network

import com.example.playgroundmusicplayer.data.source.request.PlayerRequestData
import com.example.playgroundmusicplayer.data.source.response.DevicesData
import com.example.playgroundmusicplayer.data.source.response.EmptyResponse
import com.example.playgroundmusicplayer.data.source.response.PlaybackData
import com.example.playgroundmusicplayer.data.source.response.SearchPlaylistData
import com.example.playgroundmusicplayer.data.source.response.UserProfileData
import com.example.playgroundmusicplayer.data.source.response.UserTopArtistData
import com.example.playgroundmusicplayer.data.source.response.UserTopTracksData
import com.example.playgroundmusicplayer.data.source.response.commonresponse.PlaylistData
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("v1/me")
    suspend fun getUserProfile(): Response<UserProfileData>

    @GET("v1/me/top/artists")
    suspend fun getUserTopArtist(
        @Query("time_range") timeRange: String,
        @Query("limit") limit: String
    ): Response<UserTopArtistData>

    @GET("v1/me/top/tracks")
    suspend fun getUserTopTracks(
        @Query("time_range") timeRange: String,
        @Query("limit") limit: String
    ): Response<UserTopTracksData>

    @GET("v1/me/player/devices")
    suspend fun getDevices(): Response<DevicesData>

    @PUT("v1/me/player/play")
    suspend fun playOrResumeMusic(
        @Query("device_id") deviceId: String,
        @Body request: PlayerRequestData
    ): Response<EmptyResponse>

    @PUT("v1/me/player/pause")
    suspend fun pauseMusic(): Response<String?>

    @GET("v1/search")
    suspend fun getSearchPlaylists(
        @Query("q") searchQuery: String,
        @Query("type") type: String,
        @Query("limit") limit: Int
    ): Response<SearchPlaylistData>

    @GET("v1/playlists/{playlistId}")
    suspend fun getPlaylist(@Path("playlistId") playlistId: String): Response<PlaylistData>

    @GET("v1/me/player")
    suspend fun getPlaybackState(): Response<PlaybackData>
}