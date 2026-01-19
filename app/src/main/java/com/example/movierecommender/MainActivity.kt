package com.example.movierecommender

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.movierecommender.navigation.Routes
import com.example.movierecommender.ui.theme.MovieRecommenderTheme
import com.example.movierecommender.view.login.LoginScreen
import com.example.movierecommender.view.login.LoginViewModel
import com.example.movierecommender.view.main.FriendsScreen
import com.example.movierecommender.view.main.MainScreen
import com.example.movierecommender.view.movies.MovieDetailsScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MovieRecommenderTheme {

                val navController = rememberNavController()
                val loginViewModel: LoginViewModel = viewModel()

                val loggedInUser by loginViewModel.loggedInUser.collectAsState()

                LaunchedEffect(loggedInUser) {
                    loggedInUser?.let { user ->
                        navController.navigate("${Routes.MAIN}/${user._id}") {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = Routes.LOGIN
                ) {
                    composable(Routes.LOGIN) {
                        LoginScreen(loginViewModel = loginViewModel)
                    }

                    composable(
                        route = "${Routes.MAIN}/{userId}",
                        arguments = listOf(
                            navArgument("userId") { type = NavType.StringType }
                        )
                    ) {
                        val user = loggedInUser
                        if (user != null) {
                            MainScreen(
                                navController = navController,
                                loggedInUser = user
                            )
                        }
                    }

                    composable(
                        route = "${Routes.MOVIE_DETAILS}/{movieId}",
                        arguments = listOf(
                            navArgument("movieId") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val movieId = backStackEntry.arguments?.getString("movieId")
                        val user = loggedInUser

                        if (movieId != null && user != null) {
                            MovieDetailsScreen(
                                loggedInUser = user,
                                movieId = movieId
                            )
                        }
                    }

                    composable(Routes.FRIENDS) {
                        FriendsScreen(loggedInUser = loggedInUser!!)
                    }


                }
            }
        }
        }
    }
        @Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MovieRecommenderTheme {
        Greeting("Android")
    }
}