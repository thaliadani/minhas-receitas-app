package br.dani.minhasreceitas.domain.usecase

import br.dani.minhasreceitas.domain.repository.RecipeRepository

class GetRecipeWithIngredientsAndPrepareModeUseCase constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(idRecipe: Int) =
        repository.getRecipeWithIngredientsAndPrepareMode(idRecipe)
}