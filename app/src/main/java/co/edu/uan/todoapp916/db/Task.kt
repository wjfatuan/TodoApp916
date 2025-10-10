package co.edu.uan.todoapp916.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    val name: String,
    val description: String,
    @PrimaryKey(autoGenerate = true) val uid:Int=0

) {
}