package br.dani.minhasreceitas.presentation.detail

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import br.dani.minhasreceitas.data.db
import br.dani.minhasreceitas.data.repository.RecipeRepositoryImpl
import br.dani.minhasreceitas.domain.model.IngredientDomain
import br.dani.minhasreceitas.domain.model.PrepareModeDomain
import br.dani.minhasreceitas.domain.usecase.*
import br.dani.minhasreceitas.presentation.mapper.toDomain
import br.dani.minhasreceitas.presentation.mapper.toDomainPrepareMode
import br.dani.minhasreceitas.presentation.mapper.toModelIngredient
import br.dani.minhasreceitas.presentation.mapper.toModelPrepareMode
import br.dani.minhasreceitas.presentation.model.Item
import kotlinx.coroutines.launch

class ItemListViewModel(
    private val getRecipeWithIngredientsAndPrepareModeUseCase: GetRecipeWithIngredientsAndPrepareModeUseCase,
    private val insertIngredientsUseCase: InsertIngredientsUseCase,
    private val insertPrepareModeUseCase: InsertPrepareModeUseCase,
    private val deleteIngredientUseCase: DeleteIngredientUseCase,
    private val deletePrepareModeUseCase: DeletePrepareModeUseCase,
    private val updateIngredientUseCase: UpdateIngredientUseCase,
    private val updatePrepareModeUseCase: UpdatePrepareModeUseCase
) : ViewModel() {

    private val _state = MutableLiveData<ItemListState>()
    val state: LiveData<ItemListState> = _state

    private fun getRecipe(idRecipe: Int) = viewModelScope.launch {
        _state.value = ItemListState.Loading
        val state = try {
            val fullRecipe = getRecipeWithIngredientsAndPrepareModeUseCase(idRecipe)
            ItemListState.Success(
                ingredients = fullRecipe.ingredients.toModelIngredient(),
                prepareMode = fullRecipe.prepareMode.toModelPrepareMode()
            )
        } catch (exception: Exception) {
            Log.e("Error", exception.message.toString())
            ItemListState.Error(exception.message.toString())
        }
        _state.value = state
    }

    fun getRecipeWithIngredientsAndPrepareMode(idRecipe: Int) {
        getRecipe(idRecipe)
    }

    fun insertIngredientsOrPrepareMode(
        typeInsert: String,
        name: String,
        idRecipe: Int
    ) = viewModelScope.launch {
        if (typeInsert == "INGREDIENT") {
            insertIngredientsUseCase(
                IngredientDomain(
                    name = name,
                    idRecipe = idRecipe
                )
            )
        } else {
            insertPrepareModeUseCase(
                PrepareModeDomain(
                    name = name,
                    idRecipe = idRecipe
                )
            )
        }
        getRecipe(idRecipe)
    }

    fun updateIngredient(item: Item, newDescription: String) = viewModelScope.launch {
        updateIngredientUseCase(item.toDomain().copy(name = newDescription))
        getRecipe(item.idRecipe)
    }

    fun removeIngredient(item: Item) = viewModelScope.launch {
        deleteIngredientUseCase(item.toDomain())
        getRecipe(item.idRecipe)
    }

    fun updatePrepareMode(item: Item, newDescription: String) = viewModelScope.launch {
        updatePrepareModeUseCase(item.toDomainPrepareMode().copy(name = newDescription))
        getRecipe(item.idRecipe)
    }

    fun removePrepareMode(item: Item) = viewModelScope.launch {
        deletePrepareModeUseCase(item.toDomainPrepareMode())
        getRecipe(item.idRecipe)
    }

    class Factory : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(
            modelClass: Class<T>,
            extras: CreationExtras
        ): T {
            val application = checkNotNull(extras[APPLICATION_KEY])
            val repository = RecipeRepositoryImpl(application.db.recipeDao())
            return ItemListViewModel(
                getRecipeWithIngredientsAndPrepareModeUseCase = GetRecipeWithIngredientsAndPrepareModeUseCase(repository),
                insertIngredientsUseCase = InsertIngredientsUseCase(repository),
                insertPrepareModeUseCase = InsertPrepareModeUseCase(repository),
                deleteIngredientUseCase = DeleteIngredientUseCase(repository),
                deletePrepareModeUseCase = DeletePrepareModeUseCase(repository),
                updateIngredientUseCase = UpdateIngredientUseCase(repository),
                updatePrepareModeUseCase = UpdatePrepareModeUseCase(repository)
            ) as T
        }
    }

}