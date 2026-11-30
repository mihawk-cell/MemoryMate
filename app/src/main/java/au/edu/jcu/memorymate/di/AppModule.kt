package au.edu.jcu.memorymate.di

import android.content.Context
import androidx.room.Room
import au.edu.jcu.memorymate.data.MemoryRepository
import au.edu.jcu.memorymate.data.local.AppDatabase
import au.edu.jcu.memorymate.data.local.UserStatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "memory_mate_db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideUserStatsDao(db: AppDatabase): UserStatsDao = db.userStatsDao()

    @Provides
    @Singleton
    fun provideMemoryRepository(dao: UserStatsDao): MemoryRepository {
        return MemoryRepository(dao)
    }
}