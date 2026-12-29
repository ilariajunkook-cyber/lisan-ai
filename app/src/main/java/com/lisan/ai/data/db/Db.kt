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

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val languageCode: String,
    val bestScore: Int,
    val totalQuestions: Int,
    val completed: Boolean,
    val updatedAt: Long
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val languageCode: String,
    val role: String,
    val content: String,
    val createdAt: Long
)

@Entity(tableName = "activity_days")
data class ActivityDayEntity(
    @PrimaryKey val day: String
)

@Entity(tableName = "saved_words", indices = [Index(value = ["languageCode", "word"], unique = true)])
data class SavedWordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val languageCode: String,
    val word: String,
    val meaning: String,
    val createdAt: Long
)

@Dao
interface ProgressDao {
    @Query("SELECT * FROM lesson_progress")
    fun observeAll(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :id")
    suspend fun get(id: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: LessonProgressEntity)
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM chat_messages WHERE languageCode = :lang ORDER BY id ASC")
    fun observe(lang: String): Flow<List<ChatMessageEntity>>

    @Query("SELECT * FROM chat_messages WHERE languageCode = :lang ORDER BY id ASC")
    suspend fun getAll(lang: String): List<ChatMessageEntity>

    @Insert
    suspend fun insert(message: ChatMessageEntity): Long

    @Query("DELETE FROM chat_messages WHERE languageCode = :lang")
    suspend fun clear(lang: String)
}

@Dao
interface ActivityDao {
    @Query("SELECT * FROM activity_days ORDER BY day DESC")
    fun observeAll(): Flow<List<ActivityDayEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(day: ActivityDayEntity)
}

@Dao
interface SavedWordDao {
    @Query("SELECT * FROM saved_words ORDER BY id DESC")
    fun observeAll(): Flow<List<SavedWordEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(word: SavedWordEntity)

    @Query("DELETE FROM saved_words WHERE id = :id")
    suspend fun delete(id: Long)
}

@Database(
    entities = [
        LessonProgressEntity::class,
        ChatMessageEntity::class,
        ActivityDayEntity::class,
        SavedWordEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao
    abstract fun chatDao(): ChatDao
    abstract fun activityDao(): ActivityDao
    abstract fun savedWordDao(): SavedWordDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "lisan.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
