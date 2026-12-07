package com.example.habit_tracker.presentation.naviagtion

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habit_tracker.presentation.Screens.Calendar.CalendarScreen
import com.example.habit_tracker.presentation.Screens.Groups.GroupScreen
import com.example.habit_tracker.presentation.Screens.Profile.ProfileScreen
import com.example.habit_tracker.presentation.Screens.SignupScreen.SignupScreen
import com.example.habit_tracker.presentation.Screens.Tasks.TaskScreen
import com.example.habit_tracker.presentation.Screens.loginscreen.LoginScreen
import com.example.habit_tracker.presentation.data.roomdatabase.Appdatabase
import com.example.habit_tracker.presentation.repository.AuthRepository
import com.example.habit_tracker.presentation.repository.SessionManager
import com.example.habit_tracker.presentation.viewmodel.AuthViewModel
import com.example.habit_tracker.presentation.viewmodel.AuthViewModelFactory
import com.example.habit_tracker.presentation.viewmodel.SimplePasswordHasher

@Composable
fun NavGraph(darkTheme: Boolean, onThemeToggle: () -> Unit) {
    val navController = rememberNavController()
    val context = LocalContext.current.applicationContext
    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(
            AuthRepository(
                Appdatabase.getDatabase(context).userdao(),
                SessionManager(context)
            ),
            SimplePasswordHasher()
        )
    )

    val startDestination: Routes = if (authViewModel.isUserLoggedIn()) Routes.Task else Routes.Login

    NavHost(navController = navController, startDestination = startDestination) {
        composable<Routes.Login> {
            LoginScreen(
                navController = navController,
                darkTheme = darkTheme,
                onThemeToggle = onThemeToggle,
                authViewModel = authViewModel
            )
        }
        composable<Routes.Signup> {
            SignupScreen(
                navController = navController,
                darkTheme = darkTheme,
                onThemeToggle = onThemeToggle,
                authViewModel = authViewModel
            )
        }
        composable<Routes.Task> {
            TaskScreen(navController, darkTheme, onThemeToggle)
        }
        composable<Routes.Calendar> {
            CalendarScreen(navController, darkTheme, onThemeToggle)
        }
        composable<Routes.Group> {
            GroupScreen(navController, darkTheme, onThemeToggle)
        }
        composable<Routes.Profile> {
            ProfileScreen(
                navController = navController,
                darkTheme = darkTheme,
                onThemeToggle = onThemeToggle,
                authViewModel = authViewModel
            )
        }
    }
}
