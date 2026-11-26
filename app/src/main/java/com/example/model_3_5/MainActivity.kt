package com.example.model_3_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.model_3_5.DetailsScreen
import com.example.model_3_5.HomeScreen
import com.example.model_3_5.Routes
import com.example.model_3_5.ui.theme.Model_35Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Model_35Theme {
                Surface(modifier = Modifier) {
                    // 1. Создаем навигатор
                    val navController = rememberNavController()

                    // 2. Создаем NavHost
                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME // Стартовый экран
                    ) {
                        // Экран Home
                        composable(Routes.HOME) {
                            HomeScreen(
                                onNavigateToDetails = {
                                    navController.navigate(Routes.DETAILS)
                                }
                            )
                        }

                        // Экран Details
                        composable(Routes.DETAILS) {
                            DetailsScreen()
                        }
                    }
                }
            }
        }
    }
}