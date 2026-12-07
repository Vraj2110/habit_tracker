package com.example.habit_tracker.presentation.viewmodel

import com.example.habit_tracker.presentation.data.entity.User

data class AuthUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val message: String? = null,
    val error: String? = null,
    val currentUser: User? = null
)
