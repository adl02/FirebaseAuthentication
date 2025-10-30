package com.howtokaise.firebaseauthentication.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.howtokaise.firebaseauthentication.presentation.screens.HomeScreen
import com.howtokaise.firebaseauthentication.presentation.screens.LoginScreen
import com.howtokaise.firebaseauthentication.presentation.screens.SignupScreen
import com.howtokaise.firebaseauthentication.presentation.viewmodel.AuthViewModel

@Composable
fun AppNavigation(modifier: Modifier = Modifier, authViewModel: AuthViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login", builder = {

        composable("login") {
            LoginScreen(modifier,navController,authViewModel)
        }

        composable("signup") {
            SignupScreen(modifier,navController,authViewModel)
        }

        composable("home"){
            HomeScreen(modifier,navController,authViewModel)
        }

    })
}