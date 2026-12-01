package pt.ipbeja.viewmodeldemo.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import pt.ipbeja.viewmodeldemo.databinding.MainFragmentBinding
import kotlin.random.Random

class MainFragment : Fragment() {


    // The view (and its binding) can be destroyed while the fragment lives on (e.g. on the back stack),
    // so we clear the reference in onDestroyView to avoid leaking the old views.
    private var _binding: MainFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = MainFragmentBinding.inflate(inflater, container, false).let {
        _binding = it
        it.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.startForm.setOnClickListener(
            Navigation.createNavigateOnClickListener(
                MainFragmentDirections.actionMainFragmentToFormGraph(
                    Random.nextInt()
                )
            )
        )
        binding.secondFragmentBtn.setOnClickListener(
            Navigation.createNavigateOnClickListener(
                MainFragmentDirections.actionMainFragmentToSecondFragment()
            )
        )
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
