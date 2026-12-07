package com.example.habit_tracker.presentation.repository

import com.example.habit_tracker.presentation.data.entity.User
import com.example.habit_tracker.presentation.data.roomdatabase.UserDao

class AuthRepository(
    private val dao: UserDao,
    private val sessionManager: SessionManager? = null
) {

    suspend fun getUserEmail(email: String): User? {
        return dao.getUserByEmail(email)
    }

    suspend fun insert(user: User) = dao.insertUser(user)

    suspend fun update(user: User) = dao.updateUser(user)

    suspend fun delete(user: User) = dao.deleteUser(user)

    fun saveSession(email: String) {
        sessionManager?.saveUserEmail(email)
    }

    fun getSessionEmail(): String? {
        return sessionManager?.getLoggedInEmail()
    }

    fun clearSession() {
        sessionManager?.clearSession()
    }
}
