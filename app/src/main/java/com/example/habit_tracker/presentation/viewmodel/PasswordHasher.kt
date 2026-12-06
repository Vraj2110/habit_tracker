package com.example.habit_tracker.presentation.viewmodel

import java.security.MessageDigest

interface PasswordHasher {

    fun hash(password: String): String

    fun verify(
        password: String,
        passwordHash: String
    ): Boolean
}

class SimplePasswordHasher : PasswordHasher {
    override fun hash(password: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(password.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    override fun verify(password: String, passwordHash: String): Boolean {
        return hash(password) == passwordHash
    }
}