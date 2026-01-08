package com.example.smarttodo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var taskViewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 1️⃣ RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.taskRecyclerView)
        val adapter = TaskAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 2️⃣ ViewModel
        taskViewModel = ViewModelProvider(this)[TaskViewModel::class.java]

        // 3️⃣ Observe data
        taskViewModel.allTasks.observe(this) { tasks ->
            adapter.submitList(tasks)
        }
    }
}
