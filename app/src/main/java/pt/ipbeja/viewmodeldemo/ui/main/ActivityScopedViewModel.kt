package pt.ipbeja.viewmodeldemo.ui.main

import android.util.Log
import androidx.lifecycle.ViewModel

class ActivityScopedViewModel : ViewModel() {

    var counter = 0

    init {
        Log.i("ActivityScopedViewModel", "created a new ViewModel")
    }

    fun incrementAndGetCounter(): Int {
        return ++counter
    }

    override fun onCleared() {
        Log.i("ActivityScopedViewModel", "DESTROYED!")
    }

}