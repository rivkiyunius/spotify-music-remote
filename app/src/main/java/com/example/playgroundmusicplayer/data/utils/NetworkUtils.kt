package com.example.playgroundmusicplayer.data.utils

import com.example.playgroundmusicplayer.data.source.remote.network.ApiResponse
import com.example.playgroundmusicplayer.data.source.remote.network.response.SpotifyErrorResponse
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.Response

import com.google.gson.Gson
import okhttp3.ResponseBody

fun <T> getResponse(
    dispatcher: CoroutineDispatcher,
    request: suspend () -> Response<T>
): Flow<ApiResponse<T?>> {
    return flow {
        try {
            val response = request()

            if (response.isSuccessful) {
                // HTTP 200..299 -> Success branch
                emit(ApiResponse.Success(response.body()))
            } else {
                // HTTP 4xx or 5xx -> Parse error JSON from errorBody()
                val errorJson = response.errorBody()?.string()
                val errorObj = try {
                    Gson().fromJson(errorJson, SpotifyErrorResponse::class.java)
                } catch (e: Exception) {
                    null
                }

                val errorMessage = errorObj?.error?.message ?: "HTTP Error ${response.code()}"
                emit(ApiResponse.Error(errorMessage = errorMessage))
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(errorMessage = e.message.toString()))
        }
    }.flowOn(dispatcher)
}