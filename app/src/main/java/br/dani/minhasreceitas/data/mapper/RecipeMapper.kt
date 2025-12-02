package br.dani.minhasreceitas.data.mapper

import br.dani.minhasreceitas.data.entity.RecipeEntity
import br.dani.minhasreceitas.domain.model.RecipeDomain

fun RecipeDomain.toEntity() = RecipeEntity(
    id = id,
    name = name,
    prepareTime = prepareTime
)

fun RecipeEntity.toDomain() = RecipeDomain(
    id = id,
    name = name,
    prepareTime = prepareTime
)
