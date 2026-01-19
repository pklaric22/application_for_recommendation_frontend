package com.example.movierecommender.view.recommendations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movierecommender.model.Movie
import com.example.movierecommender.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RecommendationsViewModel : ViewModel() {

    private val api = RetrofitClient.api

    private val _contentBased = MutableStateFlow<List<Movie>>(emptyList())
    val contentBased: StateFlow<List<Movie>> = _contentBased

    private val _friendsBased = MutableStateFlow<List<Movie>>(emptyList())
    val friendsBased: StateFlow<List<Movie>> = _friendsBased

    fun loadContentBased(userId: String) {
        viewModelScope.launch {
            try {
                val response = api.getRecommendations(userId)
                _contentBased.value = response.recommendations
            } catch (e: Exception) {
                _contentBased.value = emptyList()
            }
        }
    }

    fun loadFriendsBased(userId: String) {
        viewModelScope.launch {
            try {
                val response = api.getFriendsRecommendations(userId)
                _friendsBased.value = response.recommendations
            } catch (e: Exception) {
                _friendsBased.value = emptyList()
            }
        }
    }
}
