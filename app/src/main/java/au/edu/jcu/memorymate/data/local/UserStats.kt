package au.edu.jcu.memorymate.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_stats")
data class UserStats(
    @PrimaryKey val id: Int = 1,
    val highScore: Int = 0,
    val gamesPlayed: Int = 0
)