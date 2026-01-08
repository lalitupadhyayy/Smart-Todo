package com.example.smarttodo

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TaskViewModel (application: Application): AndroidViewModel(application) {
    private val repository: TaskRepository
    val allTasks:LiveData<List<Task>>

    init {
        val dao = TaskDatabase
            .getDatabase(application)
            .taskdao()

        repository = TaskRepository(dao)
        allTasks = repository.allTasks
    }
    fun insert(task: Task) = viewModelScope.launch {
        repository.insertTask(task)
    }

//    fun delete(task: Task) = viewModelScope.launch {
//        repository.deleteTask(task)
//    }
}