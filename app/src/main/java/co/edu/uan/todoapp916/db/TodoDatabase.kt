package co.edu.uan.todoapp916.db

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(entities = [Task::class], version = 1)
abstract class TodoDatabase: RoomDatabase() {

    abstract fun getTaskDao() : TaskDao
}