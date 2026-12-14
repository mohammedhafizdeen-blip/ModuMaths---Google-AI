package com.example.data

import kotlinx.coroutines.flow.Flow

class UserProgressRepository(private val userProgressDao: UserProgressDao) {
    val userProgress: Flow<UserProgress?> = userProgressDao.getUserProgress()

    suspend fun getUserProgressOnce(): UserProgress? {
        return userProgressDao.getUserProgressOnce()
    }

    suspend fun saveUserProgress(progress: UserProgress) {
        userProgressDao.saveUserProgress(progress)
    }

    suspend fun clearAll() {
        userProgressDao.clearAll()
    }
}
