package com.composechef.taskmate.feature.lists.join

import com.composechef.taskmate.core.model.ListInvite

sealed interface JoinListUiState {
    data object Idle : JoinListUiState

    data object Searching : JoinListUiState

    data object NotFound : JoinListUiState

    /** The code matches a list. [isJoining] becomes `true` while the user is joining it. */
    data class Found(val invite: ListInvite, val isJoining: Boolean = false) : JoinListUiState

    data class Joined(val listId: String) : JoinListUiState
}