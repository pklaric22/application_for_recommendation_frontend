package com.example.movierecommender.view.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.movierecommender.model.User
import com.example.movierecommender.view.friends.FriendSuggestionsTab
import com.example.movierecommender.view.friends.FriendsViewModel

@Composable
fun FriendsScreen(
    loggedInUser: User,
    viewModel: FriendsViewModel = viewModel()
) {
    var selectedTab by remember { mutableStateOf(0) }

    LaunchedEffect(loggedInUser._id) {
        viewModel.loadFriends(loggedInUser._id)
        viewModel.loadSuggestions(loggedInUser._id)
    }

    Column {

        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Prijatelji") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Novi prijatelji") }
            )
        }

        when (selectedTab) {
            0 -> FriendsListTab(
                viewModel = viewModel,
                loggedInUser = loggedInUser
            )

            1 -> FriendSuggestionsTab(
                viewModel = viewModel,
                loggedInUser = loggedInUser
            )
        }
    }
}

@Composable
fun FriendsListTab(
    viewModel: FriendsViewModel,
    loggedInUser: User
) {
    val friends by viewModel.friends.collectAsState()

    LazyColumn {
        items(friends) { friend ->
            ListItem(
                headlineContent = { Text(friend.name) },
                supportingContent = { Text(friend.country) },
                trailingContent = {
                    TextButton(
                        onClick = {
                            viewModel.unfollow(
                                userId = loggedInUser._id,
                                targetUserId = friend._id

                            )
                        }
                    ) {
                        Text("Ukloni")
                    }
                }
            )
        }
    }
}
