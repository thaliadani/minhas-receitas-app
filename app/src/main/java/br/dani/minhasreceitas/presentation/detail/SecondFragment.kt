package br.dani.minhasreceitas.presentation.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import br.dani.minhasreceitas.R
import br.dani.minhasreceitas.databinding.FragmentSecondBinding
import br.dani.minhasreceitas.presentation.detail.adapter.ItemListAdapter
import br.dani.minhasreceitas.presentation.dialog.DialogEditTextFragment
import br.dani.minhasreceitas.presentation.model.Item
import com.google.android.material.snackbar.Snackbar

class SecondFragment : Fragment() {

    private lateinit var binding: FragmentSecondBinding
    private val args by navArgs<SecondFragmentArgs>()

    private val viewModel by viewModels<ItemListViewModel> {
        ItemListViewModel.Factory()
    }

    private val adapterIngredients by lazy { ItemListAdapter() }
    private val adapterPrepareMode by lazy { ItemListAdapter() }

    private var typeInsert = ""
    private var item: Item? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
        observe()
        setupListeners()
        requireActivity().title = args.recipeName
        viewModel.getRecipeWithIngredientsAndPrepareMode(args.recipeId)
    }

    private fun setupListeners() {
        binding.btnAddIngredient.setOnClickListener {
            showDialogNewIngredient()
        }
        binding.btnAddPrepareMode.setOnClickListener {
            showDialogNewPrepareMode()
        }

        setFragmentResultListener(DialogEditTextFragment.FRAGMENT_RESULT) { _, bundle ->
            val name = bundle.getString(DialogEditTextFragment.EDIT_TEXT_VALUE) ?: ""
            val currentItem = item
            if (currentItem != null) {
                if (typeInsert == "INGREDIENT") {
                    viewModel.updateIngredient(currentItem.copy(idRecipe = args.recipeId), name)
                } else {
                    viewModel.updatePrepareMode(currentItem.copy(idRecipe = args.recipeId), name)
                }
            } else {
                viewModel.insertIngredientsOrPrepareMode(
                    typeInsert = typeInsert,
                    name = name,
                    idRecipe = args.recipeId
                )
            }
        }
        adapterIngredients.edit = {
            showDialogUpdateIngredient(Item(id = it.id, description = it.name))
        }
        adapterIngredients.remove = {
            viewModel.removeIngredient(Item(id = it.id, description = it.name, idRecipe = args.recipeId))
        }

        adapterPrepareMode.edit = {
            showDialogUpdatePrepareMode(Item(id = it.id, description = it.name))
        }

        adapterPrepareMode.remove = {
            viewModel.removePrepareMode(Item(id = it.id, description = it.name, idRecipe = args.recipeId))
        }
    }

    private fun observe() {
        viewModel.state.observe(viewLifecycleOwner) {
                when (it) {
                    ItemListState.Loading -> {
                        binding.pbLoading.isVisible = true
                    }
                    is ItemListState.Error -> {
                        binding.pbLoading.isVisible = false
                        Snackbar.make(binding.root, it.message, Snackbar.LENGTH_LONG).show()
                    }
                    is ItemListState.Success -> {
                        binding.pbLoading.isVisible = false
                        adapterIngredients.submitList(it.ingredients)
                        adapterPrepareMode.submitList(it.prepareMode)
                    }
                }
            }
    }

    private fun setupAdapter() {
        binding.rvIngredients.adapter = adapterIngredients
        binding.rvPrepareMode.adapter = adapterPrepareMode
    }

    private fun showDialogNewIngredient() {
        typeInsert = "INGREDIENT"
        item = null
        DialogEditTextFragment.show(
            title = getString(R.string.label_new_ingredient),
            placeholder = getString(R.string.label_item_description),
            fragmentManager = parentFragmentManager
        )
    }

    private fun showDialogNewPrepareMode() {
        typeInsert = "PREPARE_MODE"
        item = null
        DialogEditTextFragment.show(
            title = getString(R.string.label_new_prepare_mode),
            placeholder = getString(R.string.label_item_description),
            fragmentManager = parentFragmentManager
        )
    }

    private fun showDialogUpdateIngredient(item: Item) {
        this.item = item
        typeInsert = "INGREDIENT"
        DialogEditTextFragment.show(
            title = getString(R.string.label_new_ingredient),
            placeholder = getString(R.string.label_item_description),
            fragmentManager = parentFragmentManager,
            text = item.description
        )
    }

    private fun showDialogUpdatePrepareMode(item: Item) {
        this.item = item
        typeInsert = "PREPARE_MODE"
        DialogEditTextFragment.show(
            title = getString(R.string.label_new_prepare_mode),
            placeholder = getString(R.string.label_item_description),
            fragmentManager = parentFragmentManager,
            text = item.description
        )
    }
}