package com.example.playgroundmusicplayer.data.di

import com.example.playgroundmusicplayer.data.RepositoryImpl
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
import com.example.playgroundmusicplayer.data.source.remote.preferences.PreferencesManager
import com.example.playgroundmusicplayer.domain.repository.Repository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {
    @Provides
    @Singleton
    fun providesRepository(
        preferences: PreferencesManager,
        remoteDataSource: RemoteDataSource,
        localDataSource: LocalDataSource,
        userProfileMapper: UserProfileLocalDataMapper,
        userTopArtistMapper: UserTopArtistMapper,
        userTopTracksMapper: UserTopTracksMapper,
        devicesMapper: DevicesMapper,
        emptyMapper: EmptyMapper,
        requestMapper: PlayerRequestMapper,
        searchPlaylistMapper: SearchPlaylistMapper,
        playlistMapper: PlaylistMapper,
        playbackMapper: PlaybackMapper,
        playlistLocalMapper: PlaylistLocalDataMapper,
        playerQueueMapper: PlayerQueueMapper
    ): Repository =
        RepositoryImpl(
            preferences,
            remoteDataSource,
            localDataSource,
            userProfileMapper,
            userTopArtistMapper,
            userTopTracksMapper,
            devicesMapper,
            emptyMapper,
            requestMapper,
            searchPlaylistMapper,
            playlistMapper,
            playlistLocalMapper,
            playbackMapper,
            playerQueueMapper
        )
}