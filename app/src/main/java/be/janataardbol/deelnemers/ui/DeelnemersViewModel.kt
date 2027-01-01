package be.janataardbol.deelnemers.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import be.janataardbol.deelnemers.data.ActiviteitRepository
import be.janataardbol.deelnemers.model.Activiteit

class DeelnemersViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ActiviteitRepository(application)

    val activiteiten = repository.activiteiten

    fun voegActiviteitToe(activiteit: Activiteit) {
        repository.voegToe(activiteit)
    }

    fun verwijderActiviteit(id: String) {
        repository.verwijder(id)
    }
}
