package br.dani.minhasreceitas.presentation.recipe

import br.dani.minhasreceitas.domain.model.RecipeDomain

sealed interface RecipeState {
    object Loading: RecipeState
    object Empty: RecipeState
    data class Sucess(val recipe: List<RecipeDomain>): RecipeState
    data class Error(val message: String) : RecipeState
}