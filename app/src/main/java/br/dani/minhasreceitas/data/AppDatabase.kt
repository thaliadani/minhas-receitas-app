package br.dani.minhasreceitas.data

import androidx.room.Database
import androidx.room.RoomDatabase
import br.dani.minhasreceitas.data.dao.RecipeDao
import br.dani.minhasreceitas.data.entity.Recipe
import br.dani.minhasreceitas.data.entity.Ingredient
import br.dani.minhasreceitas.data.entity.PrepareMode

@Database(
    entities = [
        Recipe::class,
        Ingredient::class,
        PrepareMode::class
    ], version = 2
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun recipeDao(): RecipeDao
}


