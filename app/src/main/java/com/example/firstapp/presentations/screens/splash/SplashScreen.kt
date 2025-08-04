package com.example.firstapp.presentations.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstapp.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigate : () -> Unit){
    LaunchedEffect(Unit) {

        delay(5000)
        onNavigate()

    }

    Image(
        painter = painterResource(id = R.drawable.image),
        contentDescription = "Your image",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}

@Preview
@Composable
fun SplashScreenPreview() {
    SplashScreen(onNavigate = {})
}