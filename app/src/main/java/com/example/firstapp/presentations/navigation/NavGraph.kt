package com.example.firstapp.presentations.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.firstapp.presentations.screens.login.LoginScreen
import com.example.firstapp.presentations.screens.signup.SignupScreen
import com.example.firstapp.presentations.screens.splash.SplashScreen

@Composable
fun NavGraph(
    navController: NavHostController
){

    NavHost(navController = navController,startDestination = Splash){
        composable<Splash> {
            SplashScreen(onNavigate = {
                navController.navigate(Login){
                    popUpTo(Splash){
                        inclusive = true
                    }
                }
            })
        }

        composable<Login>{
            LoginScreen(onSignup = {
                navController.navigate(Signup)
            })
        }

        composable<Signup>{
            SignupScreen(onLogin = {
                navController.navigate(Login)
            })
        }
    }
}