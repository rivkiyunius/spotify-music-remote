package com.example.playgroundmusicplayer.data.source.remote.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("v1/me")
    suspend fun getUserProfile(): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.UserProfileData>

    @GET("v1/me/top/artists")
    suspend fun getUserTopArtist(
        @Query("time_range") timeRange: String,
        @Query("limit") limit: String
    ): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopArtistData>

    @GET("v1/me/top/tracks")
    suspend fun getUserTopTracks(
        @Query("time_range") timeRange: String,
        @Query("limit") limit: String
    ): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.UserTopTracksData>

    @GET("v1/me/player/devices")
    suspend fun getDevices(): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.DevicesData>

    @PUT("v1/me/player/play")
    suspend fun playOrResumeMusic(
        @Query("device_id") deviceId: String,
        @Body request: com.example.playgroundmusicplayer.data.source.remote.network.request.PlayerRequestData
    ): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.EmptyResponse>

    @PUT("v1/me/player/pause")
    suspend fun pauseMusic(): Response<String?>

    @GET("v1/search")
    suspend fun getSearchPlaylists(
        @Query("q") searchQuery: String,
        @Query("type") type: String,
        @Query("limit") limit: Int
    ): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.SearchPlaylistData>

    @GET("v1/playlists/{playlistId}")
    suspend fun getPlaylist(@Path("playlistId") playlistId: String): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.commonresponse.PlaylistData>

    @GET("v1/me/player")
    suspend fun getPlaybackState(): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData>

    @POST("v1/me/player/next")
    suspend fun skipToNextSong(@Query("device_id") deviceId: String): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.EmptyResponse>

    @GET("v1/me/player/currently-playing")
    suspend fun getCurrentlyPlay(): Response<com.example.playgroundmusicplayer.data.source.remote.network.response.PlaybackData>
}