package com.practice.newstrace


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.screens.HomeScreen
import com.screens.LoginScreen
import com.screens.ProfileScreen
import com.screens.SignupScreen

@Composable
fun MyNavigation(modifier: Modifier = Modifier,authViewModel: AuthViewModel,scrapeViewModel : ScrapeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = routes.LoginScreen, builder ={
        composable(routes.LoginScreen){
            LoginScreen(modifier,navController,authViewModel)
        }

        composable(routes.SignupScreen){
            SignupScreen(modifier,navController,authViewModel)
        }
        composable(routes.HomeScreen){
            HomeScreen(modifier,navController, scrapeViewModel)
        }
        composable(routes.ProfileScreen){
            ProfileScreen(modifier,navController,authViewModel)
        }

    })
}