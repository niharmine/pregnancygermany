package com.schwangerschaft.tracker.util

import com.schwangerschaft.tracker.data.entity.ChecklistItem

object ChecklistData {

    fun getDefaultChecklist(): List<ChecklistItem> {
        val items = mutableListOf<ChecklistItem>()

        // Kliniktasche - Für die Mutter
        val hospitalBag = listOf(
            "Mutterpass",
            "Personalausweis / Krankenkassenkarte",
            "Geburtsplan",
            "Bequeme Kleidung für die Geburt",
            "Nachthemd / Schlafanzug (2-3 Stück)",
            "Bademantel",
            "Hausschuhe / Badelatschen",
            "Dicke Socken",
            "Still-BH (2 Stück)",
            "Stilleinlagen",
            "Bequeme Unterwäsche (5-6 Stück)",
            "Hygieneartikel (Zahnbürste, Shampoo, etc.)",
            "Binden (extra stark)",
            "Handtücher (2 Stück)",
            "Ladekabel für Handy",
            "Snacks und Getränke",
            "Lippenpflege",
            "Haargummis",
            "Kleidung für die Heimfahrt",
            "Geburtsanzeigekarten"
        )
        hospitalBag.forEachIndexed { index, item ->
            items.add(ChecklistItem(category = "hospital_bag", title = item, sortOrder = index))
        }

        // Kliniktasche - Fürs Baby
        val hospitalBaby = listOf(
            "Strampler / Body (2-3 Stück, Gr. 50-56)",
            "Mützchen",
            "Söckchen",
            "Jäckchen",
            "Windeln (Neugeborene)",
            "Decke",
            "Babyschale fürs Auto",
            "Erste Kleidung für die Heimfahrt"
        )
        hospitalBaby.forEachIndexed { index, item ->
            items.add(ChecklistItem(category = "hospital_bag", title = "Baby: $item", sortOrder = hospitalBag.size + index))
        }

        // Baby-Erstausstattung
        val babyEssentials = listOf(
            "Bodys (6-8 Stück, Gr. 50-62)",
            "Strampler (4-6 Stück)",
            "Schlafanzüge (3-4 Stück)",
            "Mützchen (2-3 Stück)",
            "Söckchen (4-6 Paar)",
            "Jäckchen (2-3 Stück)",
            "Windeln (Newborn, Gr. 1)",
            "Feuchttücher",
            "Wundschutzcreme",
            "Wickelunterlage",
            "Babybadewanne",
            "Babyhandtücher mit Kapuze",
            "Babyseife / Waschgel",
            "Babybürste / Kamm",
            "Nagelschere (abgerundet)",
            "Fieberthermometer",
            "Schnuller (2-3 Stück)",
            "Fläschchen (falls benötigt)",
            "Spucktücher (10 Stück)",
            "Stillkissen",
            "Babyphone",
            "Kinderwagen",
            "Babyschale (Maxi-Cosi)",
            "Tragetuch / Babytrage"
        )
        babyEssentials.forEachIndexed { index, item ->
            items.add(ChecklistItem(category = "baby_essentials", title = item, sortOrder = index))
        }

        // Kinderzimmer
        val nursery = listOf(
            "Babybett / Beistellbett",
            "Matratze (schadstoffgeprüft)",
            "Spannbettlaken (2-3 Stück)",
            "Schlafsack (2 Stück)",
            "Wickelkommode",
            "Wickelauflage",
            "Heizstrahler für den Wickeltisch",
            "Kleiderschrank / Kommode",
            "Nachtlicht",
            "Verdunklungsvorhänge",
            "Mobile",
            "Raumthermometer",
            "Mülleimer mit Deckel",
            "Aufbewahrungsboxen"
        )
        nursery.forEachIndexed { index, item ->
            items.add(ChecklistItem(category = "nursery", title = item, sortOrder = index))
        }

        // Wichtige Dokumente
        val documents = listOf(
            "Mutterpass immer dabei haben",
            "Geburtsurkunde beantragen",
            "Krankenversicherung für Baby",
            "Kindergeld beantragen",
            "Elterngeld beantragen",
            "Elternzeit beim Arbeitgeber anmelden",
            "Vaterschaftsanerkennung (bei unverheirateten Paaren)",
            "Sorgeerklärung (bei unverheirateten Paaren)",
            "Baby beim Einwohnermeldeamt anmelden",
            "Kinderarzt / Kinderärztin suchen",
            "Hebamme für Nachsorge organisieren",
            "Nabelschnurblut-Einlagerung entscheiden",
            "U-Heft aufbewahren"
        )
        documents.forEachIndexed { index, item ->
            items.add(ChecklistItem(category = "documents", title = item, sortOrder = index))
        }

        return items
    }
}
