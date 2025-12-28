package abika.sinau.mytodoapp

import abika.sinau.mytodoapp.model.TodoEntity
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.time.Instant
import java.util.Date

class TodoViewModel : ViewModel() {

    val todoDao = MainApplication.todoDatabase.getTodoDao()

//    private var _todoList = MutableLiveData<List<TodoEntity>>()
//    val todoList: LiveData<List<TodoEntity>> = _todoList

    val todoList: LiveData<List<TodoEntity>> = todoDao.getAllTodo()

    fun addTodo(title: String) {
        viewModelScope.launch(Dispatchers.IO) {
            todoDao.addTodo(
                TodoEntity(
                    title = title,
                    createdAt = Date.from(Instant.now()),
                )
            )
        }
    }

    fun deleteTodo(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            todoDao.deleteTodo(id)
        }
    }
}