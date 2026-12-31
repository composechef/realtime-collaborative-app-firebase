package com.composechef.taskmate.feature.tasks

import com.composechef.taskmate.core.model.SharedList
import com.composechef.taskmate.core.model.Task

/** A task assigned to the user, along with the list it belongs to. */
data class AssignedTask(val task: Task, val list: SharedList)
