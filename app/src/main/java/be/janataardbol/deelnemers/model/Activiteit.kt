package be.janataardbol.deelnemers.model

import java.util.UUID

enum class Dag(val label: String) {
    MAANDAG("maandag"),
    DINSDAG("dinsdag"),
    WOENSDAG("woensdag"),
    DONDERDAG("donderdag"),
    VRIJDAG("vrijdag"),
    ZATERDAG("zaterdag"),
    ZONDAG("zondag")
}

enum class ActiviteitType(val label: String) {
    NATUURBEHEER("Natuurbeheerwerk"),
    VERGADERING("Vergadering"),
    WANDELING("Wandeling"),
    ANDERS("Anders")
}

data class Activiteit(
    val id: String = UUID.randomUUID().toString(),
    val dag: Dag = Dag.WOENSDAG,
    val type: ActiviteitType = ActiviteitType.NATUURBEHEER,
    val locatie: String = "",
    val metDeBolster: Boolean = false,
    val deelnemersDeBolster: Int = 0,
    val deelnemersOverigen: Int = 0,
    val aanvullendeInfo: String = ""
) {
    val totaalAantalDeelnemers: Int
        get() = deelnemersOverigen + if (metDeBolster) deelnemersDeBolster else 0
}
