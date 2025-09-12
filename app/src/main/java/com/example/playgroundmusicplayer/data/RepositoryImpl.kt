package com.example.playgroundmusicplayer.data

import android.util.Log
import com.example.playgroundmusicplayer.data.mapper.DevicesMapper
import com.example.playgroundmusicplayer.data.mapper.EmptyMapper
import com.example.playgroundmusicplayer.data.mapper.PlaybackMapper
import com.example.playgroundmusicplayer.data.mapper.PlayerRequestMapper
import com.example.playgroundmusicplayer.data.mapper.SearchPlaylistMapper
import com.example.playgroundmusicplayer.data.mapper.UserProfileLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.UserTopArtistMapper
import com.example.playgroundmusicplayer.data.mapper.UserTopTracksMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.PlaylistMapper
import com.example.playgroundmusicplayer.data.source.RemoteDataSource
import com.example.playgroundmusicplayer.data.source.network.ApiResponse
import com.example.playgroundmusicplayer.data.source.preferences.PreferencesManager
import com.example.playgroundmusicplayer.data.source.request.PlayerRequestData.Companion.removeUnusedRequest
import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.EmptyEntity
import com.example.playgroundmusicplayer.domain.entity.PlaybackEntity
import com.example.playgroundmusicplayer.domain.entity.PlayerRequest
import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistEntity
import com.example.playgroundmusicplayer.domain.entity.UserProfile
import com.example.playgroundmusicplayer.domain.entity.UserTopArtist
import com.example.playgroundmusicplayer.domain.entity.UserTopTracks
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class RepositoryImpl @Inject constructor(
    private val preferences: PreferencesManager,
    private val remoteDataSource: RemoteDataSource,
    private val userProfileMapper: UserProfileLocalDataMapper,
    private val userTopArtistMapper: UserTopArtistMapper,
    private val userTopTracksMapper: UserTopTracksMapper,
    private val devicesMapper: DevicesMapper,
    private val emptyMapper: EmptyMapper,
    private val requestMapper: PlayerRequestMapper,
    private val searchPlaylistMapper: SearchPlaylistMapper,
    private val playlistMapper: PlaylistMapper,
    private val playbackMapper: PlaybackMapper
) : Repository {

    override fun saveToken(token: String) {
        preferences.setTokenLogin(token)
    }

    override fun getToken(): String? = preferences.getTokenLogin()

    override suspend fun getUserProfile(): Flow<Resource<UserProfile>> {
        return flow {
            when (val response = remoteDataSource.getUserProfile().first()) {
                is ApiResponse.Success -> {
                    val resultMap = response.data?.let { userProfileMapper.mapToEntity(it) }
                    emitAll(flowOf(Resource.Success(resultMap ?: UserProfile())))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error(response.errorMessage)))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "it's empty")
                }
            }
        }
    }

    override suspend fun getUserTopArtist(): Flow<Resource<List<UserTopArtist>>> {
        return flow {
            when (val response = remoteDataSource.getUserTopArtist().first()) {
                is ApiResponse.Success -> {
                    val resultMap = userTopArtistMapper.mapListToEntities(response.data?.items)
                    emitAll(flowOf(Resource.Success(resultMap)))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error(response.errorMessage)))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "it's empty")
                }
            }
        }
    }

    override suspend fun getUserTopTracks(): Flow<Resource<List<UserTopTracks>>> {
        return flow {
            when (val response = remoteDataSource.getUserTopTracks().first()) {
                is ApiResponse.Success -> {
                    val resultMap = userTopTracksMapper.mapListToEntities(response.data?.items)
                    emitAll(flowOf(Resource.Success(resultMap)))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error(response.errorMessage)))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "it's empty")
                }
            }
        }
    }

    override suspend fun getDevices(): Flow<Resource<Devices>> {
        return flow {
            when (val response = remoteDataSource.getDevices().first()) {
                is ApiResponse.Success -> {
                    val resultMap = response.data?.let { devicesMapper.mapToEntity(it) }
                    emitAll(flowOf(Resource.Success(resultMap ?: Devices())))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error(response.errorMessage)))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "it's empty")
                }
            }
        }
    }

    override suspend fun playOrResumeMusic(
        deviceId: String,
        request: PlayerRequest
    ): Flow<Resource<EmptyEntity>> {
        val requestData = requestMapper.mapEntityToData(request)
        return flow {
            when (val response =
                remoteDataSource.playOrResumeMusic(deviceId, requestData.removeUnusedRequest())
                    .first()) {
                is ApiResponse.Success -> {
                    val result = response.data?.let { emptyMapper.mapToEntity(it) }
                    emitAll(flowOf(Resource.Success(result ?: EmptyEntity())))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error()))
                }

                is ApiResponse.Empty -> {

                }
            }
        }
    }

    override suspend fun pauseMusic(): Flow<Resource<String>> {
        return flow {
            when (val response = remoteDataSource.pauseMusic().first()) {
                is ApiResponse.Success -> {
                    Log.d("REPOS_PAUSED_SUCCESS", "test")
                    val result = response.data
                    emitAll(flowOf(Resource.Success(result ?: "")))
                }

                is ApiResponse.Error -> {
                    Log.d("TAG_ERROR", "ERROR: ${response.errorMessage}")
                    emitAll(flowOf(Resource.Error()))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "test")
                }
            }
        }
    }

    override suspend fun getSearchPlaylists(querySearch: String): Flow<Resource<SearchPlaylistEntity>> {
        return flow {
            when (val response = remoteDataSource.getSearchPlaylists(querySearch).first()) {
                is ApiResponse.Success -> {
                    val result = response.data?.let { searchPlaylistMapper.mapToEntity(it) }
                    emitAll(flowOf(Resource.Success(result ?: SearchPlaylistEntity())))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error()))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "test")
                }
            }
        }
    }

    override suspend fun getPlaylist(playlistId: String): Flow<Resource<Playlist>> {
        return flow {
            when (val response = remoteDataSource.getPlaylist(playlistId).first()) {
                is ApiResponse.Success -> {
                    val result = playlistMapper.mapToEntity(response.data)
                    emitAll(flowOf(Resource.Success(result)))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error()))
                    Log.d("TAG_PLAYLIST_ERRORR", response.errorMessage)
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", response.toString())
                }
            }
        }
    }

    override suspend fun getCurrentlyPlaying(): Flow<Resource<PlaybackEntity>> {
        return flow {
            when (val response = remoteDataSource.getCurrentlyPlaying().first()) {
                is ApiResponse.Success -> {
                    Log.d("TAG_CURRENTLY_SUCCESS", response.toString())
                    if (response.data != null) {
                        val result = response.data.let { playbackMapper.mapToEntity(it) }
                        emitAll(flowOf(Resource.Success(result)))
                    } else {
                        emitAll(flowOf(Resource.Empty()))
                    }
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error()))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY_RESPONSE", response.toString())
                }
            }
        }
    }
}