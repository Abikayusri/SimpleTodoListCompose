package abika.sinau.mytodoapp.dao

import abika.sinau.mytodoapp.model.TodoEntity
import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TodoDao {

    @Query("SELECT * FROM TodoEntity")
    fun getAllTodo(): LiveData<List<TodoEntity>>

    @Insert
    fun addTodo(todoDao: TodoEntity)

    @Query("DELETE FROM TodoEntity WHERE id=:id")
    fun deleteTodo(id: Int)
}