package be.janataardbol.deelnemers.data

import android.content.Context
import be.janataardbol.deelnemers.model.Activiteit
import be.janataardbol.deelnemers.model.ActiviteitType
import be.janataardbol.deelnemers.model.Dag
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

class ActiviteitRepository(context: Context) {

    private val bestand = File(context.filesDir, "activiteiten.json")

    private val _activiteiten = MutableStateFlow(laden())
    val activiteiten: StateFlow<List<Activiteit>> = _activiteiten.asStateFlow()

    @Synchronized
    fun voegToe(activiteit: Activiteit) {
        _activiteiten.value = _activiteiten.value + activiteit
        opslaan()
    }

    @Synchronized
    fun verwijder(id: String) {
        _activiteiten.value = _activiteiten.value.filter { it.id != id }
        opslaan()
    }

    private fun opslaan() {
        val array = JSONArray()
        _activiteiten.value.forEach { array.put(it.toJson()) }
        bestand.writeText(array.toString())
    }

    private fun laden(): List<Activiteit> {
        if (!bestand.exists()) return emptyList()
        return runCatching {
            val array = JSONArray(bestand.readText())
            buildList {
                for (i in 0 until array.length()) {
                    add(array.getJSONObject(i).toActiviteit())
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun Activiteit.toJson() = JSONObject()
        .put("id", id)
        .put("dag", dag.name)
        .put("type", type.name)
        .put("locatie", locatie)
        .put("metDeBolster", metDeBolster)
        .put("deelnemersDeBolster", deelnemersDeBolster)
        .put("deelnemersOverigen", deelnemersOverigen)
        .put("aanvullendeInfo", aanvullendeInfo)

    private fun JSONObject.toActiviteit() = Activiteit(
        id = getString("id"),
        dag = Dag.valueOf(getString("dag")),
        type = ActiviteitType.valueOf(getString("type")),
        locatie = getString("locatie"),
        metDeBolster = getBoolean("metDeBolster"),
        deelnemersDeBolster = getInt("deelnemersDeBolster"),
        deelnemersOverigen = getInt("deelnemersOverigen"),
        aanvullendeInfo = getString("aanvullendeInfo")
    )
}
