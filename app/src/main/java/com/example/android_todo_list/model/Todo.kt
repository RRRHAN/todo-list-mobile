package com.example.todoapp.model

data class Todo(
    val id: String = "",
    val title: String = "",
    val isDone: Boolean = false,
    val plannedToBeDoneOn: String = ""
)
