package com.example.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "grade_history")
data class GradeHistory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val studentName: String,
    val subject: String,
    val dateString: String,
    val finalScore: Double,
    val scoreLetter: String,
    val scorePredicate: String,
    val textResultJson: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Dao
interface GradeHistoryDao {
    @Query("SELECT * FROM grade_history ORDER BY timestamp DESC")
    fun getAllHistory(): Flow<List<GradeHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: GradeHistory): Long

    @Query("DELETE FROM grade_history WHERE id = :id")
    suspend fun deleteHistoryById(id: Long)

    @Query("DELETE FROM grade_history")
    suspend fun clearAllHistory()
}

@Database(entities = [GradeHistory::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun gradeHistoryDao(): GradeHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "atox_cek_soal_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

class GradeHistoryRepository(private val dao: GradeHistoryDao) {
    val allHistory: Flow<List<GradeHistory>> = dao.getAllHistory()

    suspend fun insert(history: GradeHistory): Long {
        return dao.insertHistory(history)
    }

    suspend fun deleteById(id: Long) {
        dao.deleteHistoryById(id)
    }

    suspend fun clearAll() {
        dao.clearAllHistory()
    }
}
