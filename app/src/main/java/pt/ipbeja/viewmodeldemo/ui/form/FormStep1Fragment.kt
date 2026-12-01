package pt.ipbeja.viewmodeldemo.ui.form

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.navigation.navGraphViewModels
import com.google.android.material.snackbar.Snackbar
import pt.ipbeja.viewmodeldemo.R
import pt.ipbeja.viewmodeldemo.databinding.FormStep1FragmentBinding

class FormStep1Fragment : Fragment() {

    // The view (and its binding) can be destroyed while the fragment lives on (e.g. on the back stack),
    // so we clear the reference in onDestroyView to avoid leaking the old views.
    private var _binding: FormStep1FragmentBinding? = null
    private val binding get() = _binding!!

    private val args by navArgs<FormStep1FragmentArgs>()

    private val viewModel: FormViewModel by navGraphViewModels(R.id.formGraph)


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = FormStep1FragmentBinding.inflate(inflater, container, false).let {
        _binding = it
        it.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        Log.i("FormStep1Fragment", "NavGraph-scoped ViewModel => $viewModel | navArgs: ${args.someArg}")

        binding.nameInput.addTextChangedListener {
            viewModel.name = it?.toString()
        }

        binding.next.setOnClickListener {
            val input = binding.nameInput.text?.toString()

            if (input.isNullOrBlank()) {
                Snackbar.make(requireView(), "Name is mandatory.", Snackbar.LENGTH_SHORT).show()
            } else {
                findNavController().navigate(FormStep1FragmentDirections.actionFormStep1FragmentToFormStep2Fragment())
            }

        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
