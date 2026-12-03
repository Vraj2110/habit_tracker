package com.example.habit_tracker.presentation.repository

import com.example.habit_tracker.presentation.data.entity.User
import com.example.habit_tracker.presentation.data.roomdatabase.UserDao
import kotlinx.coroutines.flow.Flow

class AuthRepository(private val dao: UserDao) {

    
    suspend fun getUserEmail(email: String): User? {
        return dao.getUserByEmail(email)

    }
    suspend fun insert(user: User) = dao.insertUser(user)

    suspend fun update(user: User) = dao.updateUser(user)

    suspend fun delete(user: User) = dao.deleteUser(user)

}