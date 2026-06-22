package edu.ukma.kotlin.practice3

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PlaylistTest {

    private val track1 = Track("t1", "Song A", 200, "Artist A")
    private val track2 = Track("t2", "Song B", 300, "Artist B")
    private val track3 = Track("t3", "Song C", 240, "Artist C")

    @Test
    fun `should add content after process`() {
        val playlist = Playlist<Track>()
        playlist.process(track1)
        assertEquals(1, playlist.size())
    }

    @Test
    fun `should return first item without removing it`() {
        val playlist = Playlist<Track>()
        playlist.process(track1)
        playlist.process(track2)
        assertEquals(track1, playlist.peek())
        assertEquals(2, playlist.size())
    }

    @Test
    fun `should return null when peeking empty playlist`() {
        assertNull(Playlist<Track>().peek())
    }

    @Test
    fun `should remove and return first item after poll`() {
        val playlist = Playlist<Track>()
        playlist.process(track1)
        playlist.process(track2)
        assertEquals(track1, playlist.poll())
        assertEquals(1, playlist.size())
    }

    @Test
    fun `should return null when polling empty playlist`() {
        assertNull(Playlist<Track>().poll())
    }

    @Test
    fun `should return items in FIFO order`() {
        val playlist = Playlist<Track>()
        playlist.process(track1)
        playlist.process(track2)
        playlist.process(track3)
        assertEquals(track1, playlist.poll())
        assertEquals(track2, playlist.poll())
        assertEquals(track3, playlist.poll())
    }

    @Test
    fun `should return correct size`() {
        val playlist = Playlist<Track>()
        playlist.process(track1)
        playlist.process(track2)
        assertEquals(2, playlist.size())
    }

    @Test
    fun `should return true for isEmpty on empty playlist`() {
        assertTrue(Playlist<Track>().isEmpty())
    }

    @Test
    fun `should return false for isEmpty when playlist has items`() {
        val playlist = Playlist<Track>()
        playlist.process(track1)
        assertFalse(playlist.isEmpty())
    }

    @Test
    fun `should return typed list when all elements match the type`() {
        val tracks: List<*> = listOf(track1, track2)
        assertEquals(listOf(track1, track2), tracks.asContentListOrNull<Track>())
    }

    @Test
    fun `should return null when any element does not match the type`() {
        val mixed: List<*> = listOf(track1, Podcast("p1", "Episode 1", 3600, "Host", 1))
        assertNull(mixed.asContentListOrNull<Track>())
    }

    @Test
    fun `should return empty list for empty input`() {
        assertEquals(emptyList<Track>(), listOf<Content>().asContentListOrNull<Track>())
    }

    @Test
    fun `should return null for list containing a different content type`() {
        val videos: List<*> = listOf(Video("v1", "Tutorial", 600, "1080p"))
        assertNull(videos.asContentListOrNull<Track>())
    }

    @Test
    fun `should assign Playlist of Track to ContentSource of Content`() {
        val playlist = Playlist<Track>()
        playlist.process(track1)
        val source: ContentSource<Content> = playlist
        assertEquals(track1, source.peek())
    }

    @Test
    fun `should assign Playlist of Content to ContentProcessor of Track`() {
        val playlist = Playlist<Content>()
        val processor: ContentProcessor<Track> = playlist
        processor.process(track1)
        assertEquals(1, playlist.size())
    }
}
