package br.dani.minhasreceitas.domain.usecase

import br.dani.minhasreceitas.domain.model.IngredientDomain
import br.dani.minhasreceitas.domain.repository.RecipeRepository

class UpdateIngredientUseCase constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(ingredientDomain: IngredientDomain) =
        repository.updateIngredient(ingredientDomain)
}