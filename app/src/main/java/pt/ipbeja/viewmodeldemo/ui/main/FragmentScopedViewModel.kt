package pt.ipbeja.viewmodeldemo.ui.main

import android.util.Log
import androidx.lifecycle.ViewModel

class FragmentScopedViewModel : ViewModel() {

    var counter = 0

    init {
        Log.i("FragmentScopedViewModel", "created a new ViewModel")
    }

    fun incrementAndGetCounter(): Int {
        return ++counter
    }

    override fun onCleared() {
        Log.i("FragmentScopedViewModel", "DESTROYED!")
    }

}