package com.triplink.app

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.triplink.app.ui.admin.AdminDestinationEditScreen
import com.triplink.app.ui.admin.AdminUserDetailsScreen
import com.triplink.app.ui.screen.AdminDashboardScreen
import com.triplink.app.ui.screen.DestinationDetailsScreen
import com.triplink.app.ui.screen.DestinationsScreen
import com.triplink.app.ui.screen.ForgotPasswordScreen
import com.triplink.app.ui.screen.HomeScreen
import com.triplink.app.ui.screen.LoginScreen
import com.triplink.app.ui.screen.ProfileScreen
import com.triplink.app.ui.screen.RegisterScreen

@Composable
fun TripLinkNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onNavigateToRegister = { navController.navigate("register") },
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onForgotPassword = { navController.navigate("forgot_password") }
            )
        }

        composable("register") {
            RegisterScreen(
                onNavigateToLogin = { navController.navigate("login") },
                onRegisterSuccess = {
                    navController.navigate("home") {
                        popUpTo("register") { inclusive = true }
                    }
                }
            )
        }

        composable("forgot_password") {
            ForgotPasswordScreen(
                onNavigateToLogin = { navController.navigate("login") }
            )
        }

        composable("home") {
            HomeScreen(
                onNavigateToDestinations = { navController.navigate("destinations") },
                onNavigateToDestinationDetail = { id: Int ->
                    navController.navigate("destination/$id")
                }
            )
        }

        composable("destinations") {
            DestinationsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDestinationDetails = { id: Int ->
                    navController.navigate("destination/$id")
                },
                viewModel = hiltViewModel()
            )
        }

        composable(
            "destination/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val destinationId = backStackEntry.arguments?.getInt("id") ?: 0
            DestinationDetailsScreen(
                destinationId = destinationId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("profile") {
            ProfileScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("admin") {
            AdminDashboardScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDestinationAdd = { navController.navigate("admin/destination/add") },
                onNavigateToDestinationEdit = { id -> navController.navigate("admin/destination/edit/$id") },
                onNavigateToUserDetails = { id -> navController.navigate("admin/user/$id") }
            )
        }

        composable("admin/destination/add") {
            AdminDestinationEditScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            "admin/destination/edit/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val destinationId = backStackEntry.arguments?.getInt("id")
            AdminDestinationEditScreen(
                destinationId = destinationId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            "admin/user/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("id") ?: 0
            AdminUserDetailsScreen(
                userId = userId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
