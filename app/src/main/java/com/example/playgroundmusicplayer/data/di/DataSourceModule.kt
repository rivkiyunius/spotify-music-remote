package com.example.playgroundmusicplayer.data.di

import com.example.playgroundmusicplayer.data.source.RemoteDataSource
import com.example.playgroundmusicplayer.data.source.RemoteDataSourceImpl
import com.example.playgroundmusicplayer.data.source.network.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DataSourceModule {
    @Provides
    @Singleton
    fun provideRemoteDataSource(
        @DefaultDispatcher dispatcher: CoroutineDispatcher,
        apiService: ApiService
    ): RemoteDataSource = RemoteDataSourceImpl(dispatcher, apiService)
}