package co.edu.uan.todoapp916.ui.dashboard

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import co.edu.uan.todoapp916.db.Task
import co.edu.uan.todoapp916.db.TodoDatabase
import kotlinx.coroutines.launch

class DashboardViewModel(val app: Application) : AndroidViewModel(app) {

    private val _text = MutableLiveData<String>().apply {
        value = "This is dashboard Fragment"
    }
    val text: LiveData<String> = _text

    fun getAllTasksFromDb()  {
        val db: TodoDatabase = Room.databaseBuilder(
            app,
            TodoDatabase::class.java, "dbtasks"
        ).build()
        viewModelScope.launch {
            val tasks = db.getTaskDao().getAll()
            Log.d("ROOMDATA",tasks.toString())

        }


    }

    fun createTaskInDb() {
        val db: TodoDatabase = Room.databaseBuilder(
            app,
            TodoDatabase::class.java, "dbtasks"
        ).build()
        viewModelScope.launch {
            val t = Task("Task 1", "Description 1")
            db.getTaskDao().createTask(t)
        }

    }
}