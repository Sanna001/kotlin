package edu.ukma.kotlin.practice3

interface ContentSource<out T : Content> {
    fun peek(): T?
}

interface ContentProcessor<in T : Content> {
    fun process(content: T)
}

class Playlist<T : Content> : ContentSource<T>, ContentProcessor<T> {
    private val queue = ArrayDeque<T>()

    override fun process(content: T){ queue.add(content)}
    override fun peek(): T? = queue.firstOrNull()
    fun poll(): T? = queue.removeFirstOrNull()
    fun size(): Int = queue.size
    fun isEmpty(): Boolean = queue.isEmpty()
}

inline fun <reified T : Content> List<*>.asContentListOrNull(): List<T>? {
    val res = mutableListOf<T>()
    for (item in this){
        if (item is T) res.add(item) else return null
        }
    return res
    }


