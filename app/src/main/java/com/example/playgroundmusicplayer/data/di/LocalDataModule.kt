package com.example.playgroundmusicplayer.data.di

import com.example.playgroundmusicplayer.data.source.local.entity.PlaylistEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration

@Module
@InstallIn(SingletonComponent::class)
class LocalDataModule {
    @Provides
    fun providesRealm(): Realm {
        val config = RealmConfiguration.Builder(schema = setOf(PlaylistEntity::class)).build()
        return Realm.open(config)
    }
}