package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.AppDatabase
import com.example.data.GradeHistoryRepository
import com.example.ui.GradeAppUi
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.GradeViewModel
import com.example.viewmodel.GradeViewModelFactory

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    // Setup Room Database, DAO and Repository
    val database = AppDatabase.getDatabase(applicationContext)
    val dao = database.gradeHistoryDao()
    val repository = GradeHistoryRepository(dao)
    val factory = GradeViewModelFactory(repository)

    // Launch ViewModel
    val viewModel = ViewModelProvider(this, factory)[GradeViewModel::class.java]

    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        GradeAppUi(viewModel = viewModel)
      }
    }
  }
}
