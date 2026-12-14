package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val id: Int = 1,
    val unlockedUnits: List<Int> = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11),
    val coins: Int = 0,
    val xp: Int = 0,
    val badges: List<String> = emptyList(),
    val streakDays: Int = 0,
    val lastPracticeDate: String = "",
    val unitScores: List<Int> = listOf(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0), // Index 1..11 used
    val toolkitUsageFlags: List<Boolean> = List(16) { false },
    val soundEnabled: Boolean = true,
    val passedUnit: List<Boolean> = listOf(false, false, false, false, false, false, false, false, false, false, false, false), // Index 1..11 used
    val fontSize: String = "Medium",
    val darkMode: Boolean = false,
    val themeName: String = "Frosted Glass",
    val gamesPlayed: Int = 0,
    val gamesCorrectAnswers: Int = 0,
    val gamesXpEarned: Int = 0,
    val gamesCoinsEarned: Int = 0
) {
    val level: Int
        get() = (xp / 100) + 1
}
