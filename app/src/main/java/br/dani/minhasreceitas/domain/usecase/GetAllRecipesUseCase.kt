package br.dani.minhasreceitas.domain.usecase

import br.dani.minhasreceitas.domain.repository.RecipeRepository

class GetAllRecipesUseCase constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke() = repository.getAll()
}