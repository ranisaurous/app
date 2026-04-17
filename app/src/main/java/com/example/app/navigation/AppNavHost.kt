package com.example.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.app.products.AddProductScreen
import com.example.app.screens.LoginScreen
import com.example.app.screens.RegisterScreen
import com.example.app.screens.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier=Modifier,
    navController: NavHostController= rememberNavController(),
    startDestination: String=ROUTE_SPLASH
){
    NavHost(
        navController=navController,
        modifier = modifier,
        startDestination = startDestination
    ){
        composable(ROUTE_LOGIN){
            LoginScreen(navController)
        }
        composable(ROUTE_REGISTER){

            RegisterScreen ( navController )
        }
        composable(ROUTE_SPLASH){
            SplashScreen(navController)
        }
        composable(ROUTE_ADDPRODUCT) {
            AddProductScreen(navController)
        }
    }
}


