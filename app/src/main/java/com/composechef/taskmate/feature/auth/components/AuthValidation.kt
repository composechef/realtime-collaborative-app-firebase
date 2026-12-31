package com.composechef.taskmate.feature.auth.components

import android.util.Patterns

/** Minimum password length. Firebase requires 6, we ask for a little more. */
internal const val MIN_PASSWORD_LENGTH = 8

internal fun isValidEmail(email: String): Boolean =
    Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()

internal fun isValidPassword(password: String): Boolean = password.length >= MIN_PASSWORD_LENGTH
