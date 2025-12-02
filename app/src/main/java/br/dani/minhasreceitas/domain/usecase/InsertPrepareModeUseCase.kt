package br.dani.minhasreceitas.domain.usecase

import br.dani.minhasreceitas.domain.model.PrepareModeDomain
import br.dani.minhasreceitas.domain.repository.RecipeRepository

class InsertPrepareModeUseCase constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(prepareMode: PrepareModeDomain) =
        repository.insertPrepareMode(prepareMode)
}