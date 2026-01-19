package com.example.movierecommender.view.popular

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.movierecommender.view.components.MovieTableRow

@Composable
fun PopularGlobalScreen(
    viewModel: PopularViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.loadGlobal()
    }

    val movies by viewModel.movies.collectAsState()

    PopularList(movies)
}
