package com.example.movierecommender.view.movies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movierecommender.model.Movie
import com.example.movierecommender.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {

    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    fun loadMovies(genre: String? = "Svi") {
        viewModelScope.launch {
            try {
                _movies.value =
                    if (genre == null || genre == "Svi") {
                        RetrofitClient.api.getMovies()
                    } else {
                        RetrofitClient.api.getMoviesByGenre(genre)
                    }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
