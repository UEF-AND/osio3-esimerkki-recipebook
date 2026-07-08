package com.example.recipebook.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.recipebook.data.Recipe
import com.example.recipebook.data.RecipeDao

/**
 * Yksittäisen reseptin tiedot. Haetaan resepti tietokannasta id:n perusteella.
 * (Dia: "Navigointi" – tänne siirrytään listasta.)
 */
@Composable
fun RecipeDetailScreen(
    recipeId: Int,
    dao: RecipeDao
) {
    var recipe by remember { mutableStateOf<Recipe?>(null) }

    LaunchedEffect(recipeId) {
        recipe = dao.getRecipeById(recipeId)
    }

    recipe?.let { r ->
        Column(Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(r.imageId),
                contentDescription = r.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            Text(r.name, style = MaterialTheme.typography.headlineSmall)
            Text("Valmistusaika: ${r.timeRequired} min")
            Text(r.mainText, Modifier.padding(top = 8.dp))
        }
    }
}
