package com.example.movierecommender.view.popular

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movierecommender.model.Movie
import com.example.movierecommender.model.PopularMovie
import com.example.movierecommender.view.components.MovieTableHeader
import com.example.movierecommender.view.components.MovieTableRow
import com.example.movierecommender.view.components.PopularTableHeader
import com.example.movierecommender.view.components.PopularTableRow

@Composable
fun PopularList(movies: List<PopularMovie>) {

    PopularTableHeader()

    LazyColumn {
        itemsIndexed(movies) { index, movie ->
            PopularTableRow(
                index = index + 1,
                title = movie.title,
                views = movie.views,
            )
        }
    }
}


