package abika.sinau.mytodoapp

import java.sql.Date
import java.time.Instant

object TodoManager {
    private val todoList = mutableListOf<Todo>()

    fun getAllTodo(): List<Todo> {
        return todoList.toList()
    }

    fun addTodo(title: String) {
        todoList.add(
            Todo(
                id = System.currentTimeMillis().toInt(),
                title = title,
                createdAt = Date.from(Instant.now())
            )
        )
    }

    fun deleteTodo(id: Int) {
        todoList.removeIf {
            it.id == id
        }
    }
}