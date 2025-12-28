package abika.sinau.mytodoapp

import abika.sinau.mytodoapp.dao.TodoDao
import abika.sinau.mytodoapp.model.TodoEntity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant
import java.util.Date

class TodoViewModel(private val todoDao: TodoDao) : ViewModel() {

    private val _state = MutableStateFlow(TodoState())
    val state: StateFlow<TodoState> = _state.asStateFlow()

    init {
        handleIntent(TodoIntent.LoadTodos)
    }

    fun handleIntent(intent: TodoIntent) {
        when (intent) {
            is TodoIntent.LoadTodos -> loadTodos()
            is TodoIntent.AddTodo -> addTodo(intent.title)
            is TodoIntent.DeleteTodo -> deleteTodo(intent.id)
        }
    }

    private fun loadTodos() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            todoDao.getAllTodo().collect { todos ->
                _state.update { it.copy(todoList = todos, isLoading = false) }
            }
        }
    }

    private fun addTodo(title: String) {
        viewModelScope.launch {
            todoDao.addTodo(
                TodoEntity(
                    title = title,
                    createdAt = Date.from(Instant.now()),
                )
            )
        }
    }

    private fun deleteTodo(id: Int) {
        viewModelScope.launch {
            todoDao.deleteTodo(id)
        }
    }
}
