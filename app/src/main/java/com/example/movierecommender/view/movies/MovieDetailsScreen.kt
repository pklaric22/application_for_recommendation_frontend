package com.example.movierecommender.view.movies

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.movierecommender.model.User

@Composable
fun MovieDetailsScreen(
    movieId: String,
    loggedInUser: User,
    viewModel: MovieDetailsViewModel = viewModel()
) {
    val movie by viewModel.movie.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val liked by viewModel.liked.collectAsState()
    val watched by viewModel.watched.collectAsState()

    LaunchedEffect(movieId) {
        viewModel.loadMovieDetails(movieId)
        viewModel.loadUserActions(movieId, loggedInUser._id)
    }

    when {
        isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        error != null -> {
            Text(
                text = error ?: "Error",
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.error
            )
        }

        movie != null -> {
            val m = movie!!

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                /* TITLE */
                Text(
                    text = m.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                /* META INFO */
                Text(
                    text = "${m.releaseYear} • ${m.type} • Rating ${m.averageRating} • ${m.views} views",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                /* GENRES */
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(m.genres) { genre ->
                        AssistChip(
                            onClick = {},
                            label = { Text(genre.name) }
                        )
                    }
                }

                /* DESCRIPTION */
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Text(
                        text = m.description,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                /* ACTIONS */
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Button(
                        modifier = Modifier.weight(1f),
                        onClick = {
                            viewModel.toggleLike(movieId, loggedInUser._id)
                        }
                    ) {
                        Text(if (liked) "Unlike" else "Like")
                    }

                    Button(
                        modifier = Modifier.weight(1f),
                        onClick = {
                            viewModel.markWatched(movieId, loggedInUser._id)
                        },
                        enabled = !watched,
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (watched)
                                    MaterialTheme.colorScheme.surfaceVariant
                                else
                                    MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(if (watched) "Watched" else "Mark as watched")
                    }
                }
            }
        }
    }
}
