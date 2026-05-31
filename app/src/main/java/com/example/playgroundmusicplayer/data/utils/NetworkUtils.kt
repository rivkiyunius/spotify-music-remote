package com.example.playgroundmusicplayer.data.utils

import com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.Response

suspend fun <T> getResponse(
    dispatcher: CoroutineDispatcher,
    request: suspend () -> Response<T>
): Flow<ApiResponse<T?>> {
    return flow {
        try {
            val response = request()
            val data = response.body()
            if (data != null || response.code() in 200..299) {
                emit(ApiResponse.Success(data))
            } else {
                emit(ApiResponse.Empty)
            }
        } catch (e: IllegalStateException) {
            if (request().code() in 200..299) {
                emit(ApiResponse.Success(request().body()))
            } else {
                emit(ApiResponse.Error(errorMessage = e.message.toString()))
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(errorMessage = e.message.toString()))
        }
    }.flowOn(dispatcher)
}