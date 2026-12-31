package com.composechef.taskmate.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.composechef.taskmate.data.firebase.FirebaseAuthRepository
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun ResetPasswordRoute(
    onBack: () -> Unit,
    viewModel: ResetPasswordViewModel =
        viewModel { ResetPasswordViewModel(FirebaseAuthRepository(Firebase.auth)) },
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ResetPasswordScreen(
        uiState = uiState,
        onSendResetEmail = viewModel::sendResetEmail,
        onBack = onBack,
    )
}
