package com.example.firstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.firstapp.presentations.navigation.NavGraph
import com.example.firstapp.presentations.theme.BeneficiaryAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


            setContent {
                BeneficiaryAppTheme {
                    val navController = rememberNavController()
                    NavGraph(navController)

                }
        }
    }

}