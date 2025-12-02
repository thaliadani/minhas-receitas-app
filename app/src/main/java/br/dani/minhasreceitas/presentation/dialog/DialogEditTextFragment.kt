package br.dani.minhasreceitas.presentation.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.core.os.bundleOf
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.setFragmentResult
import br.dani.minhasreceitas.databinding.FragmentDialogEditTextBinding

class DialogEditTextFragment : DialogFragment() {
    private lateinit var binding: FragmentDialogEditTextBinding

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val titleText = arguments?.getString(TITLE_TEXT)
            ?: throw IllegalArgumentException("Passe o titulo")

        val placeholderText = arguments?.getString(PLACEHOLDER_TEXT)
            ?: throw IllegalArgumentException("Passe o placeeholder")

        val text = arguments?.getString(TEXT_VALUE)

        return activity?.let { activity ->
            binding = FragmentDialogEditTextBinding.inflate(
                requireActivity().layoutInflater
            ).apply {
                etEditText.hint = placeholderText
                tvTitle.text = titleText
                text?.let { etEditText.setText(it) }
            }

            AlertDialog.Builder(activity).setView(binding.root)
                .setPositiveButton("Confirmar") { _, _ ->
                    setFragmentResult(
                        FRAGMENT_RESULT,
                        bundleOf(EDIT_TEXT_VALUE to binding.etEditText.text.toString())
                    )
                }.setNegativeButton("Cancelar") { _, _ ->
                    dismiss()
                }.create()
        } ?: throw IllegalStateException("Activity não pode ser nula")
    }

    companion object {
        const val TITLE_TEXT = "TITLE_TEXT"
        const val PLACEHOLDER_TEXT = "PLACEHOLDER_TEXT"
        const val FRAGMENT_RESULT = "FRAGMENT_RESULT"
        const val EDIT_TEXT_VALUE = "EDIT_TEXT_VALUE"
        const val TEXT_VALUE = "TEXT_VALUE"

        fun show(
            fragmentManager: FragmentManager,
            title: String,
            placeholder: String,
            text: String? = null,
            tag: String = DialogEditTextFragment::class.simpleName.toString()
        ) {
            DialogEditTextFragment().apply {
                arguments = bundleOf(
                    TITLE_TEXT to title,
                    PLACEHOLDER_TEXT to placeholder,
                    TEXT_VALUE to text
                )
            }.show(fragmentManager, tag)
        }
    }
}
