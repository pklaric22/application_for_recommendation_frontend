package com.example.movierecommender.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movierecommender.model.Movie

@Composable
fun MovieTableHeader(
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.width(40.dp)) // krug s brojem

        Text(
            text = "Film",
            modifier = Modifier.weight(3f),
            color = Color.Gray
        )

        Text(
            text = "Žanr",
            modifier = Modifier.weight(2f),
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Godina",
            modifier = Modifier.weight(1.5f),
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Tip",
            modifier = Modifier.weight(1.5f),
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}



@Composable
fun MovieIndexCircle(index: Int, selected: Boolean) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(
                if (selected) Color(0xFFDCEBFF) else Color(0xFFF2F0E6)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = index.toString(),
            fontSize = 14.sp
        )
    }
}

@Composable
fun MovieTableRow(
    index: Int,
    movie: Movie,
    selected: Boolean = false,
    views: Int? = null,
    onClick: (Movie) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(movie) }
            .background(
                if (selected) Color(0xFFEAF2FF) else Color.Transparent
            )
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        MovieIndexCircle(index, selected)

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = movie.title,
            modifier = Modifier.weight(3f)
        )

        Text(
            text = movie.genres.joinToString { it.name },
            modifier = Modifier.weight(2f),
            textAlign = TextAlign.Center
        )

        Text(
            text = movie.releaseYear.toString(),
            modifier = Modifier.weight(1.5f),
            textAlign = TextAlign.Center
        )

        Text(
            text = movie.type,
            modifier = Modifier.weight(1.5f),
            textAlign = TextAlign.Center
        )
        }
    }

@Composable
fun PopularTableHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.width(40.dp))

        Text(
            text = "Film",
            modifier = Modifier.weight(5f),
            color = Color.Gray
        )

        Text(
            text = "Pregledi",
            modifier = Modifier.weight(2f),
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun PopularTableRow(
    index: Int,
    title: String,
    views: Int,
    selected: Boolean = false,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (selected) Color(0xFFEAF2FF) else Color.Transparent
            )
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        MovieIndexCircle(index, selected)

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = title,
            modifier = Modifier.weight(5f)
        )

        Text(
            text = views.toString(),
            modifier = Modifier.weight(2f),
            textAlign = TextAlign.Center
        )
    }
}







