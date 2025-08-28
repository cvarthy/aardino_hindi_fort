package com.aarino.hindi.data.local.dao

import androidx.room.*
import com.aarino.hindi.data.local.entities.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    
    @Query("SELECT * FROM users WHERE id = :userId")
    fun getUserById(userId: String): Flow<User?>
    
    @Query("SELECT * FROM users WHERE email = :email")
    suspend fun getUserByEmail(email: String): User?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)
    
    @Update
    suspend fun updateUser(user: User)
    
    @Delete
    suspend fun deleteUser(user: User)
    
    @Query("UPDATE users SET currentLevel = :level, currentModule = :module, updatedAt = :timestamp WHERE id = :userId")
    suspend fun updateUserProgress(userId: String, level: String, module: String, timestamp: Long = System.currentTimeMillis())
    
    @Query("UPDATE users SET totalStudyTime = totalStudyTime + :additionalTime, updatedAt = :timestamp WHERE id = :userId")
    suspend fun updateStudyTime(userId: String, additionalTime: Long, timestamp: Long = System.currentTimeMillis())
    
    @Query("UPDATE users SET totalLessonsCompleted = totalLessonsCompleted + 1, updatedAt = :timestamp WHERE id = :userId")
    suspend fun incrementLessonsCompleted(userId: String, timestamp: Long = System.currentTimeMillis())
    
    @Query("UPDATE users SET totalAssessmentsTaken = totalAssessmentsTaken + 1, averageScore = :newAverageScore, updatedAt = :timestamp WHERE id = :userId")
    suspend fun updateAssessmentStats(userId: String, newAverageScore: Float, timestamp: Long = System.currentTimeMillis())
}
