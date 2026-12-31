package com.composechef.taskmate.core.model

/** What someone sees of a list before joining it. */
data class ListInvite(
    val code: String,
    val listId: String,
    val name: String,
    val color: Int,
) {
    companion object {
        /** Number of characters in an invitation code. */
        const val CODE_LENGTH = 6
    }
}
