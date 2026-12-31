package com.composechef.taskmate.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.composechef.taskmate.data.firebase.FirebaseAuthRepository
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun SignUpRoute(
    onSignIn: () -> Unit,
    onBack: () -> Unit,
    viewModel: SignUpViewModel = viewModel { SignUpViewModel(FirebaseAuthRepository(Firebase.auth)) },
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    SignUpScreen(
        uiState = uiState,
        onSignUp = viewModel::signUp,
        onSignIn = onSignIn,
        onBack = onBack,
    )
}
