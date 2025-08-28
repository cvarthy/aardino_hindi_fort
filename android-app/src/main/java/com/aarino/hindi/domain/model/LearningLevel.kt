package com.aarino.hindi.domain.model

enum class LearningLevel(val id: String, val displayName: String, val description: String) {
    PARICHAYA("parichaya", "परिचय", "Beginner level - Introduction to Devanagari script and basic Hindi"),
    PRATHMIK("prathmik", "प्राथमिक", "Elementary level - Building vocabulary and grammar foundation"),
    MADHYAMA("madhyama", "मध्यम", "Intermediate level - Advanced grammar and professional Hindi")
}

data class LevelInfo(
    val level: LearningLevel,
    val modules: List<LearningModule>,
    val targetDuration: String,
    val prerequisites: List<String>,
    val learningObjectives: List<String>
)

data class LearningModule(
    val id: String, // m0, m1, m2, etc.
    val title: String,
    val hindiTitle: String,
    val description: String,
    val lessons: List<LessonInfo>,
    val orderIndex: Int
)

data class LessonInfo(
    val id: String,
    val title: String,
    val description: String?,
    val durationMinutes: Int,
    val difficulty: Int, // 1-5 scale
    val skills: List<LearningSkill>,
    val orderIndex: Int
)

enum class LearningSkill {
    READING,
    WRITING,
    LISTENING,
    SPEAKING,
    GRAMMAR,
    VOCABULARY
}
