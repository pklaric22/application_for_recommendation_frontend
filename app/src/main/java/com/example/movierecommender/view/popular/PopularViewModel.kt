package com.example.movierecommender.view.popular

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movierecommender.model.PopularMovie
import com.example.movierecommender.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PopularViewModel : ViewModel() {

    private val _movies = MutableStateFlow<List<PopularMovie>>(emptyList())
    val movies: StateFlow<List<PopularMovie>> = _movies

    fun loadGlobal() {
        viewModelScope.launch {
            _movies.value = RetrofitClient.api.getPopularGlobal()
        }
    }

    fun loadByCountry(country: String) {
        viewModelScope.launch {
            _movies.value = RetrofitClient.api.getPopularByCountry(country)
        }
    }
}
