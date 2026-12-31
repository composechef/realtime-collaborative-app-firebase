package com.composechef.taskmate.feature.lists

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ListsRoute(onOpenList: (listId: String) -> Unit, viewModel: ListsViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ListsScreen(
        uiState = uiState,
        onOpenList = onOpenList,
        onCreateList = viewModel::createList,
        onJoinList = {},
    )
}
