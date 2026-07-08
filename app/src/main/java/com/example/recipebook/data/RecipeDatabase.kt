package com.example.recipebook.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Room-tietokanta, joka sitoo entiteetit (Recipe) ja DAO:t (RecipeDao) yhteen.
 * getDatabase() palauttaa yhden yhteisen tietokantaolion (singleton).
 */
@Database(entities = [Recipe::class], version = 1)
abstract class RecipeDatabase : RoomDatabase() {

    abstract fun recipeDao(): RecipeDao

    companion object {
        @Volatile
        private var INSTANCE: RecipeDatabase? = null

        fun getDatabase(context: Context): RecipeDatabase =
            INSTANCE ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    RecipeDatabase::class.java,
                    "recipe-database"
                ).addCallback(SeedCallback).build()
                INSTANCE = db
                db
            }

        // Kun tietokanta luodaan ensimmäistä kertaa, täytetään se esimerkkidatalla.
        private val SeedCallback = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                CoroutineScope(Dispatchers.IO).launch {
                    INSTANCE?.recipeDao()?.insertAll(SampleData.recipes)
                }
            }
        }
    }
}
