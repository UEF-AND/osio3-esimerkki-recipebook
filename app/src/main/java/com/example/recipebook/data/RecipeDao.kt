package com.example.recipebook.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object: metodit, joilla reseptitaulukkoa käsitellään.
 * Room toteuttaa metodien sisällön puolestamme.
 * (Diasarja: "Listat & LazyColumn" – Flow-virta näkyy dialla collectAsState().)
 */
@Dao
interface RecipeDao {

    @Query("SELECT * FROM Recipe")
    fun getAllRecipes(): Flow<List<Recipe>>

    @Query("SELECT * FROM Recipe WHERE recipeId = :id")
    suspend fun getRecipeById(id: Int): Recipe?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(recipe: Recipe)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(recipes: List<Recipe>)

    @Query("DELETE FROM Recipe WHERE recipeId = :id")
    suspend fun deleteById(id: Int)
}
