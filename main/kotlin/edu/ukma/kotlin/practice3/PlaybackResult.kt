package edu.ukma.kotlin.practice3

sealed class PlaybackResult<out T> {
    data class Success<out T>(val data: T) : PlaybackResult<T>()

    sealed class Failure : PlaybackResult<Nothing>() {
        data class NotFound(val id: String) : Failure()
        data class AccessDenied(val reason: String) : Failure()
        data class InvalidContent(val reason: String) : Failure()
        data class PlaybackError(val reason: String) : Failure()
    }
}

fun <T> PlaybackResult<T>.getOrNull(): T? = if (this is PlaybackResult.Success) data else null

fun <T> PlaybackResult<T>.getOrDefault(default: T): T = if (this is PlaybackResult.Success) data else default

fun <T> PlaybackResult<T>.isSuccess(): Boolean = this is PlaybackResult.Success

fun <T> PlaybackResult<T>.errorMessageOrNull(): String? = when(this){
    is PlaybackResult.Success -> null
    is PlaybackResult.Failure.NotFound -> "Not found $id"
    is PlaybackResult.Failure.AccessDenied ->"Access denied $reason"
    is PlaybackResult.Failure.InvalidContent -> "Invalid content $reason"
    is PlaybackResult.Failure.PlaybackError -> "Platback error $reason"
}
