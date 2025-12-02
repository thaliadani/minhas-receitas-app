package br.dani.minhasreceitas.data.mapper

import br.dani.minhasreceitas.data.entity.FullRecipe
import br.dani.minhasreceitas.domain.model.FullRecipeDomain
import br.dani.minhasreceitas.domain.model.IngredientDomain

fun FullRecipe.toDomain() = FullRecipeDomain(
    recipe = recipe.toDomain(),
    ingredients = ingredient.map {
        IngredientDomain(
            id = it.id,
            name = it.name,
            idRecipe = it.idRecipe
        )
    },
    prepareMode = prepareMode.map {
        it.toDomain()
    }
)