package com.example.playgroundmusicplayer.data.di

import com.example.playgroundmusicplayer.data.source.local.LocalDataSource
import com.example.playgroundmusicplayer.data.source.local.LocalDataSourceImpl
import com.example.playgroundmusicplayer.data.source.remote.RemoteDataSource
import com.example.playgroundmusicplayer.data.source.remote.RemoteDataSourceImpl
import com.example.playgroundmusicplayer.data.source.remote.network.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.realm.kotlin.Realm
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

    @Provides
    @Singleton
    fun provideLocalDataSource(realm: Realm): LocalDataSource = LocalDataSourceImpl(realm)
}
