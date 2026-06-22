package edu.ukma.kotlin.practice3

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

private data class RatedTrack(
    override val id: String,
    override val title: String,
    override val durationSeconds: Int,
    val artist: String,
    val rating: Double,
) : Content, Comparable<RatedTrack> {
    override fun compareTo(other: RatedTrack): Int = rating.compareTo(other.rating)
}

class RankedLibraryTest {

    private val low = RatedTrack("t1", "Song A", 200, "Artist A", 3.0)
    private val mid = RatedTrack("t2", "Song B", 300, "Artist B", 4.5)
    private val high = RatedTrack("t3", "Song C", 240, "Artist C", 5.0)

    @Test
    fun `should return the top rated item`() {
        val library = RankedLibrary<RatedTrack>()
        library.add(low)
        library.add(mid)
        library.add(high)
        assertEquals(high, library.findTop())
    }

    @Test
    fun `should return the bottom rated item`() {
        val library = RankedLibrary<RatedTrack>()
        library.add(low)
        library.add(mid)
        library.add(high)
        assertEquals(low, library.findBottom())
    }

    @Test
    fun `should return null for findTop when library is empty`() {
        assertNull(RankedLibrary<RatedTrack>().findTop())
    }

    @Test
    fun `should return null for findBottom when library is empty`() {
        assertNull(RankedLibrary<RatedTrack>().findBottom())
    }

    @Test
    fun `should return items within the given range`() {
        val library = RankedLibrary<RatedTrack>()
        library.add(low)
        library.add(mid)
        library.add(high)
        val result = library.findInRange(low, mid)
        assertTrue(result.containsAll(listOf(low, mid)))
        assertFalse(result.contains(high))
    }

    @Test
    fun `should return empty list when no items fall in range`() {
        val library = RankedLibrary<RatedTrack>()
        library.add(low)
        assertEquals(emptyList(), library.findInRange(mid, high))
    }
}
