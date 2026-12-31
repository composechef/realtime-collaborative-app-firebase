package com.composechef.taskmate.core.designsystem.components

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult

/** Shows a snackbar with an "Undo" action and calls [onUndo] when it is tapped. */
suspend fun SnackbarHostState.showUndoSnackbar(
    message: String,
    undoLabel: String,
    duration: SnackbarDuration = SnackbarDuration.Short,
    onUndo: () -> Unit,
) {
    currentSnackbarData?.dismiss()
    val result = showSnackbar(message = message, actionLabel = undoLabel, duration = duration)
    if (result == SnackbarResult.ActionPerformed) onUndo()
}
