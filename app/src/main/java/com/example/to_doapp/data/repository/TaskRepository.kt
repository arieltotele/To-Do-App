package com.example.to_doapp.data.repository

import androidx.lifecycle.LiveData
import com.example.to_doapp.data.local.dao.TaskDAO
import com.example.to_doapp.data.local.entities.Task

class TaskRepository(private val taskDao: TaskDAO) {

    val allTask: LiveData<List<Task>> = taskDao.getAllTasks()

    suspend fun insertTask(task: Task) {
        taskDao.inserTask(task)
    }

    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
    }

    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }

}