package com.example.playgroundmusicplayer.domain.usecase.base

interface BaseUseCase<R> {
    suspend operator fun invoke(): R
}

interface BaseUseCaseWithRequest<T, R> {
    suspend operator fun invoke(param: T): R
}

interface BaseUseCaseMultiParam<T1, T2, T3, R> {
    suspend fun invoke(p1: T1, p2: T2, p3: T3): R
}

interface BaseUseCaseWithVarArgs<T1, R> {
    suspend fun invoke(vararg p1: T1): R
}