package com.example.recipebook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recipebook.data.RecipeDatabase
import com.example.recipebook.ui.RecipeDetailScreen
import com.example.recipebook.ui.RecipeListScreen
import com.example.recipebook.ui.theme.RecipeBookTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = RecipeDatabase.getDatabase(applicationContext)

        setContent {
            RecipeBookTheme {
                val navController = rememberNavController()
                val dao = database.recipeDao()

                NavHost(navController, startDestination = "list") {
                    composable("list") {
                        RecipeListScreen(dao) { recipeId ->
                            navController.navigate("details/$recipeId")
                        }
                    }
                    composable("details/{recipeId}") { entry ->
                        val id = entry.arguments
                            ?.getString("recipeId")
                            ?.toInt() ?: 0
                        RecipeDetailScreen(id, dao)
                    }
                }
            }
        }
    }
}
