package pt.ipbeja.viewmodeldemo.ui.form

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.navGraphViewModels
import pt.ipbeja.viewmodeldemo.R
import pt.ipbeja.viewmodeldemo.databinding.FormStep3FragmentBinding

class FormStep3Fragment : Fragment() {

    // The view (and its binding) can be destroyed while the fragment lives on (e.g. on the back stack),
    // so we clear the reference in onDestroyView to avoid leaking the old views.
    private var _binding: FormStep3FragmentBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FormViewModel by navGraphViewModels(R.id.formGraph)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = FormStep3FragmentBinding.inflate(inflater, container, false).let {
        _binding = it
        it.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        Log.i("FormStep3Fragment", "NavGraph-scoped ViewModel => $viewModel")

        binding.name.text = viewModel.name
        binding.dob.text = viewModel.dateOfBirth?.toString()

        binding.finish.setOnClickListener {
            findNavController().popBackStack(R.id.mainFragment, false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
