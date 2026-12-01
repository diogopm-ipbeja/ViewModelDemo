package pt.ipbeja.viewmodeldemo.ui.form

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import java.time.LocalDate

// o objecto SavedStateHandle é injetado automaticamente
class FormViewModel(private val stateHandle: SavedStateHandle) : ViewModel() {

    // Podemos criar um objeto Args a partir desse stateHandle
    private val args = FormStep1FragmentArgs.fromSavedStateHandle(stateHandle)

    // Ou aceder diretamente usando o nome do argumento
    private val myArg = stateHandle.get<Int>("someArg")

    // Guardamos os dados no stateHandle (e não em campos normais) para que sobrevivam
    // também à morte do processo, e não apenas a rotações do ecrã.
    var name: String?
        get() = stateHandle["name"]
        set(value) {
            stateHandle["name"] = value
        }

    var dateOfBirth: LocalDate?
        get() = stateHandle["dateOfBirth"]
        set(value) {
            stateHandle["dateOfBirth"] = value
        }

    init {
        Log.i(
            "FormViewModel",
            "A new FormViewModel created! (navArgs: ${args.someArg} == stateHandle: $myArg)"
        )
    }

    override fun toString(): String {
        // super.toString() inclui o identificador do objeto (ex: FormViewModel@1a2b3c),
        // o que permite ver nos logs se é a mesma instância
        return "${super.toString()} (name: $name | dob: $dateOfBirth)"
    }

    override fun onCleared() {
        Log.i("FormViewModel", "DESTROYED!")
    }

}