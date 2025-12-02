package br.dani.minhasreceitas.presentation.mapper

import br.dani.minhasreceitas.domain.model.IngredientDomain
import br.dani.minhasreceitas.domain.model.PrepareModeDomain
import br.dani.minhasreceitas.presentation.model.ItemListModel

fun IngredientDomain.toModel() = ItemListModel(
    id = id,
    name = name
)

fun List<IngredientDomain>.toModelIngredient() = map {
    it.toModel()
}

fun PrepareModeDomain.toModel() = ItemListModel(
    id = id,
    name = name
)

fun List<PrepareModeDomain>.toModelPrepareMode() = map {
    it.toModel()
}