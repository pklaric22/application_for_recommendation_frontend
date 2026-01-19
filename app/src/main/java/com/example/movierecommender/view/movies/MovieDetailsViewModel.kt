package com.example.movierecommender.view.movies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movierecommender.model.MovieDetails
import com.example.movierecommender.network.RetrofitClient
import com.example.movierecommender.network.UserActionRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieDetailsViewModel : ViewModel() {

    private val _movie = MutableStateFlow<MovieDetails?>(null)
    val movie: StateFlow<MovieDetails?> = _movie

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _liked = MutableStateFlow(false)
    val liked: StateFlow<Boolean> = _liked

    private val _watched = MutableStateFlow(false)
    val watched: StateFlow<Boolean> = _watched

    fun loadMovieDetails(movieId: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null

                val result = RetrofitClient.api
                    .getMovieDetails(movieId)

                _movie.value = result

            } catch (e: Exception) {
                _error.value = "Failed to load movie details"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadUserActions(movieId: String, userId: String) {
        viewModelScope.launch {
            try {
                val likedResponse = RetrofitClient.api
                    .isMovieLiked(movieId, userId)

                val watchedResponse = RetrofitClient.api
                    .isMovieWatched(movieId, userId)

                _liked.value = likedResponse.liked
                _watched.value = watchedResponse.watched
            } catch (_: Exception) {
            }
        }
    }

    fun toggleLike(movieId: String, userId: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api
                    .toggleLike(movieId, UserActionRequest(userId))

                _liked.value = response.liked
            } catch (_: Exception) {
            }
        }
    }

    fun markWatched(movieId: String, userId: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api
                    .markWatched(movieId, UserActionRequest(userId))

                _watched.value = response.watched
            } catch (_: Exception) {
            }
        }
    }

}