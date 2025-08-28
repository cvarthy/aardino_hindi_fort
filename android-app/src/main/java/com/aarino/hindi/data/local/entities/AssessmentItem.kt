package com.aarino.hindi.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "assessment_items")
data class AssessmentItem(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val levelId: String, // parichaya, prathmik, madhyama
    val skill: String, // reading, listening, grammar, usage, writing
    val difficulty: Int, // 1-5 scale
    val itemType: String, // mcq, cloze, matching, transformation, dictation
    val stem: String, // question or prompt text
    val options: String? = null, // JSON string for multiple choice options
    val correctAnswer: String,
    val rubric: String? = null, // JSON string for scoring criteria
    val sourceReference: String? = null,
    val audioUrl: String? = null, // for listening items
    val imageUrl: String? = null, // for visual items
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

