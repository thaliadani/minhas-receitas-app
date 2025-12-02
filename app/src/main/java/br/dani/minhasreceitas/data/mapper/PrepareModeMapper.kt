package br.dani.minhasreceitas.data.mapper

import br.dani.minhasreceitas.data.entity.PrepareModeEntity
import br.dani.minhasreceitas.domain.model.PrepareModeDomain

fun PrepareModeDomain.toEntity() = PrepareModeEntity(
    id = id,
    name = name,
    idRecipe = idRecipe
)

fun PrepareModeEntity.toDomain() = PrepareModeDomain(
    id = id,
    name = name,
    idRecipe = idRecipe
)