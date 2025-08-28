package com.aarino.hindi.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val levelId: String,
    val moduleId: String,
    val lessonId: String,
    val status: String = "not_started", // not_started, in_progress, completed
    val score: Float? = null, // 0.0 to 100.0
    val timeSpentSeconds: Long = 0L,
    val attemptsCount: Int = 0,
    val lastAttemptAt: Long? = null,
    val completedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
