package com.example.playgroundmusicplayer.domain.usecase

import android.util.Log
import com.example.playgroundmusicplayer.domain.entity.EmptyEntity
import com.example.playgroundmusicplayer.domain.entity.PlayerRequest
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCaseMultiParam
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PlayOrResumeMusicUseCase :
    BaseUseCaseMultiParam<String, Int, Int, Flow<Resource<EmptyEntity>>> {
    override suspend fun invoke(p1: String, p2: Int, p3: Int): Flow<Resource<EmptyEntity>>
}

class PlayOrPauseMusicUseCaseImpl(private val repository: Repository) : PlayOrResumeMusicUseCase {
    override suspend fun invoke(p1: String, p2: Int, p3: Int): Flow<Resource<EmptyEntity>> {
        Log.d("PROGRESS_MUSIC", "PROGRESS: $p3")
        val request = PlayerRequest(positionMs = p3).also {
            if (p1.contains(Regex.fromLiteral("track"))) {
                it.uris = listOf(p1)
            } else {
                it.contextUri = p1
                it.offset = PlayerRequest.OffsetData(p2)
            }
        }
        return repository.playOrResumeMusic(request)
    }

}