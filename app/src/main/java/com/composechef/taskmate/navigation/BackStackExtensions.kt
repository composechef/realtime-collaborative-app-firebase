package com.composechef.taskmate.navigation

import androidx.navigation3.runtime.NavKey

/** Replaces the screen on top of the stack, for example to go from sign-in to sign-up. */
fun MutableList<NavKey>.replaceLast(key: NavKey) {
    removeLastOrNull()
    add(key)
}

/** Replaces the whole stack with the [key] tab. */
fun MutableList<NavKey>.switchTab(key: NavKey) {
    clear()
    add(key)
}
