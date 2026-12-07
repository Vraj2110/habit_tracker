package com.example.habit_tracker.presentation.Screens.Profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.habit_tracker.presentation.UiComponent.MyBottomNavBar
import com.example.habit_tracker.presentation.data.roomdatabase.Appdatabase
import com.example.habit_tracker.presentation.naviagtion.Routes
import com.example.habit_tracker.presentation.repository.AuthRepository
import com.example.habit_tracker.presentation.repository.SessionManager
import com.example.habit_tracker.presentation.viewmodel.AuthViewModel
import com.example.habit_tracker.presentation.viewmodel.AuthViewModelFactory
import com.example.habit_tracker.presentation.viewmodel.SimplePasswordHasher

@Composable
fun ProfileScreen(
    navController: NavController,
    darkTheme: Boolean = false,
    onThemeToggle: () -> Unit = {},
    authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(
            AuthRepository(
                Appdatabase.getDatabase(LocalContext.current.applicationContext).userdao(),
                SessionManager(LocalContext.current.applicationContext)
            ),
            SimplePasswordHasher()
        )
    )
) {
    val scrollState = rememberScrollState()
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()
    var showUpdateBottomSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            ProfileTopBar(
                darkTheme = darkTheme,
                userInitials = uiState.currentUser?.name ?: "",
                onThemeToggle = onThemeToggle,
                onProfileClick = { showUpdateBottomSheet = true }
            )
        },
        bottomBar = { MyBottomNavBar(navController, Routes.Profile) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                ProfileInfoCard(
                    user = uiState.currentUser,
                    darkTheme = darkTheme,
                    onProfileClick = { showUpdateBottomSheet = true }
                )

                ProfileThemeCard(
                    darkTheme = darkTheme,
                    onThemeToggle = onThemeToggle
                )

                Text(
                    text = "APP PREFERENCES",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
                ProfileAppPreferencesToggleCard(darkTheme = darkTheme)

                Text(
                    text = "NOTIFICATIONS",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
                ProfileNotificationCard(darkTheme = darkTheme)

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    ProfileLogoutButton(
                        darkTheme = darkTheme,
                        onLogoutClick = {
                            authViewModel.logout()
                            navController.navigate(Routes.Login) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "TaskSync 1.0.0 · Less noise. More momentum.",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            if (showUpdateBottomSheet) {
                ProfileUpdateBottomSheet(
                    currentName = uiState.currentUser?.name ?: "",
                    currentEmail = uiState.currentUser?.email ?: "",
                    darkTheme = darkTheme,
                    isLoading = uiState.isLoading,
                    onDismissRequest = { showUpdateBottomSheet = false },
                    onUpdateProfile = { newName, newEmail ->
                        authViewModel.updateProfile(newName, newEmail)
                        showUpdateBottomSheet = false
                    }
                )
            }
        }
    }
}
