package com.example.movierecommender.view.friends

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movierecommender.model.FollowRequest
import com.example.movierecommender.model.User
import com.example.movierecommender.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FriendsViewModel : ViewModel() {

    private val api = RetrofitClient.api

    private val _friends = MutableStateFlow<List<User>>(emptyList())
    val friends: StateFlow<List<User>> = _friends

    private val _suggestions = MutableStateFlow<List<User>>(emptyList())
    val suggestions: StateFlow<List<User>> = _suggestions

    fun loadFriends(userId: String) {
        viewModelScope.launch {
            try {
                _friends.value = api.getFriends(userId)
            } catch (e: Exception) {
                _friends.value = emptyList()
            }
        }
    }

    fun loadSuggestions(userId: String) {
        viewModelScope.launch {
            try {
                _suggestions.value = api.getFriendSuggestions(userId)
            } catch (e: Exception) {
                _suggestions.value = emptyList()
            }
        }
    }

    fun follow(userId: String, targetUserId: String) {
        viewModelScope.launch {
            try {
                api.followUser(
                    FollowRequest(
                        userId = userId,
                        targetUserId = targetUserId
                    )
                )
                loadFriends(userId)
                loadSuggestions(userId)
            } catch (_: Exception) {
            }
        }
    }

    fun unfollow(userId: String, targetUserId: String) {
        viewModelScope.launch {
            try {
                api.unfollowUser(
                    FollowRequest(
                        userId = userId,
                        targetUserId = targetUserId
                    )
                )
                loadFriends(userId)
                loadSuggestions(userId)
            } catch (_: Exception) {
            }
        }
    }
}
