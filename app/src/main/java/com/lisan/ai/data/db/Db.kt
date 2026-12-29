package com.lisan.ai.data.db

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val emoji: String,
    val xp: Int = 0,
    val createdAt: Long
)

@Entity(tableName = "lesson_progress", primaryKeys = ["profileId", "lessonId"])
data class LessonProgressEntity(
    val profileId: Long,
    val lessonId: String,
    val languageCode: String,
    val bestScore: Int,
    val totalQuestions: Int,
    val completed: Boolean,
    val updatedAt: Long
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val profileId: Long,
    val languageCode: String,
    val role: String,
    val content: String,
    val createdAt: Long
)

@Entity(tableName = "activity_days", primaryKeys = ["profileId", "day"])
data class ActivityDayEntity(
    val profileId: Long,
    val day: String
)

@Entity(tableName = "saved_words", indices = [Index(value = ["profileId", "languageCode", "word"], unique = true)])
data class SavedWordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val profileId: Long,
    val languageCode: String,
    val word: String,
    val meaning: String,
    val createdAt: Long
)

@Entity(tableName = "achievements", primaryKeys = ["profileId", "key"])
data class AchievementEntity(
    val profileId: Long,
    val key: String,
    val unlockedAt: Long
)

@Dao
interface ProfileDao {
    @Query("SELECT * FROM profiles ORDER BY xp DESC, createdAt ASC")
    fun observeAll(): Flow<List<ProfileEntity>>

    @Query("SELECT * FROM profiles")
    suspend fun getAll(): List<ProfileEntity>

    @Query("SELECT * FROM profiles WHERE id = :id")
    suspend fun get(id: Long): ProfileEntity?

    @Insert
    suspend fun insert(profile: ProfileEntity): Long

    @Query("UPDATE profiles SET xp = xp + :amount WHERE id = :id")
    suspend fun addXp(id: Long, amount: Int)

    @Query("DELETE FROM profiles WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT COUNT(*) FROM profiles")
    suspend fun count(): Int

    @Query("DELETE FROM lesson_progress WHERE profileId = :profileId")
    suspend fun purgeProgress(profileId: Long)

    @Query("DELETE FROM chat_messages WHERE profileId = :profileId")
    suspend fun purgeChat(profileId: Long)

    @Query("DELETE FROM activity_days WHERE profileId = :profileId")
    suspend fun purgeDays(profileId: Long)

    @Query("DELETE FROM saved_words WHERE profileId = :profileId")
    suspend fun purgeWords(profileId: Long)

    @Query("DELETE FROM achievements WHERE profileId = :profileId")
    suspend fun purgeAchievements(profileId: Long)
}

@Dao
interface ProgressDao {
    @Query("SELECT * FROM lesson_progress WHERE profileId = :profileId")
    fun observeAll(profileId: Long): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE profileId = :profileId AND lessonId = :lessonId")
    suspend fun get(profileId: Long, lessonId: String): LessonProgressEntity?

    @Query("SELECT * FROM lesson_progress WHERE profileId = :profileId")
    suspend fun getAll(profileId: Long): List<LessonProgressEntity>

    @Query("SELECT COUNT(*) FROM lesson_progress WHERE profileId = :profileId AND completed = 1")
    suspend fun countCompleted(profileId: Long): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: LessonProgressEntity)
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM chat_messages WHERE profileId = :profileId AND languageCode = :lang ORDER BY id ASC")
    fun observe(profileId: Long, lang: String): Flow<List<ChatMessageEntity>>

    @Query("SELECT * FROM chat_messages WHERE profileId = :profileId AND languageCode = :lang ORDER BY id ASC")
    suspend fun getAll(profileId: Long, lang: String): List<ChatMessageEntity>

    @Insert
    suspend fun insert(message: ChatMessageEntity): Long

    @Query("DELETE FROM chat_messages WHERE profileId = :profileId AND languageCode = :lang")
    suspend fun clear(profileId: Long, lang: String)
}

@Dao
interface ActivityDao {
    @Query("SELECT * FROM activity_days WHERE profileId = :profileId ORDER BY day DESC")
    fun observeAll(profileId: Long): Flow<List<ActivityDayEntity>>

    @Query("SELECT day FROM activity_days WHERE profileId = :profileId ORDER BY day DESC")
    suspend fun getDays(profileId: Long): List<String>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(day: ActivityDayEntity)
}

@Dao
interface SavedWordDao {
    @Query("SELECT * FROM saved_words WHERE profileId = :profileId ORDER BY id DESC")
    fun observeAll(profileId: Long): Flow<List<SavedWordEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(word: SavedWordEntity): Long

    @Query("DELETE FROM saved_words WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("SELECT COUNT(*) FROM saved_words WHERE profileId = :profileId")
    suspend fun count(profileId: Long): Int
}

@Dao
interface AchievementDao {
    @Query("SELECT * FROM achievements WHERE profileId = :profileId")
    fun observeAll(profileId: Long): Flow<List<AchievementEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun unlock(item: AchievementEntity): Long

    @Query("SELECT * FROM achievements WHERE profileId = :profileId")
    suspend fun getAll(profileId: Long): List<AchievementEntity>
}

@Database(
    entities = [
        ProfileEntity::class,
        LessonProgressEntity::class,
        ChatMessageEntity::class,
        ActivityDayEntity::class,
        SavedWordEntity::class,
        AchievementEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun progressDao(): ProgressDao
    abstract fun chatDao(): ChatDao
    abstract fun activityDao(): ActivityDao
    abstract fun savedWordDao(): SavedWordDao
    abstract fun achievementDao(): AchievementDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "loghati.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
