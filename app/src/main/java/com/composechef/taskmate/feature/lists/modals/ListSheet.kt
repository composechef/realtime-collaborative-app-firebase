package com.composechef.taskmate.feature.lists.modals

import com.composechef.taskmate.core.model.Task

/** The sheets a list's screen can open. Only one is visible at a time. */
internal sealed interface ListSheet {
    data object Invite : ListSheet

    data object Members : ListSheet

    data class EditTask(val task: Task, val isNew: Boolean) : ListSheet
}