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
import com.example.playgroundmusicplayer.data.source.remote.network.request.PlayerRequestData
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.zip
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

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
                    val activeDevice = resultMap?.devices?.find { it.isActive == true }
                    preferences.setDeviceID(activeDevice?.id.toString())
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
                    .first()) {
                is ApiResponse.Success -> {
                    val result = response.data?.let { emptyMapper.mapToEntity(it) }
                    emitAll(flowOf(Resource.Success(result ?: EmptyDTO())))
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

    override suspend fun getSearchPlaylists(querySearch: String): Flow<Resource<SearchPlaylistDTO>> {
        return flow {
            when (val response = remoteDataSource.getSearchPlaylists(querySearch).first()) {
                is ApiResponse.Success -> {
                    val result = response.data?.let { searchPlaylistMapper.mapToEntity(it) }
                    emitAll(flowOf(Resource.Success(result ?: SearchPlaylistDTO())))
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
                    Log.d(
                        "REPO_REMOTE",
                        "Remote data for $playlistId: ${result.name} (snapshot: ${result.snapshotId})"
                    )
                    emit(Resource.Success(result))
                }

                is ApiResponse.Error -> {
                    Log.d("TAG_PLAYLIST_ERRORR", response.errorMessage)
                }

                is ApiResponse.Empty -> {
                    Log.d("TAG_EMPTY", response.toString())
                }
            }
        }
    }

    override suspend fun getPlaybackState(): Flow<Resource<PlaybackDTO>> {
        return flow {
            when (val response = remoteDataSource.getPlaybackState().first()) {
                is ApiResponse.Success -> {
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

    override suspend fun skipToNextSong(deviceId: String): Flow<Resource<EmptyDTO>> {
        return flow {
            val contextUri = preferences.getCurrentQueueUri()
            val positionOffset = preferences.getPositionItemPlaylist() + 1
            val requestData = PlayerRequestData(
                contextUri = contextUri,
                uris = listOf(),
                offset = PlayerRequestData.OffsetData(positionOffset),
                positionMs = 0
            )
            val id = if (deviceId == "") {
                preferences.getDeviceID().toString()
            } else {
                preferences.setDeviceID(deviceId)
                deviceId
            }
            when (val response =
                remoteDataSource.playOrResumeMusic(id, requestData.removeUnusedRequest())
                    .first()) {
                is ApiResponse.Success -> {
                    val result = response.data?.let { emptyMapper.mapToEntity(it) }
                    preferences.setPositionItemPlaylist(positionOffset)
                    emitAll(flowOf(Resource.Success(result ?: EmptyDTO())))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error()))
                }

                is ApiResponse.Empty -> {

                }
            }
        }
    }

    override suspend fun previousSong(deviceId: String): Flow<Resource<EmptyDTO>> {
        return flow {
            val contextUri = preferences.getCurrentQueueUri()
            val positionOffset = preferences.getPositionItemPlaylist() - 1
            val requestData = PlayerRequestData(
                contextUri = contextUri,
                uris = listOf(),
                offset = PlayerRequestData.OffsetData(positionOffset),
                positionMs = 0
            )
            val id = if (deviceId == "") {
                preferences.getDeviceID().toString()
            } else {
                preferences.setDeviceID(deviceId)
                deviceId
            }
            when (val response =
                remoteDataSource.playOrResumeMusic(id, requestData.removeUnusedRequest())
                    .first()) {
                is ApiResponse.Success -> {
                    val result = response.data?.let { emptyMapper.mapToEntity(it) }
                    preferences.setPositionItemPlaylist(positionOffset)
                    emitAll(flowOf(Resource.Success(result ?: EmptyDTO())))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error()))
                }

                is ApiResponse.Empty -> {

                }
            }
        }
    }

    override suspend fun getCurrentlyPlay(): Flow<Resource<PlaybackDTO>> {
        return flow {
            when (val data = remoteDataSource.getCurrentlyPlay().first()) {
                is ApiResponse.Success -> {
                    val result = data.data.let { playbackMapper.mapToEntity(it) }
                    emitAll(flowOf(Resource.Success(result)))
                }

                is ApiResponse.Error -> {
                    emitAll(flowOf(Resource.Error()))
                }

                is ApiResponse.Empty -> {
                    emitAll(flowOf(Resource.Empty()))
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
            val data = localDataSource.getPlaylist().first()
            val dataMapper = data?.let { playlist ->
                playlistLocalMapper.mapToDomain(playlist)
            }
            if (dataMapper != null) {
                emit(dataMapper)
            }
        }
    }

    override suspend fun getUserQueue(): Flow<PlayerQueueDTO> {
        return flow {
            when (val data = remoteDataSource.getUserQueue().first()) {
                is ApiResponse.Success -> {
                    val result = data.data?.let { playerQueueMapper.mapToEntity(it) }
                    if (result != null) {
                        emit(result)
                    }
                }

                is ApiResponse.Error -> {

                }

                is ApiResponse.Empty -> {

                }
            }
        }
    }
}