package abika.sinau.mytodoapp

import abika.sinau.mytodoapp.model.TodoEntity

data class TodoState(
    val todoList: List<TodoEntity> = emptyList(),
    val isLoading: Boolean = false
)

sealed class TodoIntent {
    data class AddTodo(val title: String) : TodoIntent()
    data class DeleteTodo(val id: Int) : TodoIntent()
    object LoadTodos : TodoIntent()
}
