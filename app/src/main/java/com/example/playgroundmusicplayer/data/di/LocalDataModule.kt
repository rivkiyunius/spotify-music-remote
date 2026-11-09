package com.example.playgroundmusicplayer.data.di

import com.example.playgroundmusicplayer.data.source.local.entity.AddedByEntity
import com.example.playgroundmusicplayer.data.source.local.entity.AlbumEntity
import com.example.playgroundmusicplayer.data.source.local.entity.ArtistEntity
import com.example.playgroundmusicplayer.data.source.local.entity.ItemEntity
import com.example.playgroundmusicplayer.data.source.local.entity.PlaylistEntity
import com.example.playgroundmusicplayer.data.source.local.entity.TrackEntity
import com.example.playgroundmusicplayer.data.source.local.entity.TracksEntity
import com.example.playgroundmusicplayer.data.source.local.entity.VideoThumbnailEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class LocalDataModule {
    @Provides
    @Singleton
    fun providesRealm(): Realm {
        val entityClasses = setOf(
            PlaylistEntity::class,
            TracksEntity::class,
            ItemEntity::class,
            AddedByEntity::class,
            VideoThumbnailEntity::class,
            TrackEntity::class,
            AlbumEntity::class,
            ArtistEntity::class
        )
        val config = RealmConfiguration.Builder(schema = entityClasses).build()
        return Realm.open(config)
    }
}