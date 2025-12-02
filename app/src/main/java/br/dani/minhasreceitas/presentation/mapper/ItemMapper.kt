package br.dani.minhasreceitas.presentation.mapper

import br.dani.minhasreceitas.domain.model.IngredientDomain
import br.dani.minhasreceitas.domain.model.PrepareModeDomain
import br.dani.minhasreceitas.presentation.model.Item

fun Item.toDomain(): IngredientDomain {
    return IngredientDomain(
        id = this.id,
        name = this.description,
        idRecipe = this.idRecipe
    )
}

fun Item.toDomainPrepareMode(): PrepareModeDomain {
    return PrepareModeDomain(
        id = this.id,
        name = this.description,
        idRecipe = this.idRecipe
    )
}