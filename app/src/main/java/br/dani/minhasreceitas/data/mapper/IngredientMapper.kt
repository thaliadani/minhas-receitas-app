package br.dani.minhasreceitas.data.mapper

import br.dani.minhasreceitas.data.entity.IngredientEntity
import br.dani.minhasreceitas.domain.model.IngredientDomain

fun IngredientDomain.toEntity() = IngredientEntity(
    id = id,
    name = name,
    idRecipe = idRecipe
)

fun IngredientEntity.toDomain() = IngredientDomain(
    id = id,
    name = name,
    idRecipe = idRecipe
)