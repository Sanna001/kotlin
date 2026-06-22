package edu.ukma.kotlin.practice3

import java.io.Closeable

open class ContentException(message: String) : Exception(message)

class ContentNotFoundException(val id: String) : ContentException("Content not found: '$id'")

class InvalidDurationException(val seconds: Int) : ContentException("Invalid duration: $seconds seconds")

class AccessDeniedException(val userId: String, val contentId: String) :
    ContentException("User '$userId' cannot access content '$contentId'")

fun notFound(id: String): Nothing {
    throw ContentNotFoundException(id)
}

fun validateDuration(seconds: Int) {
    require(seconds>0){"Invalid duration: $seconds seconds"}
}

fun requireSubscription(userId: String, hasSubscription: Boolean) {
  check(hasSubscription){
      "User $userId cannot access content"
  }
}

class MediaSession(val contentId: String) : Closeable {
    var isOpen: Boolean = true
        private set

    fun stream(): String {
        if (!isOpen){
            throw IllegalStateException("Already closed")
        }
        return contentId
    }

    override fun close(){
        isOpen=false
    }
}
