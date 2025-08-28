package com.aarino.hindi.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val email: String,
    val name: String,
    val locale: String = "en",
    val nativeLanguage: String? = null,
    val currentLevel: String = "parichaya", // parichaya, prathmik, madhyama
    val currentModule: String = "m0",
    val currentLesson: String? = null,
    val totalStudyTime: Long = 0L, // in seconds
    val totalLessonsCompleted: Int = 0,
    val totalAssessmentsTaken: Int = 0,
    val averageScore: Float = 0f,
    val isOnboarded: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

