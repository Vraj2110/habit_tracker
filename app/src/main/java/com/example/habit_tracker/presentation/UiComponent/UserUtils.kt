package com.example.habit_tracker.presentation.UiComponent

fun getUserInitials(name: String?): String {
    if (name.isNullOrBlank()) return "VD"
    val trimmed = name.trim()
    val parts = trimmed.split("\\s+".toRegex())
    return if (parts.size >= 2) {
        "${parts[0].first().uppercaseChar()}${parts[1].first().uppercaseChar()}"
    } else if (trimmed.length >= 2) {
        trimmed.take(2).uppercase()
    } else {
        trimmed.uppercase()
    }
}
