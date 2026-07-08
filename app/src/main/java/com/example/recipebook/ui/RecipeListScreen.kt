package com.example.recipebook.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.recipebook.data.Recipe
import com.example.recipebook.data.RecipeDao

/**
 * Ylin listanäkymä: kerää reseptit tietokannasta Flow-virtana ja muuttaa ne tilaksi.
 * (Dia: "Flow -> tila: collectAsState()")
 */
@Composable
fun RecipeListScreen(
    dao: RecipeDao,
    onRecipeClick: (Int) -> Unit
) {
    // Flow muutetaan Compose-tilaksi
    val recipes by dao
        .getAllRecipes()
        .collectAsState(
            initial = emptyList()
        )

    RecipeList(recipes, onRecipeClick)
}

/** Piirtää reseptit listana. (Dia: "Lista: LazyColumn") */
@Composable
fun RecipeList(
    recipes: List<Recipe>,
    onRecipeClick: (Int) -> Unit
) {
    LazyColumn {
        items(recipes) { recipe ->
            RecipeListItem(recipe) {
                onRecipeClick(recipe.recipeId)
            }
        }
    }
}

/** Yksi rivi listassa. (Dia: "Yksi rivi: RecipeListItem" ja "Rivin klikkaus") */
@Composable
fun RecipeListItem(
    recipe: Recipe,
    onClick: () -> Unit
) {
    Card(
        Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() }
    ) {
        Row(Modifier.padding(12.dp)) {
            RecipeImage(recipe.imageId)
            Spacer(Modifier.width(12.dp))
            Column {
                Text(recipe.name)
                Text("${recipe.timeRequired} min")
            }
        }
    }
}

/** Reseptin kuva resursseista. */
@Composable
fun RecipeImage(imageId: Int) {
    Image(
        painter = painterResource(imageId),
        contentDescription = null,
        modifier = Modifier.size(56.dp)
    )
}
