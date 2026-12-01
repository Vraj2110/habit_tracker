package com.example.habit_tracker.presentation.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "appdatabase")
data class User(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val email: String,
    val passwordHash: String
)