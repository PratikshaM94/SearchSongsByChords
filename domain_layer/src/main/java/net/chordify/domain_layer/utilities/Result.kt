package net.chordify.domain_layer.utilities

sealed class Result<S, F> {
    data class Failure<S, F>(val error: F) : Result<S, F>()
    data class Success<S, F>(val result: S) : Result<S, F>()
}

fun <S, F> success(result: S) = Result.Success<S, F>(result)

fun <S, F> failure(error: F) = Result.Failure<S, F>(error)