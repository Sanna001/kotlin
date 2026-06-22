package edu.ukma.kotlin.practice3

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PlaybackResultTest {

    private val track = Track("t1", "Song", 210, "Artist")

    @Test
    fun `should return data when result is Success`() {
        val result: PlaybackResult<Track> = PlaybackResult.Success(track)
        assertEquals(track, result.getOrNull())
    }

    @Test
    fun `should return null when result is Failure`() {
        val result: PlaybackResult<Track> = PlaybackResult.Failure.NotFound("t1")
        assertNull(result.getOrNull())
    }

    @Test
    fun `should return data for Success when using getOrDefault`() {
        val default = Track("default", "Default", 0, "Unknown")
        val result: PlaybackResult<Track> = PlaybackResult.Success(track)
        assertEquals(track, result.getOrDefault(default))
    }

    @Test
    fun `should return default for Failure when using getOrDefault`() {
        val default = Track("default", "Default", 0, "Unknown")
        val result: PlaybackResult<Track> = PlaybackResult.Failure.AccessDenied("no subscription")
        assertEquals(default, result.getOrDefault(default))
    }

    @Test
    fun `should return true for Success`() {
        assertTrue(PlaybackResult.Success(track).isSuccess())
    }

    @Test
    fun `should return false for NotFound`() {
        assertFalse(PlaybackResult.Failure.NotFound("t1").isSuccess())
    }

    @Test
    fun `should return false for AccessDenied`() {
        assertFalse(PlaybackResult.Failure.AccessDenied("reason").isSuccess())
    }

    @Test
    fun `should return false for InvalidContent`() {
        assertFalse(PlaybackResult.Failure.InvalidContent("reason").isSuccess())
    }

    @Test
    fun `should return false for PlaybackError`() {
        assertFalse(PlaybackResult.Failure.PlaybackError("reason").isSuccess())
    }

    @Test
    fun `should return null error message for Success`() {
        assertNull(PlaybackResult.Success(track).errorMessageOrNull())
    }

    @Test
    fun `should include id in error message for NotFound`() {
        val result = PlaybackResult.Failure.NotFound("track-1")
        assertTrue(result.errorMessageOrNull()!!.contains("track-1"))
    }

    @Test
    fun `should include reason in error message for AccessDenied`() {
        val result = PlaybackResult.Failure.AccessDenied("no subscription")
        assertTrue(result.errorMessageOrNull()!!.contains("no subscription"))
    }

    @Test
    fun `should include reason in error message for InvalidContent`() {
        val result = PlaybackResult.Failure.InvalidContent("corrupted file")
        assertTrue(result.errorMessageOrNull()!!.contains("corrupted file"))
    }

    @Test
    fun `should include reason in error message for PlaybackError`() {
        val result = PlaybackResult.Failure.PlaybackError("codec not supported")
        assertTrue(result.errorMessageOrNull()!!.contains("codec not supported"))
    }
}
