package com.composechef.taskmate.feature.lists

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.composechef.taskmate.core.coroutines.launchWrite
import com.composechef.taskmate.data.AuthRepository
import com.composechef.taskmate.data.ListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ListsViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val listRepository: ListRepository,
) : ViewModel() {

    val uiState: StateFlow<ListsUiState> = authRepository.currentUser
        .filterNotNull()
        .flatMapLatest { user -> listRepository.observeLists(user.id) }
        .map { lists -> ListsUiState.Success(lists) }
        .catch { error ->
            Log.w("TaskMate", "Couldn't listen to lists", error)
            emit(ListsUiState.Success(emptyList()))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ListsUiState.Loading,
        )

    fun createList(name: String, description: String, color: Int) = launchWrite {
        val owner = authRepository.currentUser.first() ?: return@launchWrite
        listRepository.createList(owner, name, description, color)
    }
}
