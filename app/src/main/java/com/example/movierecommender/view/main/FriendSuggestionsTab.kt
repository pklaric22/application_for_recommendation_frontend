package com.example.movierecommender.view.friends

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movierecommender.model.User

@Composable
fun FriendSuggestionsTab(
    viewModel: FriendsViewModel,
    loggedInUser: User
) {
    val suggestions by viewModel.suggestions.collectAsState()

    if (suggestions.isEmpty()) {
        Text(
            text = "Nema novih prijedloga",
            modifier = Modifier.padding(16.dp)
        )
        return
    }

    LazyColumn {
        items(suggestions) { user ->
            ListItem(
                headlineContent = { Text(user.name) },
                supportingContent = { Text(user.country) },
                trailingContent = {
                    Button(
                        onClick = {
                            viewModel.follow(
                                userId = loggedInUser._id,
                                targetUserId = user._id
                            )
                        }
                    ) {
                        Text("Prati")
                    }
                }
            )
        }
    }
}
