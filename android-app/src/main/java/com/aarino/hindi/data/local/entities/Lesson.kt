package com.aarino.hindi.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "lessons")
data class Lesson(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val moduleId: String,
    val title: String,
    val description: String? = null,
    val content: String, // JSON string containing lesson content
    val assets: String? = null, // JSON string containing audio, images, videos
    val durationMinutes: Int = 10,
    val difficulty: Int = 1, // 1-5 scale
    val orderIndex: Int = 0,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

