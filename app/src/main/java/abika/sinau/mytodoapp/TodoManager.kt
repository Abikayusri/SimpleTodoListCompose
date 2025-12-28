package abika.sinau.mytodoapp

import abika.sinau.mytodoapp.model.TodoEntity
import java.sql.Date
import java.time.Instant

object TodoManager {
    private val todoEntityList = mutableListOf<TodoEntity>()

    fun getAllTodo(): List<TodoEntity> {
        return todoEntityList.toList()
    }

    fun addTodo(title: String) {
        todoEntityList.add(
            TodoEntity(
                id = System.currentTimeMillis().toInt(),
                title = title,
                createdAt = Date.from(Instant.now())
            )
        )
    }

    fun deleteTodo(id: Int) {
        todoEntityList.removeIf {
            it.id == id
        }
    }
}