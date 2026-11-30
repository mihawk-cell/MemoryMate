package au.edu.jcu.memorymate.data

import au.edu.jcu.memorymate.data.local.UserStats
import au.edu.jcu.memorymate.data.local.UserStatsDao
import kotlinx.coroutines.flow.Flow

class MemoryRepository(private val userStatsDao: UserStatsDao) {
    fun getUserStats(): Flow<UserStats?> = userStatsDao.getUserStats()

    suspend fun saveGameResult(score: Int) {
        userStatsDao.insertUserStats(UserStats(highScore = score, gamesPlayed = 1))
    }
}