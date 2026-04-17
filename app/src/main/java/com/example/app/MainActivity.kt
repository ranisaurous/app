package com.example.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.app.navigation.AppNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavHost()
                }
            }
        }
    }
}

//@Composable
//fun AppNavigation() {
//    val navController = rememberNavController()
//
//    NavHost(navController = navController, startDestination = "login") {
//        composable("login") {
//            LoginScreen(
//                onLoginSuccess = {
//                    navController.navigate("dashboard") {
//                        popUpTo("login") { inclusive = true }
//                    }
//                },
//                onRegisterClick = {
//                    navController.navigate("register")
//                }
//            )
//        }
//        composable("register") {
//            RegisterScreen(
//                onRegisterSuccess = {
//                    navController.navigate("login") {
//                        popUpTo("register") { inclusive = true }
//                    }
//                },
//                onBackToLogin = {
//                    navController.popBackStack()
//                }
//            )
//        }
//        composable("dashboard") {
//            DashboardScreen(
//                onLogout = {
//                    navController.navigate("login") {
//                        popUpTo("dashboard") { inclusive = true }
//                    }
//                }
//            )
//        }
//    }
//}
