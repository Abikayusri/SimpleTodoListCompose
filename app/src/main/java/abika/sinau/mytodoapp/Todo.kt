package abika.sinau.mytodoapp

import java.time.Instant
import java.util.Date

data class Todo(
    var id: Int,
    var title: String,
    var createdAt: Date
)


fun getFakeTodoList(): List<Todo> {
    return listOf(
        Todo(1, "First Todo", Date.from(Instant.now())),
        Todo(2, "Second Todo", Date.from(Instant.now())),
        Todo(3, "Third Todo", Date.from(Instant.now())),
        Todo(4, "Fourth Todo", Date.from(Instant.now())),
        Todo(5, "Fifth Todo", Date.from(Instant.now())),
    )
}