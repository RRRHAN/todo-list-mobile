package com.example.todoapp.repository

import android.util.Log
import com.example.todoapp.model.Todo
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class TodoRepository {
    private val db = FirebaseFirestore.getInstance()
    private val todosRef = db.collection("todos")

    fun addTodo(title: String, plannedToBeDoneOn: String) {
        val todo = mapOf(
            "title" to title,
            "isDone" to false,
            "plannedToBeDoneOn" to plannedToBeDoneOn
        )
        todosRef.add(todo)
    }

    fun updateTodo(id: String, done: Boolean) {
        todosRef.document(id).update("isDone", done)
    }

    fun deleteTodo(id: String) {
        todosRef.document(id).delete()
    }

    fun listenTodos(onUpdate: (List<Todo>) -> Unit) {
        todosRef.orderBy("plannedToBeDoneOn")
            .addSnapshotListener { snapshot, _ ->
                val list = snapshot?.documents?.mapNotNull { doc ->
                    val todo = doc.toObject(Todo::class.java)?.copy(id = doc.id)
                    todo?.copy(isDone = doc.getBoolean("isDone") ?: false)
                } ?: emptyList()
                onUpdate(list)
            }
    }

}
