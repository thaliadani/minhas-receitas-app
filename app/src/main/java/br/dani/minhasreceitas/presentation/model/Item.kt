package br.dani.minhasreceitas.presentation.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Item(
    val id: Int = 0,
    val description: String,
    val idRecipe: Int = 0
) : Parcelable