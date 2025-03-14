package com.dicoding.myanimelist

import DetailScreen
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dicoding.myanimelist.ui.theme.MyAnimeListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyAnimeListTheme {
                val navController = rememberNavController()

                NavHost(navController, startDestination = "home") {
                    composable("home") {
                        MyAnimeListApp(
                            navigateToAbout = { navController.navigate("about") },
                            navigateToDetail = { anime ->
                                navController.currentBackStackEntry?.savedStateHandle?.set("anime", anime)
                                navController.navigate("detail")
                            }
                        )
                    }
                    composable("detail") {
                        val anime = navController.previousBackStackEntry?.savedStateHandle?.get<Anime>("anime")
                        anime?.let {
                            DetailScreen(it, navigateBack = { navController.popBackStack() })
                        }
                    }
                    composable("about") {
                        AboutScreen()
                    }
                }

            }
        }
    }
}
