package com.example.habit_tracker.presentation.Screens.Groups

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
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
fun GroupScreen(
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
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()
    val userName = uiState.currentUser?.name ?: ""

    Scaffold(
        topBar = {
            GroupTopBar(
                darkTheme = darkTheme,
                userInitials = userName,
                onThemeToggle = onThemeToggle,
                onProfileClick = { navController.navigate(Routes.Profile) }
            )
        },
        bottomBar = { MyBottomNavBar(navController, Routes.Group) }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
                .padding(all = 10.dp)
        ) {

            Spacer(modifier = Modifier.height(1.dp))

            Row(
                modifier = Modifier
                    .padding(start = 10.dp)
            ) {
                Text(
                    text = "Shared goals. Clear next steps.",
                    color = Color.Gray,
                    fontWeight = FontWeight.W400,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            GroupBothButton()
            Spacer(modifier = Modifier.height(4.dp))
            Box(modifier = Modifier.weight(1f)) {
                GroupGrid(darkTheme = darkTheme)
            }
            Spacer(modifier = Modifier.height(12.dp))

            GroupCodeField(darkTheme = darkTheme)
        }
    }
}
