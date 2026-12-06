package com.example.habit_tracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habit_tracker.presentation.data.entity.User
import com.example.habit_tracker.presentation.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class AuthViewModel(
    private val repository: AuthRepository,
    private val passwordHasher: PasswordHasher
) : ViewModel() {


    private val _uiState = MutableStateFlow(AuthUiState())

    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    //Signup
    fun signup(
        name: String,
        email: String,
        password: String
    ) {

        viewModelScope.launch {
            try {
                _uiState.value = AuthUiState(isLoading = true)

                val existingUser = repository.getUserEmail(email)

                if (existingUser != null) {
                    _uiState.value = AuthUiState(
                        error = "Email already registered"
                    )
                    return@launch
                }

                val hashedPassword = passwordHasher.hash(password)

                val user = User(
                    name = name,
                    email = email,
                    passwordHash = hashedPassword
                )

                repository.insert(user)

                _uiState.value = AuthUiState(
                    isSuccess = true,
                    message = "Account created successfully"
                )
            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    error = "Signup failed: ${e.message}"
                )
            }
        }
    }

    //Login

    fun login(
        email: String,
        password: String
    ) {
        viewModelScope.launch {
            try {
                _uiState.value = AuthUiState(isLoading = true)

                val user = repository.getUserEmail(email)

                if (user == null) {
                    _uiState.value = AuthUiState(
                        error = "User not found"
                    )
                    return@launch
                }

                val isPasswordValid =
                    passwordHasher.verify(password, user.passwordHash)

                if (isPasswordValid) {
                    _uiState.value = AuthUiState(
                        isSuccess = true,
                        message = "Login Successful"
                    )
                } else {
                    _uiState.value = AuthUiState(
                        error = "Incorrect password"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    error = "Login failed: ${e.message}"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState()
    }
}