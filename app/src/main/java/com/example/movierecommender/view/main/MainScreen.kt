package com.example.movierecommender.view.main

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.movierecommender.model.User
import com.example.movierecommender.navigation.Routes
import com.example.movierecommender.view.movies.MovieListScreen
import com.example.movierecommender.view.popular.PopularTabScreen
import com.example.movierecommender.view.recommendations.RecommendationsTabScreen

@Composable
fun MainScreen(
    navController: NavController,
    loggedInUser: User
) {
    var selectedTab by remember { mutableStateOf(MainTab.MOVIES) }

    Scaffold(
        topBar = {
            HeaderSection(
                user = loggedInUser,
                onFriendsClick = {
                    navController.navigate(Routes.FRIENDS)
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            TabRow(selectedTabIndex = selectedTab.ordinal) {
                MainTab.values().forEachIndexed { index, tab ->
                    Tab(
                        selected = selectedTab.ordinal == index,
                        onClick = { selectedTab = tab },
                        text = { Text(tab.title) }
                    )
                }
            }

            when (selectedTab) {
                MainTab.MOVIES ->
                    MovieListScreen(
                        navController = navController,
                        loggedInUser = loggedInUser
                    )

                MainTab.POPULAR ->
                    PopularTabScreen(
                        userCountry = loggedInUser.country
                    )

                MainTab.RECOMMENDATIONS ->
                    RecommendationsTabScreen(
                        navController = navController,
                        loggedInUser = loggedInUser
                    )
            }
        }
    }
}

@Composable
private fun HeaderSection(
    user: User,
    onFriendsClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column {
            Text(
                text = "Pozdrav ${user.name}",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = user.country,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        IconButton(onClick = onFriendsClick) {
            Icon(
                imageVector = Icons.Outlined.People,
                contentDescription = "Prijatelji"
            )
        }
    }
}
