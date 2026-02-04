package com.schwangerschaft.tracker.data.model

data class PregnancyWeekInfo(
    val week: Int,
    val babySize: String,
    val babySizeComparison: String,
    val babyWeight: String,
    val babyDevelopment: String,
    val motherChanges: String,
    val tips: String,
    val trimester: Int
)

object PregnancyWeekData {

    fun getWeekInfo(week: Int): PregnancyWeekInfo {
        return weeklyInfo.getOrElse(week - 1) {
            PregnancyWeekInfo(
                week = week,
                babySize = "–",
                babySizeComparison = "–",
                babyWeight = "–",
                babyDevelopment = "Informationen nicht verfügbar",
                motherChanges = "Informationen nicht verfügbar",
                tips = "Sprechen Sie mit Ihrem Arzt über den aktuellen Verlauf.",
                trimester = when {
                    week <= 12 -> 1
                    week <= 27 -> 2
                    else -> 3
                }
            )
        }
    }

    fun getAllWeeks(): List<PregnancyWeekInfo> = weeklyInfo

    private val weeklyInfo = listOf(
        PregnancyWeekInfo(
            week = 1,
            babySize = "–",
            babySizeComparison = "Noch kein Embryo",
            babyWeight = "–",
            babyDevelopment = "In dieser Woche beginnt Ihr Menstruationszyklus. Der Körper bereitet sich auf eine mögliche Befruchtung vor. Die Gebärmutterschleimhaut baut sich auf.",
            motherChanges = "Ihre Periode setzt ein. Der Körper beginnt mit der Vorbereitung auf den neuen Zyklus. Folsäure sollte jetzt schon eingenommen werden.",
            tips = "Beginnen Sie mit der Einnahme von Folsäure (400-800 µg täglich). Achten Sie auf eine gesunde Ernährung und vermeiden Sie Alkohol und Nikotin.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 2,
            babySize = "–",
            babySizeComparison = "Noch kein Embryo",
            babyWeight = "–",
            babyDevelopment = "Die Eizelle reift im Eierstock heran. Der Eisprung steht kurz bevor. Die Gebärmutterschleimhaut bereitet sich auf die Einnistung vor.",
            motherChanges = "Ihr Körper bereitet den Eisprung vor. Sie bemerken möglicherweise einen verstärkten Ausfluss. Die fruchtbare Phase beginnt.",
            tips = "Wenn Sie schwanger werden möchten, ist jetzt die optimale Zeit. Achten Sie auf Ihren Körper und die Zeichen des Eisprungs.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 3,
            babySize = "0,1 mm",
            babySizeComparison = "Mohnsamen",
            babyWeight = "< 1 g",
            babyDevelopment = "Die Befruchtung findet statt! Ei- und Samenzelle verschmelzen. Die befruchtete Eizelle beginnt sich zu teilen und wandert durch den Eileiter zur Gebärmutter.",
            motherChanges = "Die meisten Frauen bemerken noch keine Veränderungen. Manche Frauen spüren ein leichtes Ziehen im Unterleib bei der Einnistung.",
            tips = "Vermeiden Sie Stress und achten Sie auf ausreichend Schlaf. Nehmen Sie weiterhin Folsäure ein.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 4,
            babySize = "1 mm",
            babySizeComparison = "Mohnsamen",
            babyWeight = "< 1 g",
            babyDevelopment = "Der Embryo nistet sich in der Gebärmutterschleimhaut ein. Das Fruchtwasser und die Plazenta beginnen sich zu bilden. Das Herz beginnt sich zu formen.",
            motherChanges = "Ihre Periode bleibt aus. Ein Schwangerschaftstest kann jetzt positiv sein. Leichte Schmierblutungen (Einnistungsblutung) sind möglich. Erste Übelkeit kann auftreten.",
            tips = "Machen Sie einen Schwangerschaftstest. Bei positivem Ergebnis vereinbaren Sie einen Termin bei Ihrem Frauenarzt.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 5,
            babySize = "2 mm",
            babySizeComparison = "Sesamkorn",
            babyWeight = "< 1 g",
            babyDevelopment = "Das Herz des Embryos beginnt zu schlagen! Das Neuralrohr (Vorstufe von Gehirn und Rückenmark) bildet sich. Erste Blutgefäße entstehen.",
            motherChanges = "Morgendliche Übelkeit kann beginnen. Ihre Brüste können empfindlicher werden. Müdigkeit und häufiges Wasserlassen nehmen zu.",
            tips = "Essen Sie kleine, häufige Mahlzeiten gegen Übelkeit. Ingwertee kann helfen. Trinken Sie viel Wasser.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 6,
            babySize = "4-6 mm",
            babySizeComparison = "Linse",
            babyWeight = "< 1 g",
            babyDevelopment = "Kopf und Rumpf sind erkennbar. Kleine Knospen für Arme und Beine bilden sich. Das Herz schlägt mit etwa 110 Schlägen pro Minute. Ansätze von Augen und Ohren entstehen.",
            motherChanges = "Übelkeit und Erbrechen können stärker werden. Stimmungsschwankungen treten auf. Der Geruchssinn wird empfindlicher.",
            tips = "Der erste Ultraschall kann jetzt den Herzschlag zeigen. Vermeiden Sie rohes Fleisch, rohen Fisch und Rohmilchkäse.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 7,
            babySize = "8-11 mm",
            babySizeComparison = "Blaubeere",
            babyWeight = "< 1 g",
            babyDevelopment = "Gehirn und Gesicht entwickeln sich rasant. Die Leber beginnt mit der Blutproduktion. Finger und Zehen sind als kleine Erhebungen sichtbar.",
            motherChanges = "Die Gebärmutter ist jetzt etwa doppelt so groß wie vor der Schwangerschaft. Brustspannen und Müdigkeit halten an.",
            tips = "Achten Sie auf ausreichend Vitamin D und Eisen. Bewegen Sie sich regelmäßig an der frischen Luft.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 8,
            babySize = "14-20 mm",
            babySizeComparison = "Himbeere",
            babyWeight = "1 g",
            babyDevelopment = "Der Embryo bewegt sich zum ersten Mal, auch wenn Sie es noch nicht spüren. Alle wichtigen Organe sind angelegt. Die Finger beginnen sich zu trennen.",
            motherChanges = "Ihre Hose könnte enger werden. Verstopfung und Blähungen sind häufig. Der Uterus ist so groß wie eine Orange.",
            tips = "Essen Sie ballaststoffreich gegen Verstopfung. Vermeiden Sie schweres Heben. Ihr erster Vorsorgetermin beim Frauenarzt steht an.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 9,
            babySize = "2,3 cm",
            babySizeComparison = "Kirsche",
            babyWeight = "2 g",
            babyDevelopment = "Der Embryo wird jetzt als Fötus bezeichnet. Alle wesentlichen Körperteile sind vorhanden. Die Muskeln beginnen sich zu entwickeln. Winzige Zehen werden sichtbar.",
            motherChanges = "Ihr Blutvolumen steigt deutlich an. Sichtbare Venen können auftreten. Die Taille wird breiter.",
            tips = "Beginnen Sie mit Schwangerschaftsgymnastik oder Yoga. Tragen Sie bequeme Kleidung.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 10,
            babySize = "3,1 cm",
            babySizeComparison = "Erdbeere",
            babyWeight = "4 g",
            babyDevelopment = "Die lebenswichtigen Organe sind geformt und beginnen zu arbeiten. Die Knochen beginnen zu verhärten. Fingernägel und Haare wachsen.",
            motherChanges = "Die Übelkeit lässt bei vielen Frauen langsam nach. Ihr Bauch wird möglicherweise schon sichtbar. Die Gebärmutter ist so groß wie eine Grapefruit.",
            tips = "Informieren Sie sich über die Ersttrimester-Screening-Untersuchung (Nackenfaltenmessung).",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 11,
            babySize = "4,1 cm",
            babySizeComparison = "Feige",
            babyWeight = "7 g",
            babyDevelopment = "Der Kopf macht fast die Hälfte der Körperlänge aus. Die Geschlechtsorgane entwickeln sich. Das Baby kann gähnen und schlucken.",
            motherChanges = "Ihr Energielevel steigt langsam an. Die Haare und Nägel wachsen schneller. Leichte Kopfschmerzen sind möglich.",
            tips = "Trinken Sie mindestens 2 Liter Wasser pro Tag. Planen Sie die Nackenfaltenmessung (SSW 11-14).",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 12,
            babySize = "5,4 cm",
            babySizeComparison = "Limette",
            babyWeight = "14 g",
            babyDevelopment = "Die Reflexe entwickeln sich. Das Baby kann die Finger beugen und Fäuste machen. Die Nieren produzieren Urin. Das Geschlecht ist angelegt, aber noch nicht im Ultraschall sichtbar.",
            motherChanges = "Das Risiko einer Fehlgeburt sinkt deutlich. Viele Frauen verkünden jetzt die Schwangerschaft. Die Übelkeit lässt oft nach.",
            tips = "Ende des 1. Trimesters! Viele Paare teilen jetzt die frohe Nachricht mit Familie und Freunden. Die Nackenfaltenmessung kann durchgeführt werden.",
            trimester = 1
        ),
        PregnancyWeekInfo(
            week = 13,
            babySize = "7,4 cm",
            babySizeComparison = "Pfirsich",
            babyWeight = "23 g",
            babyDevelopment = "Das 2. Trimester beginnt! Die Stimmbänder bilden sich. Fingerabdrücke entstehen. Das Baby kann am Daumen lutschen.",
            motherChanges = "Willkommen im 2. Trimester! Die Energie kehrt zurück. Der Babybauch wird sichtbar. Der Appetit normalisiert sich.",
            tips = "Genießen Sie das 2. Trimester – es wird oft als die angenehmste Phase der Schwangerschaft beschrieben. Informieren Sie Ihren Arbeitgeber.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 14,
            babySize = "8,7 cm",
            babySizeComparison = "Zitrone",
            babyWeight = "43 g",
            babyDevelopment = "Das Baby kann Grimassen schneiden. Die Schilddrüse beginnt Hormone zu produzieren. Lanugo-Haar (feiner Flaum) bedeckt den Körper.",
            motherChanges = "Mehr Energie und bessere Stimmung. Der Bauch wächst. Sodbrennen kann beginnen.",
            tips = "Beginnen Sie mit der Planung der Babyausstattung. Denken Sie über einen Geburtsvorbereitungskurs nach.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 15,
            babySize = "10,1 cm",
            babySizeComparison = "Apfel",
            babyWeight = "70 g",
            babyDevelopment = "Die Knochen werden härter. Das Baby kann Licht wahrnehmen. Die Beine sind jetzt länger als die Arme. Geschmacksknospen bilden sich.",
            motherChanges = "Ihr Bauch ist deutlich sichtbar. Nasenbluten und Zahnfleischbluten können auftreten. Die Haut kann sich verändern (Schwangerschaftsglow).",
            tips = "Achten Sie auf Ihre Zahngesundheit – der Zahnarztbesuch ist in der Schwangerschaft besonders wichtig.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 16,
            babySize = "11,6 cm",
            babySizeComparison = "Avocado",
            babyWeight = "100 g",
            babyDevelopment = "Das Baby hört erste Geräusche! Das Nervensystem wird aktiver. Mimik wird ausdrucksvoller. Die Augen bewegen sich.",
            motherChanges = "Möglicherweise spüren Sie erste zarte Bewegungen (Schmetterlingsflügel). Rückenschmerzen können beginnen. Mehr Appetit.",
            tips = "Sprechen und singen Sie mit Ihrem Baby – es kann Sie hören! Achten Sie auf eine gute Körperhaltung.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 17,
            babySize = "13 cm",
            babySizeComparison = "Birne",
            babyWeight = "140 g",
            babyDevelopment = "Fettgewebe beginnt sich unter der Haut zu bilden. Das Skelett wandelt sich von Knorpel zu Knochen um. Die Nabelschnur wird stärker.",
            motherChanges = "Der Babybauch wächst merklich. Gleichgewichtsprobleme können auftreten. Dehnungsstreifen können sichtbar werden.",
            tips = "Verwenden Sie Öle und Cremes zur Pflege der Bauchhaut. Tragen Sie flache, bequeme Schuhe.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 18,
            babySize = "14,2 cm",
            babySizeComparison = "Süßkartoffel",
            babyWeight = "190 g",
            babyDevelopment = "Das Baby gähnt, streckt und tritt. Die Gehörknöchelchen verhärten sich – das Hören wird besser. Bei Mädchen bilden sich die Eileiter und Gebärmutter.",
            motherChanges = "Die Kindsbewegungen werden deutlicher. Ihr Herz arbeitet härter. Schwindel beim schnellen Aufstehen ist möglich.",
            tips = "Der große Ultraschall (Organscreening) steht bald an (SSW 19-22). Trinken Sie ausreichend und stehen Sie langsam auf.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 19,
            babySize = "15,3 cm",
            babySizeComparison = "Mango",
            babyWeight = "240 g",
            babyDevelopment = "Käseschmiere (Vernix caseosa) schützt die Haut des Babys. Das sensorische System entwickelt sich weiter. Das Baby hat einen Schlaf-Wach-Rhythmus.",
            motherChanges = "Die Gebärmutter reicht fast bis zum Bauchnabel. Schmerzen im Beckenbereich sind möglich. Die Haut kann dunkler werden (Linea nigra).",
            tips = "Schlafen Sie auf der linken Seite für die beste Durchblutung. Ein Stillkissen kann beim Schlafen helfen.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 20,
            babySize = "16,4 cm",
            babySizeComparison = "Banane",
            babyWeight = "300 g",
            babyDevelopment = "Halbzeit! Das Baby schluckt Fruchtwasser und übt so das Verdauungssystem. Mekonium (erster Stuhlgang) bildet sich im Darm. Die Haut wird dicker.",
            motherChanges = "Halbzeit der Schwangerschaft! Der Fundusstand ist am Bauchnabel. Kurzatmigkeit kann zunehmen. Wassereinlagerungen können beginnen.",
            tips = "Das Organscreening (großer Ultraschall) wird durchgeführt. Feiern Sie die Halbzeit!",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 21,
            babySize = "26,7 cm",
            babySizeComparison = "Karotte",
            babyWeight = "360 g",
            babyDevelopment = "Das Baby bewegt sich koordinierter. Die Augenbrauen und Wimpern wachsen. Das Knochenmark beginnt Blutzellen zu produzieren.",
            motherChanges = "Ihr Bauch ist deutlich gewachsen. Rückenschmerzen nehmen zu. Krampfadern können auftreten.",
            tips = "Melden Sie sich zu einem Geburtsvorbereitungskurs an. Tragen Sie Stützstrümpfe bei Krampfadern.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 22,
            babySize = "27,8 cm",
            babySizeComparison = "Kokosnuss",
            babyWeight = "430 g",
            babyDevelopment = "Die Lippen und Augenbrauen sind deutlich erkennbar. Die Lungen entwickeln sich weiter. Das Gehör wird feiner – das Baby reagiert auf Geräusche.",
            motherChanges = "Übungswehen (Braxton-Hicks) können beginnen. Dehnungsstreifen werden sichtbarer. Die Füße können anschwellen.",
            tips = "Unterscheiden Sie Übungswehen von echten Wehen: Übungswehen sind unregelmäßig und verschwinden bei Bewegung.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 23,
            babySize = "28,9 cm",
            babySizeComparison = "Grapefruit",
            babyWeight = "501 g",
            babyDevelopment = "Das Baby reagiert auf laute Geräusche. Die Lungenbläschen reifen heran. Die Haut ist noch faltig und durchscheinend. Rapid Gewichtszunahme beginnt.",
            motherChanges = "Der Bauchnabel kann sich nach außen wölben. Schlafprobleme nehmen zu. Sodbrennen wird häufiger.",
            tips = "Essen Sie mehrere kleine Mahlzeiten statt weniger großer. Schlafen Sie mit erhöhtem Oberkörper gegen Sodbrennen.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 24,
            babySize = "30 cm",
            babySizeComparison = "Maiskolben",
            babyWeight = "600 g",
            babyDevelopment = "Die Lungen bilden Surfactant (wichtig für die Atmung). Das Innenohr ist vollständig entwickelt – das Baby hat Gleichgewichtssinn. Die Haut wird rosiger.",
            motherChanges = "Der Glukosetoleranztest steht an. Wassereinlagerungen in Händen und Füßen. Der Beckenboden wird stärker beansprucht.",
            tips = "Der Zuckerbelastungstest wird zwischen SSW 24-28 durchgeführt. Machen Sie Beckenbodenübungen.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 25,
            babySize = "34,6 cm",
            babySizeComparison = "Blumenkohl",
            babyWeight = "660 g",
            babyDevelopment = "Das Baby hat einen regelmäßigen Schlafrhythmus. Die Nasenlöcher öffnen sich. Die Wirbelsäule wird stabiler. Erste Atemübungen im Fruchtwasser.",
            motherChanges = "Häufigeres Wasserlassen kehrt zurück. Hämorrhoiden können auftreten. Die Brüste bereiten sich auf das Stillen vor.",
            tips = "Informieren Sie sich über Stillen und Flaschenfütterung. Beginnen Sie mit der Planung des Kinderzimmers.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 26,
            babySize = "35,6 cm",
            babySizeComparison = "Zucchini",
            babyWeight = "760 g",
            babyDevelopment = "Die Augen öffnen sich zum ersten Mal! Das Baby kann blinzeln. Die Gehirnaktivität nimmt deutlich zu. Das Immunsystem entwickelt sich.",
            motherChanges = "Schlafstörungen werden häufiger. Wadenkrämpfe in der Nacht. Die Gebärmutter ist über dem Bauchnabel tastbar.",
            tips = "Achten Sie auf Magnesiumpräparate bei Wadenkrämpfen. Erstellen Sie einen Geburtsplan.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 27,
            babySize = "36,6 cm",
            babySizeComparison = "Brokkoli",
            babyWeight = "875 g",
            babyDevelopment = "Das letzte Trimester beginnt bald! Das Baby hat einen Schluckauf (Zwerchfelltraining). Die Lungen und das Gehirn entwickeln sich intensiv weiter.",
            motherChanges = "Das Ende des 2. Trimesters. Kurzatmigkeit nimmt zu. Rückenschmerzen und Müdigkeit verstärken sich.",
            tips = "Beginnen Sie, die Kliniktasche zu packen. Informieren Sie sich über die Mutterschutzfristen.",
            trimester = 2
        ),
        PregnancyWeekInfo(
            week = 28,
            babySize = "37,6 cm",
            babySizeComparison = "Aubergine",
            babyWeight = "1005 g",
            babyDevelopment = "Das 3. Trimester beginnt! Die Augen können Licht wahrnehmen. REM-Schlafphasen (Traumschlaf) werden beobachtet. Das Baby kann husten und schlucken.",
            motherChanges = "Willkommen im 3. Trimester! Die Vorsorgeuntersuchungen werden häufiger (alle 2 Wochen). Der Bauch wächst stark.",
            tips = "Anti-D-Prophylaxe für Rhesus-negative Mütter. Besprechen Sie Ihren Geburtsplan mit Ihrem Arzt oder Ihrer Hebamme.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 29,
            babySize = "38,6 cm",
            babySizeComparison = "Butternut-Kürbis",
            babyWeight = "1150 g",
            babyDevelopment = "Die Knochen sind vollständig entwickelt, aber noch weich. Die Muskeln und Lungen reifen weiter. Das Baby wird kräftiger und die Tritte stärker.",
            motherChanges = "Sodbrennen und Kurzatmigkeit verstärken sich. Schlafprobleme durch den großen Bauch. Übungswehen werden häufiger.",
            tips = "Achten Sie auf die Kindsbewegungen – mindestens 10 Bewegungen in 2 Stunden sind normal.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 30,
            babySize = "39,9 cm",
            babySizeComparison = "Kopfsalat",
            babyWeight = "1320 g",
            babyDevelopment = "Das Gehirn wächst schnell und bildet Furchen. Die Lanugo-Haare verschwinden langsam. Rotes Knochenmark übernimmt die Blutbildung.",
            motherChanges = "Der Bauch ist sehr groß. Müdigkeit ähnlich wie im 1. Trimester. Wassereinlagerungen nehmen zu. Mutterschutz beginnt bald.",
            tips = "Packen Sie die Kliniktasche fertig. Besprechen Sie den Geburtsort (Klinik, Geburtshaus, Hausgeburt).",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 31,
            babySize = "41,1 cm",
            babySizeComparison = "Kohlrabi",
            babyWeight = "1500 g",
            babyDevelopment = "Das Baby verarbeitet alle fünf Sinne. Es kann Licht, Geräusche, Geschmack, Berührung und Geruch wahrnehmen. Die Pupillen reagieren auf Licht.",
            motherChanges = "Atemnot wird stärker, da die Gebärmutter gegen das Zwerchfell drückt. Häufiges Wasserlassen. Schlafstörungen.",
            tips = "Schlafen Sie mit einem Kissen zwischen den Knien. Machen Sie Atemübungen für die Geburt.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 32,
            babySize = "42,4 cm",
            babySizeComparison = "Ananas",
            babyWeight = "1700 g",
            babyDevelopment = "Das Baby übt das Atmen intensiv. Alle Organe sind funktionsfähig (außer Lunge). Fettschicht nimmt zu. Die Zehennägel sind sichtbar.",
            motherChanges = "Der Mutterschutz beginnt (6 Wochen vor ET). Übungswehen werden stärker. Der Nabel steht hervor.",
            tips = "Beginnen Sie die Dammmassage zur Geburtsvorbereitung. Erledigen Sie letzte Besorgungen für das Baby.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 33,
            babySize = "43,7 cm",
            babySizeComparison = "Ananas",
            babyWeight = "1920 g",
            babyDevelopment = "Die Knochen des Schädels sind noch weich und flexibel für die Geburt. Das Immunsystem wird stärker. Das Baby trinkt bis zu 500 ml Fruchtwasser am Tag.",
            motherChanges = "Kurzatmigkeit ist am stärksten. Die Brüste können bereits Vormilch (Kolostrum) absondern. Müdigkeit nimmt zu.",
            tips = "Besuchen Sie eine Kreißsaalführung in Ihrer gewählten Klinik. Klären Sie den Weg ins Krankenhaus.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 34,
            babySize = "45 cm",
            babySizeComparison = "Melone",
            babyWeight = "2150 g",
            babyDevelopment = "Die Lungen sind fast vollständig ausgereift. Das Baby dreht sich idealerweise in die Kopf-nach-unten-Position. Die Fingernägel reichen bis zu den Fingerspitzen.",
            motherChanges = "Das Baby senkt sich möglicherweise ins Becken. Die Atmung wird leichter, aber der Druck auf die Blase nimmt zu.",
            tips = "Überprüfen Sie die Kindslage beim nächsten Arzttermin. Bei Beckenendlage gibt es Möglichkeiten zur Wendung.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 35,
            babySize = "46,2 cm",
            babySizeComparison = "Honigmelone",
            babyWeight = "2380 g",
            babyDevelopment = "Die Nieren sind voll funktionsfähig. Die Leber kann Stoffwechselprodukte verarbeiten. Das Baby nimmt schnell an Gewicht zu (ca. 200g pro Woche).",
            motherChanges = "Häufige Toilettengänge. Schlafstörungen durch Unbequemlichkeit. Die Vorsorge findet nun wöchentlich statt.",
            tips = "CTG-Untersuchungen (Herzton-Wehen-Aufzeichnung) werden jetzt regelmäßig durchgeführt.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 36,
            babySize = "47,4 cm",
            babySizeComparison = "Kopfsalat",
            babyWeight = "2620 g",
            babyDevelopment = "Die Käseschmiere löst sich auf. Die Lanugo-Haare sind fast vollständig verschwunden. Das Verdauungssystem ist bereit. Das Baby nimmt seine endgültige Geburtsposition ein.",
            motherChanges = "Senkwehen können auftreten – das Baby rutscht tiefer ins Becken. Nestbautrieb setzt ein. Besser atmen, aber mehr Druck im Becken.",
            tips = "Stellen Sie sicher, dass die Kliniktasche gepackt ist. Halten Sie die Telefonnummer der Klinik bereit.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 37,
            babySize = "48,6 cm",
            babySizeComparison = "Mangold",
            babyWeight = "2860 g",
            babyDevelopment = "Das Baby gilt ab jetzt als reif geboren! Die Lungen sind ausgereift. Das Gehirn und Nervensystem funktionieren koordiniert. Fett wird weiter eingelagert.",
            motherChanges = "Der Muttermund kann sich langsam öffnen. Verstärkte Übungswehen. Der Schleimpfropf kann sich lösen. Nestbautrieb ist stark.",
            tips = "Ab jetzt ist das Baby termingerecht! Achten Sie auf die Geburtsanzeichen: regelmäßige Wehen, Blasensprung, Zeichnungsblutung.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 38,
            babySize = "49,8 cm",
            babySizeComparison = "Lauch",
            babyWeight = "3080 g",
            babyDevelopment = "Die Organe sind alle voll funktionsfähig. Das Baby übt weiter das Atmen. Die Greifreflex sind stark entwickelt. Die Augenfarbe kann sich nach der Geburt noch ändern.",
            motherChanges = "Schwellungen und Wassereinlagerungen können zunehmen. Schlaflosigkeit. Der Muttermund kann sich auf 1-2 cm öffnen.",
            tips = "Ruhen Sie sich aus und tanken Sie Energie für die Geburt. Besprechen Sie den Geburtsplan nochmals mit der Hebamme.",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 39,
            babySize = "50,7 cm",
            babySizeComparison = "Wassermelone",
            babyWeight = "3290 g",
            babyDevelopment = "Das Baby ist geburtsbereit! Fettschicht für die Temperaturregulation ist aufgebaut. Die Plazenta liefert Antikörper für die ersten Lebensmonate.",
            motherChanges = "Starker Druck im Becken. Schleimpfropf kann sich lösen. Schmierblutungen sind möglich. Unruhe und Aufregung.",
            tips = "Achten Sie auf echte Geburtsanzeichen: regelmäßige Wehen alle 5 Minuten über eine Stunde. Bei Blasensprung sofort in die Klinik!",
            trimester = 3
        ),
        PregnancyWeekInfo(
            week = 40,
            babySize = "51,2 cm",
            babySizeComparison = "Wassermelone",
            babyWeight = "3460 g",
            babyDevelopment = "Der errechnete Geburtstermin ist da! Das Baby ist vollständig entwickelt und bereit für das Leben außerhalb der Gebärmutter. Nur 4% der Babys kommen am errechneten Termin.",
            motherChanges = "Die Wehen können jederzeit einsetzen. Unregelmäßige Kontraktionen. Starke Müdigkeit. Emotionale Achterbahnfahrt zwischen Vorfreude und Ungeduld.",
            tips = "Nur 4% aller Babys kommen am errechneten Termin! Bleiben Sie entspannt. Bei Übertragung wird Ihr Arzt engmaschig kontrollieren. Genießen Sie die letzten Tage der Schwangerschaft.",
            trimester = 3
        )
    )
}
