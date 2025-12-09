package com.triplink.app.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.triplink.app.ui.screen.LoginScreen
import com.triplink.app.ui.screen.RegisterScreen
import com.triplink.app.ui.screen.ForgotPasswordScreen
import com.triplink.app.ui.theme.TripLinkTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TripLinkTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "login"
                    ) {
                        // Authentication Routes
                        composable("login") {
                            LoginScreen(
                                onNavigateToRegister = {
                                    navController.navigate("register")
                                },
                                onLoginSuccess = {
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                },
                                onForgotPassword = {
                                    navController.navigate("forgot_password")
                                }
                            )
                        }

                        composable("register") {
                            RegisterScreen(
                                onNavigateToLogin = {
                                    navController.navigate("login") {
                                        popUpTo("register") { inclusive = true }
                                    }
                                },
                                onRegisterSuccess = {
                                    navController.navigate("home") {
                                        popUpTo("register") { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable("forgot_password") {
                            ForgotPasswordScreen(
                                onNavigateToLogin = {
                                    navController.navigate("login") {
                                        popUpTo("forgot_password") { inclusive = true }
                                    }
                                }
                            )
                        }

                        // Main App Routes
                        composable("home") {
                            // HomeScreen will be implemented
                            Surface(
                                modifier = Modifier.fillMaxSize(),
                                color = MaterialTheme.colorScheme.background
                            ) {
                                // Placeholder for HomeScreen
                            }
                        }

                        composable("destinations") {
                            // DestinationsScreen will be implemented
                            Surface(
                                modifier = Modifier.fillMaxSize(),
                                color = MaterialTheme.colorScheme.background
                            ) {
                                // Placeholder for DestinationsScreen
                            }
                        }

                        composable("destination_detail/{id}") { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("id") ?: "-1"
                            // DestinationDetailScreen will be implemented
                            Surface(
                                modifier = Modifier.fillMaxSize(),
                                color = MaterialTheme.colorScheme.background
                            ) {
                                // Placeholder for DestinationDetailScreen
                            }
                        }

                        composable("wishlist") {
                            // WishlistScreen will be implemented
                            Surface(
                                modifier = Modifier.fillMaxSize(),
                                color = MaterialTheme.colorScheme.background
                            ) {
                                // Placeholder for WishlistScreen
                            }
                        }

                        composable("profile") {
                            // ProfileScreen will be implemented
                            Surface(
                                modifier = Modifier.fillMaxSize(),
                                color = MaterialTheme.colorScheme.background
                            ) {
                                // Placeholder for ProfileScreen
                            }
                        }

                        // Admin Routes
                        composable("admin_dashboard") {
                            // AdminDashboardScreen will be implemented
                            Surface(
                                modifier = Modifier.fillMaxSize(),
                                color = MaterialTheme.colorScheme.background
                            ) {
                                // Placeholder for AdminDashboardScreen
                            }
                        }
                    }
                }
            }
        }
    }
}