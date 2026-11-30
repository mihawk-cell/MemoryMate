package au.edu.jcu.memorymate

import au.edu.jcu.memorymate.data.local.UserStats
import org.junit.Assert.assertEquals
import org.junit.Test

class SimpleTest {
    @Test
    fun testUserStatsInitialization() {
        val stats = UserStats(highScore = 10, gamesPlayed = 5)
        assertEquals(10, stats.highScore)
        assertEquals(5, stats.gamesPlayed)
    }
}