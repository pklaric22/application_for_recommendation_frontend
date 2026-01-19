package com.example.movierecommender.view.recommendations

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movierecommender.model.Movie
import com.example.movierecommender.model.User
import com.example.movierecommender.navigation.Routes
import com.example.movierecommender.view.movies.MovieListItem
import kotlinx.coroutines.flow.StateFlow

@Composable
fun RecommendationsTabScreen(
    navController: NavController,
    loggedInUser: User,
    viewModel: RecommendationsViewModel = viewModel()
) {
    var selectedTab by remember { mutableStateOf(0) }

    LaunchedEffect(loggedInUser._id) {
        viewModel.loadContentBased(loggedInUser._id)
        viewModel.loadFriendsBased(loggedInUser._id)
    }

    Column(modifier = Modifier.fillMaxSize()) {

        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Za tebe") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Od prijatelja") }
            )
        }

        when (selectedTab) {
            0 -> RecommendationsMovieList(
                moviesFlow = viewModel.contentBased,
                navController = navController
            )

            1 -> RecommendationsMovieList(
                moviesFlow = viewModel.friendsBased,
                navController = navController
            )
        }
    }
}

@Composable
private fun RecommendationsMovieList(
    moviesFlow: StateFlow<List<Movie>>,
    navController: NavController
) {
    val movies by moviesFlow.collectAsState()

    LazyColumn {
        items(movies) { movie ->
            MovieListItem(
                movie = movie,
                onClick = {
                    navController.navigate(
                        "${Routes.MOVIE_DETAILS}/${movie.movieId}"
                    )
                }
            )
        }
    }
}
