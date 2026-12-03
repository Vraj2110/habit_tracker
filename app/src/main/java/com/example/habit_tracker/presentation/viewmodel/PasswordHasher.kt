package com.example.habit_tracker.presentation.viewmodel

interface PasswordHasher {

    fun hash(password: String): String

    fun verify(
        password: String,
        passwordHash: String
    ): Boolean
}