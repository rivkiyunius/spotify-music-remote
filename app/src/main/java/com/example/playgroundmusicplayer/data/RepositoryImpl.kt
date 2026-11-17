package com.example.playgroundmusicplayer.data

import android.util.Log
import com.example.playgroundmusicplayer.data.mapper.DevicesMapper
import com.example.playgroundmusicplayer.data.mapper.EmptyMapper
import com.example.playgroundmusicplayer.data.mapper.PlaybackMapper
import com.example.playgroundmusicplayer.data.mapper.PlayerQueueMapper
import com.example.playgroundmusicplayer.data.mapper.PlayerRequestMapper
import com.example.playgroundmusicplayer.data.mapper.SearchPlaylistMapper
import com.example.playgroundmusicplayer.data.mapper.UserProfileLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.UserTopArtistMapper
import com.example.playgroundmusicplayer.data.mapper.UserTopTracksMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.PlaylistLocalDataMapper
import com.example.playgroundmusicplayer.data.mapper.commonmapper.PlaylistMapper
import com.example.playgroundmusicplayer.data.source.local.LocalDataSource
import com.example.playgroundmusicplayer.data.source.remote.RemoteDataSource
import com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse
import com.example.playgroundmusicplayer.data.source.remote.network.request.PlayerRequestData.Companion.removeUnusedRequest
import com.example.playgroundmusicplayer.data.source.remote.preferences.PreferencesManager
import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.entity.EmptyDTO
import com.example.playgroundmusicplayer.domain.entity.PlaybackDTO
import com.example.playgroundmusicplayer.domain.entity.PlayerQueueDTO
import com.example.playgroundmusicplayer.domain.entity.PlayerRequest
import com.example.playgroundmusicplayer.domain.entity.SearchPlaylistDTO
import com.example.playgroundmusicplayer.domain.entity.UserProfile
import com.example.playgroundmusicplayer.domain.entity.UserTopArtist
import com.example.playgroundmusicplayer.domain.entity.UserTopTracks
import com.example.playgroundmusicplayer.domain.entity.commonentity.Playlist
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.utils.Resource
import com.example.playgroundmusicplayer.domain.utils.Resource.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RepositoryImpl @Inject constructor(
    private val preferences: PreferencesManager,
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource,
    private val userProfileMapper: UserProfileLocalDataMapper,
    private val userTopArtistMapper: UserTopArtistMapper,
    private val userTopTracksMapper: UserTopTracksMapper,
    private val devicesMapper: DevicesMapper,
    private val emptyMapper: EmptyMapper,
    private val requestMapper: PlayerRequestMapper,
    private val searchPlaylistMapper: SearchPlaylistMapper,
    private val playlistMapper: PlaylistMapper,
    private val playlistLocalMapper: PlaylistLocalDataMapper,
    private val playbackMapper: PlaybackMapper,
    private val playerQueueMapper: PlayerQueueMapper
) : Repository {

    override fun saveToken(token: String) {
        preferences.setTokenLogin(token)
    }

    override fun getToken(): String? = preferences.getTokenLogin()

    override suspend fun getUserProfile(): Flow<Resource<UserProfile>> {
        return flow {
            when (val response = remoteDataSource.getUserProfile().firstOrNull()) {
                is ApiResponse.Success -> {
                    val resultMap = response.data?.let { userProfileMapper.mapToEntity(it) }
                    emit(Resource.Success(resultMap ?: UserProfile()))
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "it's empty")
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun getUserTopArtist(): Flow<Resource<List<UserTopArtist>>> {
        return flow {
            when (val response = remoteDataSource.getUserTopArtist().firstOrNull()) {
                is ApiResponse.Success -> {
                    val resultMap = userTopArtistMapper.mapListToEntities(response.data?.items)
                    emit(Resource.Success(resultMap))
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "it's empty")
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun getUserTopTracks(): Flow<Resource<List<UserTopTracks>>> {
        return flow {
            when (val response = remoteDataSource.getUserTopTracks().firstOrNull()) {
                is ApiResponse.Success -> {
                    val resultMap = userTopTracksMapper.mapListToEntities(response.data?.items)
                    emit(Resource.Success(resultMap))
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "it's empty")
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun getDevices(): Flow<Resource<Devices>> {
        return flow {
            when (val response = remoteDataSource.getDevices().firstOrNull()) {
                is ApiResponse.Success -> {
                    val resultMap = response.data?.let { devicesMapper.mapToEntity(it) }
                    val activeDevice = resultMap?.devices?.find { it.isActive == true }
                    preferences.setDeviceID(activeDevice?.id.toString())
                    emit(Resource.Success(resultMap ?: Devices()))
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "it's empty")
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun playOrResumeMusic(
        deviceId: String,
        request: PlayerRequest
    ): Flow<Resource<EmptyDTO>> {
        val requestData = requestMapper.mapEntityToData(request)
        val id = if (deviceId == "") {
            preferences.getDeviceID().toString()
        } else {
            preferences.setDeviceID(deviceId)
            deviceId
        }
        with(request) {
            preferences.setCurrentQueueUri(contextUri ?: "")
            preferences.setPositionItemPlaylist(offset?.position ?: 0)
        }
        return flow {
            when (val response =
                remoteDataSource.playOrResumeMusic(id, requestData.removeUnusedRequest())
                    .firstOrNull()) {
                is ApiResponse.Success -> {
                    emit(Resource.Success(EmptyDTO()))
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun pauseMusic(): Flow<Resource<String>> {
        return flow {
            when (val response = remoteDataSource.pauseMusic().firstOrNull()) {
                is ApiResponse.Success -> {
                    val result = response.data
                    emit(Resource.Success(result ?: ""))
                }

                is ApiResponse.Error -> {
                    Log.d("TAG_ERROR", "ERROR: ${response.errorMessage}")
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "test")
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun getSearchPlaylists(querySearch: String): Flow<Resource<SearchPlaylistDTO>> {
        return flow {
            when (val response = remoteDataSource.getSearchPlaylists(querySearch).firstOrNull()) {
                is ApiResponse.Success -> {
                    val result = response.data?.let { searchPlaylistMapper.mapToEntity(it) }
                    emit(Resource.Success(result ?: SearchPlaylistDTO()))
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", "test")
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun getPlaylist(playlistId: String): Flow<Resource<Playlist>> {
        return flow {
            when (val response = remoteDataSource.getPlaylist(playlistId).firstOrNull()) {
                is ApiResponse.Success -> {
                    val result = playlistMapper.mapToEntity(response.data)
                    Log.d(
                        "REPO_REMOTE",
                        "Remote data for $playlistId: ${result.name} (snapshot: ${result.snapshotId})"
                    )
                    emit(Resource.Success(result))
                }

                is ApiResponse.Error -> {
                    Log.d("TAG_PLAYLIST_ERRORR", response.errorMessage)
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", response.toString())
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun getPlaybackState(): Flow<Resource<PlaybackDTO>> {
        return flow {
            when (val response = remoteDataSource.getPlaybackState().firstOrNull()) {
                is ApiResponse.Success -> {
                    if (response.data != null) {
                        val contextUri = response.data.context?.uri ?: ""
                        Log.d("TAG_CONTEXT_URI", contextUri)
                        preferences.setCurrentQueueUri(contextUri)

                        val result = response.data.let { playbackMapper.mapToEntity(it) }
                        emit(Resource.Success(result))
                    } else {
                        emit(Resource.Empty())
                    }
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY_RESPONSE", response.toString())
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun skipToNextSong(deviceId: String): Flow<Resource<EmptyDTO>> {
        return flow {
            val id = if (deviceId == "") {
                preferences.getDeviceID().toString()
            } else {
                preferences.setDeviceID(deviceId)
                deviceId
            }
            when (val response = remoteDataSource.skipToNextSong(id).firstOrNull()) {
                is ApiResponse.Success -> {
                    emit(Resource.Success(EmptyDTO()))
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun previousSong(deviceId: String): Flow<Resource<EmptyDTO>> {
        return flow {
            val id = if (deviceId == "") {
                preferences.getDeviceID().toString()
            } else {
                preferences.setDeviceID(deviceId)
                deviceId
            }
            when (val response = remoteDataSource.skipToPreviousSong(id).firstOrNull()) {
                is ApiResponse.Success -> {
                    emit(Resource.Success(EmptyDTO()))
                }

                is ApiResponse.Error -> {
                    Log.d(
                        "TAG_ERROR_RESPONSE",
                        "YOU'VE BEEN GOT ERROR RESPONSE!: ${response.errorMessage}"
                    )
                    emit(Resource.Error(response.errorMessage))
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY_RESPONSE", "YOU'VE BEEN GOT EMPTY RESPONSE!")
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun getCurrentlyPlay(): Flow<Resource<PlaybackDTO>> {
        return flow {
            when (val data = remoteDataSource.getCurrentlyPlay().firstOrNull()) {
                is ApiResponse.Success -> {
                    val result = data.data.let { playbackMapper.mapToEntity(it) }
                    emit(Resource.Success(result))
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(data.errorMessage))
                }

                is ApiResponse.Empty -> {
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun saveToActivePlaylist(playlist: Playlist) {
        val entity = playlistLocalMapper.mapToEntity(playlist)
        localDataSource.savePlaylist(entity)
    }

    override suspend fun getActivePlaylist(): Flow<Playlist> {
        return flow {
            val data = localDataSource.getPlaylist().firstOrNull()
            val dataMapper = data?.let { playlist ->
                playlistLocalMapper.mapToDomain(playlist)
            }
            if (dataMapper != null) {
                emit(dataMapper)
            }
        }
    }

    override suspend fun getUserQueue(): Flow<Resource<PlayerQueueDTO>> {
        return flow {
            when (val data = remoteDataSource.getUserQueue().firstOrNull()) {
                is ApiResponse.Success -> {
                    val result = data.data?.let { playerQueueMapper.mapToEntity(it) }
                    if (result != null) {
                        emit(Resource.Success(result))
                    } else {
                        emit(Resource.Empty())
                    }
                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(data.errorMessage))
                }

                is ApiResponse.Empty -> {
                    emit(Resource.Empty())
                }

                null -> {
                    emit(Resource.Error("No data received"))
                }
            }
        }
    }

    override suspend fun transferPlayback(playbackId: String): Flow<Resource<EmptyDTO>> {
        return flow {
            when (val result = remoteDataSource.transferPlayback(listOf(playbackId)).first()) {
                is ApiResponse.Success -> {
                    emit(Resource.Success(EmptyDTO()))
                }

                is ApiResponse.Empty -> {

                }

                is ApiResponse.Error -> {
                    emit(Resource.Error(message = result.errorMessage))
                }

            }
        }
    }
}