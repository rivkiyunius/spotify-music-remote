package com.example.playgroundmusicplayer.data.source.local

import android.util.Log
import com.example.playgroundmusicplayer.data.source.local.entity.PlaylistEntity
import io.realm.kotlin.Realm
import io.realm.kotlin.UpdatePolicy
import io.realm.kotlin.ext.query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

interface LocalDataSource {
    fun getPlaylist(): Flow<PlaylistEntity?>
    suspend fun savePlaylist(playlists: PlaylistEntity)
}

class LocalDataSourceImpl @Inject constructor(private val realm: Realm) : LocalDataSource {
    override fun getPlaylist(): Flow<PlaylistEntity?> {
        // Try to match by URI or id depending on what playlistId contains
        return realm.query<PlaylistEntity>()
            .asFlow()
            .map { it.list.firstOrNull() }
    }

    override suspend fun savePlaylist(playlists: PlaylistEntity) {
        realm.write {
            val allPlaylists = query<PlaylistEntity>().find()
            delete(allPlaylists)
            copyToRealm(playlists, updatePolicy = UpdatePolicy.ALL)
        }
    }
}
