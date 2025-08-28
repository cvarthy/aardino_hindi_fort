package com.aarino.hindi.presentation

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
import com.aarino.hindi.presentation.theme.AarinoHindiTheme
import com.aarino.hindi.presentation.ui.onboarding.OnboardingScreen
import com.aarino.hindi.presentation.ui.learning.LearningScreen
import com.aarino.hindi.presentation.ui.assessment.AssessmentScreen
import com.aarino.hindi.presentation.ui.profile.ProfileScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AarinoHindiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AarinoHindiApp()
                }
            }
        }
    }
}

@Composable
fun AarinoHindiApp() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = "onboarding"
    ) {
        composable("onboarding") {
            OnboardingScreen(
                onNavigateToLearning = {
                    navController.navigate("learning") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
            )
        }
        
        composable("learning") {
            LearningScreen(
                onNavigateToAssessment = {
                    navController.navigate("assessment")
                },
                onNavigateToProfile = {
                    navController.navigate("profile")
                }
            )
        }
        
        composable("assessment") {
            AssessmentScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onAssessmentComplete = { score ->
                    // Handle assessment completion
                    navController.popBackStack()
                }
            )
        }
        
        composable("profile") {
            ProfileScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
