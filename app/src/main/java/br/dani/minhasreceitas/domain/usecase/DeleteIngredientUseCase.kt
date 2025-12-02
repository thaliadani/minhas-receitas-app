package br.dani.minhasreceitas.domain.usecase

import br.dani.minhasreceitas.domain.model.IngredientDomain
import br.dani.minhasreceitas.domain.repository.RecipeRepository

class DeleteIngredientUseCase constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(ingredientDomain: IngredientDomain) =
        repository.deleteIngredient(ingredientDomain)
}