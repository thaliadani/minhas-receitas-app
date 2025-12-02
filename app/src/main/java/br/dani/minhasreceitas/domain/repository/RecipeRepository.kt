package br.dani.minhasreceitas.domain.repository

import br.dani.minhasreceitas.domain.model.FullRecipeDomain
import br.dani.minhasreceitas.domain.model.IngredientDomain
import br.dani.minhasreceitas.domain.model.PrepareModeDomain
import br.dani.minhasreceitas.domain.model.RecipeDomain
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {
    suspend fun getAll(): Flow<List<RecipeDomain>>
    suspend fun insert(recipe: RecipeDomain)
    suspend fun getRecipeWithIngredientsAndPrepareMode(idRecipe: Int): FullRecipeDomain
    suspend fun insertIngredient(ingredient: IngredientDomain)
    suspend fun insertPrepareMode(prepareMode: PrepareModeDomain)
    suspend fun updateIngredient(ingredient: IngredientDomain)
    suspend fun deleteIngredient(ingredient: IngredientDomain)
    suspend fun updatePrepareMode(prepareMode: PrepareModeDomain)
    suspend fun deletePrepareMode(prepareMode: PrepareModeDomain)
}
