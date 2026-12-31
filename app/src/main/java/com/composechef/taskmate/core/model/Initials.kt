package com.composechef.taskmate.core.model

/** The initials of a name, for example "Yves Kalume" gives "YK". */
fun initialsOf(name: String): String = name.trim()
    .split(Regex("\\s+"))
    .filter(String::isNotEmpty)
    .take(2)
    .joinToString(separator = "") { it.first().uppercase() }
