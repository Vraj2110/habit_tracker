package com.example.habit_tracker.presentation.repository

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("user_session_prefs", Context.MODE_PRIVATE)

    fun saveUserEmail(email: String) {
        prefs.edit().putString("KEY_LOGGED_IN_EMAIL", email).apply()
    }

    fun getLoggedInEmail(): String? {
        return prefs.getString("KEY_LOGGED_IN_EMAIL", null)
    }

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}
