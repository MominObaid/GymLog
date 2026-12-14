package com.example.gymlog.model

data class ExerciseGuide(
    val id: Int,
    val name: String,
    val muscleGroup: String,
    val equipment: String,
    val difficulty: String,
    val setupInstructions: String,
    val executionInstructions: String,
    val proTips: String,
    val commonMistakes: String,
    val videoUrl: String,
    val youtubeVideoId: String
)
