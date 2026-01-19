package com.example.movierecommender.view.popular

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movierecommender.view.components.MovieTableHeader

@Composable
fun PopularTabScreen(
    userCountry: String
) {
    var selectedTab by remember { mutableStateOf(0) }

    val tabs = listOf("GLOBALNO", "MOJA DRŽAVA")

    Column(modifier = Modifier.fillMaxSize()) {

        TabRow(
            selectedTabIndex = selectedTab
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when (selectedTab) {
            0 -> PopularGlobalScreen()
            1 -> PopularCountryScreen(country = userCountry)
        }
    }
}

