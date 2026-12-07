package com.example.habit_tracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habit_tracker.presentation.data.entity.User
import com.example.habit_tracker.presentation.repository.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AuthViewModel(
    private val repository: AuthRepository,
    private val passwordHasher: PasswordHasher
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        checkSession()
    }

    fun isUserLoggedIn(): Boolean {
        return repository.getSessionEmail() != null
    }

    private fun checkSession() {
        val sessionEmail = repository.getSessionEmail()
        if (!sessionEmail.isNullOrBlank()) {
            viewModelScope.launch {
                try {
                    val user = withContext(Dispatchers.IO) {
                        repository.getUserEmail(sessionEmail)
                    }
                    if (user != null) {
                        _uiState.update { it.copy(currentUser = user) }
                    } else {
                        repository.clearSession()
                    }
                } catch (e: Exception) {
                    // Ignore session check errors silently
                }
            }
        }
    }

    // Signup
    fun signup(
        name: String,
        email: String,
        password: String
    ) {
        val trimmedName = name.trim()
        val trimmedEmail = email.trim()

        viewModelScope.launch {
            try {
                _uiState.update { it.copy(isLoading = true, error = null) }

                val existingUser = withContext(Dispatchers.IO) {
                    repository.getUserEmail(trimmedEmail)
                }

                if (existingUser != null) {
                    _uiState.update {
                        it.copy(isLoading = false, error = "Email already registered")
                    }
                    return@launch
                }

                val hashedPassword = passwordHasher.hash(password)
                val user = User(
                    name = trimmedName,
                    email = trimmedEmail,
                    passwordHash = hashedPassword
                )

                withContext(Dispatchers.IO) {
                    repository.insert(user)
                }

                val createdUser = withContext(Dispatchers.IO) {
                    repository.getUserEmail(trimmedEmail)
                } ?: user

                repository.saveSession(trimmedEmail)

                _uiState.update {
                    AuthUiState(
                        isSuccess = true,
                        currentUser = createdUser,
                        message = "Account created successfully"
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = "Signup failed: ${e.message}")
                }
            }
        }
    }

    // Login
    fun login(
        email: String,
        password: String
    ) {
        val trimmedEmail = email.trim()

        viewModelScope.launch {
            try {
                _uiState.update { it.copy(isLoading = true, error = null) }

                val user = withContext(Dispatchers.IO) {
                    repository.getUserEmail(trimmedEmail)
                }

                if (user == null) {
                    _uiState.update {
                        it.copy(isLoading = false, error = "User not found")
                    }
                    return@launch
                }

                val isPasswordValid = passwordHasher.verify(password, user.passwordHash)

                if (isPasswordValid) {
                    repository.saveSession(trimmedEmail)
                    _uiState.update {
                        AuthUiState(
                            isSuccess = true,
                            currentUser = user,
                            message = "Login Successful"
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(isLoading = false, error = "Incorrect password")
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = "Login failed: ${e.message}")
                }
            }
        }
    }

    // Update Profile Name & Email
    fun updateProfile(
        newName: String,
        newEmail: String
    ) {
        val trimmedName = newName.trim()
        val trimmedEmail = newEmail.trim()

        val currentUser = _uiState.value.currentUser ?: return

        viewModelScope.launch {
            try {
                _uiState.update { it.copy(isLoading = true, error = null) }

                // If email has changed, verify if new email is already taken by another account
                if (trimmedEmail != currentUser.email) {
                    val existingUser = withContext(Dispatchers.IO) {
                        repository.getUserEmail(trimmedEmail)
                    }
                    if (existingUser != null && existingUser.id != currentUser.id) {
                        _uiState.update {
                            it.copy(isLoading = false, error = "Email is already in use by another account")
                        }
                        return@launch
                    }
                }

                val updatedUser = currentUser.copy(
                    name = trimmedName,
                    email = trimmedEmail
                )

                withContext(Dispatchers.IO) {
                    repository.update(updatedUser)
                }

                repository.saveSession(trimmedEmail)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        currentUser = updatedUser,
                        message = "Profile updated successfully"
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = "Profile update failed: ${e.message}")
                }
            }
        }
    }

    // Logout
    fun logout() {
        repository.clearSession()
        _uiState.value = AuthUiState()
    }

    fun resetState() {
        val currentUser = _uiState.value.currentUser
        _uiState.value = AuthUiState(currentUser = currentUser)
    }
}
