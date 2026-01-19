package com.example.movierecommender.model

import com.google.gson.annotations.SerializedName

data class Genre(
    val name: String
)

data class Movie(
    @SerializedName("_id")
    val movieId: String,
    val title: String,
    val releaseYear: Int,
    val description: String,
    val averageRating: Double,
    val genres: List<Genre>,
    val type: String
)

data class User(
    val _id: String,
    val name: String,
    val country: String
)

data class PopularMovie(
    val movieId: String,
    val title: String,
    val views: Int
)

data class RecommendationsResponse(
    val userId: String,
    val recommendations: List<Movie>
)

data class MovieDetails(
    val movieId: String,
    val title: String,
    val description: String,
    val type: String,
    val releaseYear: Int,
    val averageRating: Double,
    val genres: List<Genre>,
    val views: Int
)

data class FollowRequest(
    val userId: String,
    val targetUserId: String
)
