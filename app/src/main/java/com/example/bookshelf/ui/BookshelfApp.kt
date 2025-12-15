package com.example.bookshelf.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.data.DefaultBooksRepository
import com.example.bookshelf.ui.screens.BooksViewModel
import com.example.bookshelf.ui.screens.HomeScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookshelfApp() {
    val booksViewModel: BooksViewModel = viewModel(factory = BooksViewModel.Factory)
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Bookshelf", style = MaterialTheme.typography.headlineMedium) }
            )
        }
    ) {
        HomeScreen(
            booksUiState = booksViewModel.booksUiState,
            retryAction = { booksViewModel.getBooks() },
            contentPadding = it
        )
    }
}
