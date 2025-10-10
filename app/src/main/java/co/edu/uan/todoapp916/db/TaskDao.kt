package co.edu.uan.todoapp916.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TaskDao {
    //CRUD
    @Insert
    suspend fun createTask(t: Task)

    @Query("SELECT * FROM tasks")
    suspend fun getAll() : List<Task>

    @Query("SELECT * FROM tasks WHERE uid = :id")
    suspend fun getTaskById(id: Int) : Task
}