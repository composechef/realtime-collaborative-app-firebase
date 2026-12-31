package com.composechef.taskmate.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.composechef.taskmate.feature.auth.AuthUiState
import com.composechef.taskmate.feature.auth.ResetPasswordScreen
import com.composechef.taskmate.feature.auth.ResetPasswordUiState
import com.composechef.taskmate.feature.auth.SignInScreen
import com.composechef.taskmate.feature.auth.SignUpScreen
import com.composechef.taskmate.feature.auth.WelcomeScreen

@Composable
fun AuthNavigation(onSignedIn: () -> Unit) {
    val backStack = rememberNavBackStack(Welcome)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Welcome> {
                WelcomeScreen(
                    onGetStarted = { backStack.add(SignUp) },
                    onSignIn = { backStack.add(SignIn) },
                )
            }
            entry<SignIn> {
                SignInScreen(
                    uiState = AuthUiState.Idle,
                    onSignIn = { _, _ -> onSignedIn() },
                    onForgotPassword = { backStack.add(ResetPassword) },
                    onCreateAccount = { backStack.replaceLast(SignUp) },
                    onBack = { backStack.removeLastOrNull() },
                )
            }
            entry<SignUp> {
                SignUpScreen(
                    uiState = AuthUiState.Idle,
                    onSignUp = { _, _, _ -> onSignedIn() },
                    onSignIn = { backStack.replaceLast(SignIn) },
                    onBack = { backStack.removeLastOrNull() },
                )
            }
            entry<ResetPassword> {
                ResetPasswordScreen(
                    uiState = ResetPasswordUiState.Idle,
                    onSendResetEmail = {},
                    onBack = { backStack.removeLastOrNull() },
                )
            }
        },
    )
}
