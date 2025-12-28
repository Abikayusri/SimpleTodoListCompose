package abika.sinau.mytodoapp.dao

import abika.sinau.mytodoapp.model.TodoEntity
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {

    @Query("SELECT * FROM TodoEntity ORDER BY createdAt DESC")
    fun getAllTodo(): Flow<List<TodoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addTodo(todo: TodoEntity)

    @Query("DELETE FROM TodoEntity WHERE id=:id")
    suspend fun deleteTodo(id: Int)
}
