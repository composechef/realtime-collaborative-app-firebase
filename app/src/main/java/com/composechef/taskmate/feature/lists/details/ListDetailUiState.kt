package com.composechef.taskmate.feature.lists.details

import com.composechef.taskmate.core.model.SharedList
import com.composechef.taskmate.core.model.Task

sealed interface ListDetailUiState {
    data object Loading : ListDetailUiState

    /** The list doesn't exist, or no longer does, for example because its owner deleted it. */
    data object NotFound : ListDetailUiState

    data class Success(
        val list: SharedList,
        val tasks: List<Task>,
        val currentUserId: String,
    ) : ListDetailUiState
}