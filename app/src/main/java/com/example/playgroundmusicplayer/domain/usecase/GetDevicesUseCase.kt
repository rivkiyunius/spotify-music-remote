package com.example.playgroundmusicplayer.domain.usecase

import com.example.playgroundmusicplayer.domain.entity.Devices
import com.example.playgroundmusicplayer.domain.repository.Repository
import com.example.playgroundmusicplayer.domain.usecase.base.BaseUseCase
import com.example.playgroundmusicplayer.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface GetDevicesUseCase : BaseUseCase<Flow<Resource<Devices>>> {
    override suspend fun invoke(): Flow<Resource<Devices>>
}

class GetDevicesUseCaseImpl(private val repository: Repository) : GetDevicesUseCase {
    override suspend fun invoke(): Flow<Resource<Devices>> {
        return repository.getDevices()
    }

}