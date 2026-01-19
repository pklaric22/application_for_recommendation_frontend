package com.example.movierecommender.network

import com.example.movierecommender.model.FollowRequest
import com.example.movierecommender.model.Movie
import com.example.movierecommender.model.MovieDetails
import com.example.movierecommender.model.PopularMovie
import com.example.movierecommender.model.RecommendationsResponse
import com.example.movierecommender.model.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

data class UserActionRequest(
    val userId: String
)

data class FollowRequest(
    val userId: String,
    val targetUserId: String
)

data class LikeResponse(
    val liked: Boolean
)

data class WatchedResponse(
    val watched: Boolean
)

interface ApiService {

    @GET("movies/full")
        suspend fun getMovies(): List<Movie>

    @GET("users")
        suspend fun getUsers(): List<User>

    @GET("movies/popular")
    suspend fun getPopularGlobal(): List<PopularMovie>

    @GET("movies/popular/country/{country}")
    suspend fun getPopularByCountry(
        @Path("country") country: String
    ): List<PopularMovie>

    @GET("recommendations/{userId}")
    suspend fun getRecommendations(
        @Path("userId") userId: String
    ): RecommendationsResponse

    @GET("movies/genre/{genre_name}")
    suspend fun getMoviesByGenre(
        @Path("genre_name") genre: String
    ): List<Movie>


    @GET("movies/details/{movieId}")
    suspend fun getMovieDetails(
        @Path("movieId") movieId: String
    ): MovieDetails


    @GET("movies/{movieId}/like/{userId}")
    suspend fun isMovieLiked(
        @Path("movieId") movieId: String,
        @Path("userId") userId: String
    ): LikeResponse

    @POST("movies/{movieId}/like")
    suspend fun toggleLike(
        @Path("movieId") movieId: String,
        @Body body: UserActionRequest
    ): LikeResponse

    @GET("movies/{movieId}/watched/{userId}")
    suspend fun isMovieWatched(
        @Path("movieId") movieId: String,
        @Path("userId") userId: String
    ): WatchedResponse

    @POST("movies/{movieId}/watched")
    suspend fun markWatched(
        @Path("movieId") movieId: String,
        @Body body: UserActionRequest
    ): WatchedResponse

    @GET("friends/{userId}")
    suspend fun getFriends(
        @Path("userId") userId: String
    ): List<User>

    @GET("friends/suggestions/{userId}")
    suspend fun getFriendSuggestions(
        @Path("userId") userId: String
    ): List<User>

    @POST("friends/follow")
    suspend fun followUser(
        @Body body: FollowRequest
    )

    @POST("friends/unfollow")
    suspend fun unfollowUser(
        @Body body: FollowRequest
    )

    @GET("recommendations/friends/liked/{userId}")
    suspend fun getFriendsRecommendations(
        @Path("userId") userId: String
    ): RecommendationsResponse


}