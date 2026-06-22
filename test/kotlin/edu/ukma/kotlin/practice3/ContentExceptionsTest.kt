package edu.ukma.kotlin.practice3

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ContentExceptionsTest {

    @Test
    fun `should throw ContentNotFoundException for notFound`() {
        assertThrows<ContentNotFoundException> { notFound("track-1") }
    }

    @Test
    fun `should include the id in ContentNotFoundException message`() {
        val ex = assertThrows<ContentNotFoundException> { notFound("track-42") }
        assertTrue(ex.message!!.contains("track-42"))
    }

    @Test
    fun `should make ContentNotFoundException a subtype of ContentException`() {
        assertTrue(ContentNotFoundException("id") is ContentException)
    }

    @Test
    fun `should make InvalidDurationException a subtype of ContentException`() {
        assertTrue(InvalidDurationException(0) is ContentException)
    }

    @Test
    fun `should make AccessDeniedException a subtype of ContentException`() {
        assertTrue(AccessDeniedException("user-1", "content-1") is ContentException)
    }

    @Test
    fun `should throw IllegalArgumentException for zero duration`() {
        assertThrows<IllegalArgumentException> { validateDuration(0) }
    }

    @Test
    fun `should throw IllegalArgumentException for negative duration`() {
        assertThrows<IllegalArgumentException> { validateDuration(-5) }
    }

    @Test
    fun `should not throw for positive duration`() {
        validateDuration(180)
    }

    @Test
    fun `should throw IllegalStateException when subscription is absent`() {
        assertThrows<IllegalStateException> { requireSubscription("user-1", false) }
    }

    @Test
    fun `should include userId in IllegalStateException message`() {
        val ex = assertThrows<IllegalStateException> { requireSubscription("user-42", false) }
        assertTrue(ex.message!!.contains("user-42"))
    }

    @Test
    fun `should not throw when subscription is active`() {
        requireSubscription("user-1", true)
    }

    @Test
    fun `should return stream info when session is open`() {
        val session = MediaSession("content-1")
        assertTrue(session.stream().contains("content-1"))
    }

    @Test
    fun `should throw IllegalStateException when streaming a closed session`() {
        val session = MediaSession("content-1")
        session.close()
        assertThrows<IllegalStateException> { session.stream() }
    }

    @Test
    fun `should set isOpen to false after close`() {
        val session = MediaSession("content-1")
        session.close()
        assertFalse(session.isOpen)
    }

    @Test
    fun `should close session automatically with use`() {
        val session = MediaSession("content-1")
        session.use { }
        assertFalse(session.isOpen)
    }

    @Test
    fun `should close session even when exception is thrown inside use`() {
        val session = MediaSession("content-1")
        assertThrows<RuntimeException> {
            session.use { throw RuntimeException("error") }
        }
        assertFalse(session.isOpen)
    }
}
