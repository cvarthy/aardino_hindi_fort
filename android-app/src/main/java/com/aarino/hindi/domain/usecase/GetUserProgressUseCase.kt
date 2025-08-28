package com.aarino.hindi.domain.usecase

import com.aarino.hindi.domain.model.LearningLevel
import com.aarino.hindi.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

data class UserProgress(
    val currentLevel: LearningLevel,
    val currentModule: String,
    val currentLesson: String?,
    val totalStudyTime: Long, // in seconds
    val totalLessonsCompleted: Int,
    val totalAssessmentsTaken: Int,
    val averageScore: Float,
    val levelProgress: Map<String, Float>, // module -> completion percentage
    val skillMastery: Map<String, Float> // skill -> mastery percentage
)

class GetUserProgressUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    
    operator fun invoke(userId: String): Flow<UserProgress?> {
        return userRepository.getUserProgress(userId)
    }
    
    suspend fun updateUserProgress(
        userId: String,
        level: String,
        module: String,
        lesson: String? = null
    ) {
        userRepository.updateUserProgress(userId, level, module, lesson)
    }
    
    suspend fun updateStudyTime(userId: String, additionalTime: Long) {
        userRepository.updateStudyTime(userId, additionalTime)
    }
    
    suspend fun incrementLessonsCompleted(userId: String) {
        userRepository.incrementLessonsCompleted(userId)
    }
    
    suspend fun updateAssessmentStats(userId: String, newScore: Float) {
        userRepository.updateAssessmentStats(userId, newScore)
    }
}
