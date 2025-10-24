package com.example.todoapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.model.Todo
import com.example.todoapp.repository.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TodoViewModel(
    private val repo: TodoRepository = TodoRepository()
) : ViewModel() {

    private val _todos = MutableStateFlow<List<Todo>>(emptyList())
    val todos: StateFlow<List<Todo>> = _todos

    init {
        repo.listenTodos { list ->
            _todos.value = list
        }
    }

    fun add(title: String, plannedToBeDoneOn: String) {
        repo.addTodo(title, plannedToBeDoneOn)
    }

    fun delete(todo: Todo) {
        repo.deleteTodo(todo.id)
    }

    fun toggle(todo: Todo) {
        val updatedTodos = _todos.value.map {
            if (it.id == todo.id) it.copy(isDone = !it.isDone) else it
        }
        _todos.value = updatedTodos

        val updatedTodo = updatedTodos.find { it.id == todo.id }
        if (updatedTodo != null) {
            repo.updateTodo(updatedTodo.id, updatedTodo.isDone)
        }
    }


}


