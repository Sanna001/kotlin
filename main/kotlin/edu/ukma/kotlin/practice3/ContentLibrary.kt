package edu.ukma.kotlin.practice3

interface Content {
    val id: String
    val title: String
    val durationSeconds: Int
}

data class Track(
    override val id: String,
    override val title: String,
    override val durationSeconds: Int,
    val artist: String,
) : Content

data class Podcast(
    override val id: String,
    override val title: String,
    override val durationSeconds: Int,
    val host: String,
    val episodeNumber: Int,
) : Content

data class Video(
    override val id: String,
    override val title: String,
    override val durationSeconds: Int,
    val resolution: String,
) : Content

class ContentLibrary<T : Content> {
    private val store = mutableMapOf<String, T>()

    fun add(content: T): T {store[content.id]=content; return content}
    fun findById(id: String): T? = store[id]
    fun findByIdOrThrow(id: String): T = findById(id)?: notFound(id)
    fun remove(id: String): Boolean =store.remove(id) != null
    fun findAll(): List<T> = store.values.toList()
    fun totalDuration(): Int = store.values.sumOf{it.durationSeconds}
    fun count(): Int = store.size
}

fun <T : Content> ContentLibrary<T>.safeFind(id: String): PlaybackResult<T> =
    runCatching{findByIdOrThrow(id)}.fold(
        onSuccess = {PlaybackResult.Success(it)},
        onFailure = {PlaybackResult.Failure.NotFound(id)}
    )

class RankedLibrary<T> where T : Content, T : Comparable<T> {
    private val store = mutableMapOf<String, T>()

    fun add(content: T): T {store[content.id]=content; return content}
    fun findTop(): T? = store.values.maxOrNull()
    fun findBottom(): T? = store.values.minOrNull()
    fun findInRange(from: T, to: T): List<T> =store.values.filter{it in from.. to}
}
