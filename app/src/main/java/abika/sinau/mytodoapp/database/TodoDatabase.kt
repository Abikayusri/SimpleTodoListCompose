package abika.sinau.mytodoapp.database

import abika.sinau.mytodoapp.dao.TodoDao
import abika.sinau.mytodoapp.model.Converters
import abika.sinau.mytodoapp.model.TodoEntity
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [TodoEntity::class], version = 1)
@TypeConverters(Converters::class)
abstract class TodoDatabase : RoomDatabase() {

    companion object {
        const val NAME = "todo_db"
    }

    abstract fun getTodoDao(): TodoDao
}
