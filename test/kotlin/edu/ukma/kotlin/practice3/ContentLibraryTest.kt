package edu.ukma.kotlin.practice3

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ContentLibraryTest {

    private val track1 = Track("t1", "Song A", 200, "Artist A")
    private val track2 = Track("t2", "Song B", 300, "Artist B")
    private val podcast = Podcast("p1", "Episode 1", 3600, "Host", 1)

    @Test
    fun `should return the added content`() {
        val library = ContentLibrary<Track>()
        assertEquals(track1, library.add(track1))
    }

    @Test
    fun `should store the content after add`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        assertEquals(1, library.count())
    }

    @Test
    fun `should return content by id when present`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        assertEquals(track1, library.findById("t1"))
    }

    @Test
    fun `should return null when content is not found`() {
        val library = ContentLibrary<Track>()
        assertNull(library.findById("missing"))
    }

    @Test
    fun `should return content when findByIdOrThrow and present`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        assertEquals(track1, library.findByIdOrThrow("t1"))
    }

    @Test
    fun `should throw ContentNotFoundException when findByIdOrThrow and missing`() {
        val library = ContentLibrary<Track>()
        assertThrows<ContentNotFoundException> { library.findByIdOrThrow("missing") }
    }

    @Test
    fun `should return true when removing existing content`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        assertTrue(library.remove("t1"))
    }

    @Test
    fun `should return false when removing non-existent content`() {
        val library = ContentLibrary<Track>()
        assertFalse(library.remove("missing"))
    }

    @Test
    fun `should decrease count after remove`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        library.remove("t1")
        assertEquals(0, library.count())
    }

    @Test
    fun `should return all stored content`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        library.add(track2)
        assertEquals(listOf(track1, track2), library.findAll())
    }

    @Test
    fun `should return empty list when library is empty`() {
        val library = ContentLibrary<Track>()
        assertEquals(emptyList(), library.findAll())
    }

    @Test
    fun `should sum all durations for totalDuration`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        library.add(track2)
        assertEquals(500, library.totalDuration())
    }

    @Test
    fun `should return zero totalDuration for empty library`() {
        val library = ContentLibrary<Track>()
        assertEquals(0, library.totalDuration())
    }

    @Test
    fun `should return correct count`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        library.add(track2)
        assertEquals(2, library.count())
    }

    @Test
    fun `should work with Podcast type`() {
        val library = ContentLibrary<Podcast>()
        library.add(podcast)
        assertEquals(podcast, library.findById("p1"))
    }

    @Test
    fun `should return Success for safeFind when content exists`() {
        val library = ContentLibrary<Track>()
        library.add(track1)
        val result = library.safeFind("t1")
        assertTrue(result.isSuccess())
        assertEquals(track1, result.getOrNull())
    }

    @Test
    fun `should return Failure for safeFind when content is not found`() {
        val library = ContentLibrary<Track>()
        val result = library.safeFind("missing")
        assertFalse(result.isSuccess())
    }
}
