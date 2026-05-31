package com.example.playgroundmusicplayer.data.source.local

import android.util.Log
import com.example.playgroundmusicplayer.data.source.local.entity.PlaylistEntity
import io.realm.kotlin.Realm
import io.realm.kotlin.ext.query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

interface LocalDataSource {
    fun getPlaylist(playlistId: String): Flow<PlaylistEntity?>
    suspend fun savePlaylist(playlist: PlaylistEntity)
}

class LocalDataSourceImpl @Inject constructor(private val realm: Realm) : LocalDataSource {
    override fun getPlaylist(playlistId: String): Flow<PlaylistEntity?> {
        Log.d("LOCAL_DS_GET", "Querying for playlistId: $playlistId")
        // Try to match by URI or id depending on what playlistId contains
        return realm.query<PlaylistEntity>("uri == $0 OR snapshotId == $0", playlistId)
            .asFlow()
            .map { it.list.firstOrNull() }
    }

    override suspend fun savePlaylist(playlist: PlaylistEntity) {
        realm.write {
            val existing = query<PlaylistEntity>("uri == $0", playlist.uri).first().find()
            if (existing != null) {
                delete(existing)
            }
            copyToRealm(playlist)
        }
    }
}
