package com.example.recipebook.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Yksi resepti = yksi rivi tietokannan Recipe-taulukossa.
 * (Diasarja: "Tietokanta – Room" ja "Listat & LazyColumn".)
 */
@Entity
data class Recipe(
    @PrimaryKey(autoGenerate = true)
    val recipeId: Int = 0,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "time_requirement")
    val timeRequired: Int,

    @ColumnInfo(name = "image_id")
    val imageId: Int,

    @ColumnInfo(name = "main_text")
    val mainText: String
)
