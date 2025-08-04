package com.example.firstapp.presentations.screens.signup

import androidx.compose.runtime.Composable

@Composable
fun SignupScreen(onLogin: () -> Unit) {
    // Your signup screen UI goes here
    // You can use TextFields for username, email, and password, and a Button for signup
    // Call onLogin() when the user wants to navigate to the login screen

    // Example:
    // TextField(value = "", onValueChange = {}, label = { Text("Username") })
    // Button(onClick = onLogin) { Text("Go to Login") }
}