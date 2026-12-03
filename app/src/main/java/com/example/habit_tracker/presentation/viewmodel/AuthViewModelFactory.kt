package com.example.habit_tracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.habit_tracker.presentation.repository.AuthRepository

class AuthViewModelFactory (
    private val repository: AuthRepository,
    private val passwordHasher: PasswordHasher
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {

            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(
                repository,
                passwordHasher
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}