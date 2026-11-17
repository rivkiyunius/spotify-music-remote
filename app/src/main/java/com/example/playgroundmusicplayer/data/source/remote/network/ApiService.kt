package com.example.playgroundmusicplayer.data.source.remote.network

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
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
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
    ): Response<ResponseBody>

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

    @POST("v1/me/player/next")
    suspend fun skipToNextSong(@Query("device_id") deviceId: String): Response<ResponseBody>

    @POST("v1/me/player/previous")
    suspend fun skipToPreviousSong(@Query("device_id") deviceId: String): Response<ResponseBody>

    @GET("v1/me/player/currently-playing")
    suspend fun getCurrentlyPlay(): Response<PlaybackData>

    @GET("v1/me/player/queue")
    suspend fun getUserQueue(): Response<PlayerQueueData>

    @PUT("v1/me/player")
    suspend fun transferPlayback(@Body request: TransferPlaybackRequestData): Response<ResponseBody>
}