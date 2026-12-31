package com.composechef.taskmate

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.composechef.taskmate.core.designsystem.theme.TaskMateTheme
import com.composechef.taskmate.feature.auth.WelcomeScreen

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskMateTheme {
                // For now, the app only shows the welcome screen.
                // You'll connect all the screens with Navigation 3 in the next step of the codelab.
                WelcomeScreen(onGetStarted = {}, onSignIn = {})
            }
        }
    }
}
