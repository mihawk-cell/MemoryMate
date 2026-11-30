package au.edu.jcu.memorymate.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [UserStats::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userStatsDao(): UserStatsDao
}