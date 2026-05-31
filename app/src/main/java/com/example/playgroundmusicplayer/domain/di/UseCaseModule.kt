package com.example.playgroundmusicplayer.domain.di

import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.GetCurrentlyPlayUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetCurrentlyPlayUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.GetDevicesUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetDevicesUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.GetPlaybackStateUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetPlaybackStateUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.GetPlaylistUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetPlaylistUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.GetTokenUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetTokenUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.GetUserProfileUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetUserProfileUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.GetUserTopArtistUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetUserTopArtistUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.GetUserTopTracksUseCase
import com.example.playgroundmusicplayer.domain.usecase.GetUserTopTracksUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.PauseMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.PauseMusicUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.PlayOrPauseMusicUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.PlayOrResumeMusicUseCase
import com.example.playgroundmusicplayer.domain.usecase.SaveTokenUseCase
import com.example.playgroundmusicplayer.domain.usecase.SaveTokenUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.SearchPlaylistUseCase
import com.example.playgroundmusicplayer.domain.usecase.SearchPlaylistUseCaseImpl
import com.example.playgroundmusicplayer.domain.usecase.SkipToNextSongUseCase
import com.example.playgroundmusicplayer.domain.usecase.SkipToNextSongUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class UseCaseModule {
    @Provides
    fun provideSaveTokenUseCase(repository: Repository): SaveTokenUseCase =
        SaveTokenUseCaseImpl(repository)

    @Provides
    fun provideGetTokenUseCase(repository: Repository): GetTokenUseCase =
        GetTokenUseCaseImpl(repository)

    @Provides
    fun provideGetUserProfileUseCase(repository: Repository): GetUserProfileUseCase =
        GetUserProfileUseCaseImpl(repository)

    @Provides
    fun provideGetUserTopArtistUseCase(repository: Repository): GetUserTopArtistUseCase =
        GetUserTopArtistUseCaseImpl(repository)

    @Provides
    fun provideGetUserTopTracksUseCase(repository: Repository): GetUserTopTracksUseCase =
        GetUserTopTracksUseCaseImpl(repository)

    @Provides
    fun provideGetDevicesUseCase(repository: Repository): GetDevicesUseCase =
        GetDevicesUseCaseImpl(repository)

    @Provides
    fun providePlayOrPauseMusicUseCase(repository: Repository): PlayOrResumeMusicUseCase =
        PlayOrPauseMusicUseCaseImpl(repository)

    @Provides
    fun providePauseMusicUseCase(repository: Repository): PauseMusicUseCase =
        PauseMusicUseCaseImpl(repository)

    @Provides
    fun provideSearchPlaylistsUseCase(repository: Repository): SearchPlaylistUseCase =
        SearchPlaylistUseCaseImpl(repository)

    @Provides
    fun provideGetPlaylistUseCase(repository: Repository): GetPlaylistUseCase =
        GetPlaylistUseCaseImpl(repository)

    @Provides
    fun provideGetPLaybackStateUseCase(repository: Repository): GetPlaybackStateUseCase =
        GetPlaybackStateUseCaseImpl(repository)

    @Provides
    fun provideSkipToNextSongUseCase(repository: Repository): SkipToNextSongUseCase =
        SkipToNextSongUseCaseImpl(repository)

    @Provides
    fun provideGetCurrentlyPlayUseCase(repository: Repository): GetCurrentlyPlayUseCase =
        GetCurrentlyPlayUseCaseImpl(repository)
}