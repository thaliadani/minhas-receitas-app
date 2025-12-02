package br.dani.minhasreceitas.domain.usecase

import br.dani.minhasreceitas.domain.model.PrepareModeDomain
import br.dani.minhasreceitas.domain.repository.RecipeRepository

class DeletePrepareModeUseCase constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(prepareModeDomain: PrepareModeDomain) =
        repository.deletePrepareMode(prepareModeDomain)
}