package com.composechef.taskmate.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun TaskMateNavigation() {
    var signedIn by rememberSaveable { mutableStateOf(false) }

    if (signedIn) {
        MainNavigation(onSignOut = { signedIn = false })
    } else {
        AuthNavigation(onSignedIn = { signedIn = true })
    }
}
