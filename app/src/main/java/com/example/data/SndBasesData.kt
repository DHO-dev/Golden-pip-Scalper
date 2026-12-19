package com.example.data

data class SndBaseGuide(
    val id: String,
    val number: Int,
    val code: String,
    val title: String,
    val zoneKind: String,
    val patternType: String,
    val badge: String,
    val tone: AccentTone,
    val kind: SndFormationKind,
    val simpleAnalogy: String,
    val definition: String,
    val howToSpot: List<String>,
    val entryRule: String,
    val stopLossRule: String,
    val takeProfitRule: String,
    val typicalRr: String,
    val commonMistake: String,
    val diagramLegend: String
)

object SndBasesData {
    val guides: List<SndBaseGuide> = listOf(
        SndBaseGuide(
            id = "snd_base_dbr",
            number = 1,
            code = "DBR",
            title = "DBR — Drop Base Rally",
            zoneKind = "DEMANDE (ACHAT)",
            patternType = "RETOURNEMENT",
            badge = "RETOURNEMENT +",
            tone = AccentTone.GREEN,
            kind = SndFormationKind.DBR,
            simpleAnalogy = "Imaginez une balle qu'on lance fort vers le sol (Drop), qui s'écrase une seconde sur un matelas épais (Base), puis rebondit encore plus haut (Rally). Ce « matelas » cache des acheteurs prêts à relancer le prix au premier retour !",
            definition = "Formation de retournement haussier (Zone de Demande) : le prix chute fortement (Leg-In = Drop), marque une courte pause de 1 à 3 petites bougies (Base), puis décolle violemment à la hausse (Leg-Out = Rally) en laissant souvent un FVG.",
            howToSpot = listOf(
                "1. Leg-In (Drop) : repérez une baisse franche composée de bougies rouges.",
                "2. Base : identifiez 1 à 3 petites bougies serrées (Doji, petites bougies indécises).",
                "3. Leg-Out (Rally) : vérifiez le départ explosif vert (bougies ERC larges + FVG).",
                "4. Tracez la zone : Ligne Proximale en haut des corps de la Base, Ligne Distale sous la mèche la plus basse."
            ),
            entryRule = "Buy Limit ou entrée confirmée M5 sur la Ligne Proximale (haut de la Base) lors du 1er retour.",
            stopLossRule = "Sous la Ligne Distale (mèche la plus basse de la Base + 0,50 $ à 1,50 $ de marge sur XAUUSD).",
            takeProfitRule = "Première zone d'Offre (RBD / DBD) fraîche au-dessus ou liquidité acheteuse (BSL).",
            typicalRr = "1:2.5 à 1:4.5",
            commonMistake = "Tracer une énorme base de 10 bougies ou acheter au 3e retour alors que les ordres institutionnels ont déjà été consommés.",
            diagramLegend = "1: DROP (chute) → 2: BASE (1–3 bougies) → 3: RALLY (ERC + FVG) → 4: 1er Retest & Achat"
        ),
        SndBaseGuide(
            id = "snd_base_rbr",
            number = 2,
            code = "RBR",
            title = "RBR — Rally Base Rally",
            zoneKind = "DEMANDE (ACHAT)",
            patternType = "CONTINUATION",
            badge = "CONTINUATION +",
            tone = AccentTone.GREEN,
            kind = SndFormationKind.RBR,
            simpleAnalogy = "C'est une station de ravitaillement sur une autoroute en montée : le prix grimpe (Rally), s'arrête faire le plein de carburant (Base), puis repart encore plus fort dans la même direction (Rally).",
            definition = "Formation de continuation haussière (Zone de Demande) : au milieu d'une tendance haussière, une courte pause de 1 à 3 bougies précède une nouvelle accélération acheteuse cassant un sommet (BOS).",
            howToSpot = listOf(
                "1. Confirmez une tendance haussière claire (sommets et creux de plus en plus hauts).",
                "2. Repérez la petite pause horizontale (Base de 1 à 3 petites bougies) entre deux impulsions vertes.",
                "3. Validez que le 2e Rally est explosif (bougie verte pleine / FVG) et casse la structure.",
                "4. Tracez la zone verte du haut des corps (Proximale) jusqu'au bas de la mèche de la Base (Distale)."
            ),
            entryRule = "Au 1er repli propre sur la Ligne Proximale (idéalement en confluence avec un FVG ou EMA 21).",
            stopLossRule = "Sous la Ligne Distale (mèche basse de la Base).",
            takeProfitRule = "Extension Fibonacci (-0.272) ou prochaine zone d'Offre HTF (H1/H4).",
            typicalRr = "1:2.5 à 1:4",
            commonMistake = "Acheter un RBR situé tout en haut juste sous une résistance majeure H4 ou après une news NFP sur-étirée.",
            diagramLegend = "1: RALLY → 2: BASE (pause) → 3: RALLY explosif (BOS) → 4: Retest & Continuation"
        ),
        SndBaseGuide(
            id = "snd_base_rbd",
            number = 3,
            code = "RBD",
            title = "RBD — Rally Base Drop",
            zoneKind = "OFFRE (VENTE)",
            patternType = "RETOURNEMENT",
            badge = "RETOURNEMENT −",
            tone = AccentTone.RED,
            kind = SndFormationKind.RBD,
            simpleAnalogy = "Une fusée monte jusqu'à son plafond de verre (Rally), cale brièvement pendant que les gros vendeurs distribuent leurs positions (Base), puis retombe brutalement (Drop). Au retour, ce plafond repousse le prix vers le bas.",
            definition = "Formation de retournement baissier (Zone d'Offre / Supply) : le prix grimpe (Leg-In = Rally), consolide dans 1 à 3 petites bougies (Base), puis s'effondre violemment (Leg-Out = Drop) en créant un déséquilibre vendeur.",
            howToSpot = listOf(
                "1. Leg-In (Rally) : observez une montée franche vers un sommet ou niveau rond clé.",
                "2. Base : repérez 1 à 3 petites bougies (le corps reste étroit, preuve d'hésitation).",
                "3. Leg-Out (Drop) : vérifiez le départ rouge explosif (bougies ERC + FVG baissier).",
                "4. Tracez la zone rouge : Ligne Proximale en bas des corps de la Base, Ligne Distale au-dessus de la mèche la plus haute."
            ),
            entryRule = "Sell Limit ou confirmation M5 sur la Ligne Proximale (bord inférieur de la Base) lors du 1er retest.",
            stopLossRule = "Au-dessus de la Ligne Distale (mèche haute de la Base + marge XAUUSD).",
            takeProfitRule = "Prochaine zone de Demande (DBR / RBR) fraîche en dessous ou SSL.",
            typicalRr = "1:2.5 à 1:4.5",
            commonMistake = "Vendre une RBD contre une forte tendance haussière D1 sans attendre un CHoCH ou un rejet clair sur M15/M5.",
            diagramLegend = "1: RALLY (montée) → 2: BASE (distribution) → 3: DROP (ERC + FVG) → 4: 1er Retest & Vente"
        ),
        SndBaseGuide(
            id = "snd_base_dbd",
            number = 4,
            code = "DBD",
            title = "DBD — Drop Base Drop",
            zoneKind = "OFFRE (VENTE)",
            patternType = "CONTINUATION",
            badge = "CONTINUATION −",
            tone = AccentTone.RED,
            kind = SndFormationKind.DBD,
            simpleAnalogy = "Comme une pause au bord d'une pente raide : le prix dévale la colline (Drop), reprend son souffle sur un petit palier plat (Base), puis plonge de nouveau violemment (Drop). C'est l'endroit idéal pour vendre un rebond.",
            definition = "Formation de continuation baissière (Zone d'Offre / Supply) : dans un flux vendeur établi, le prix forme une petite pause de 1 à 3 bougies puis replonge fortement en cassant un creux (BOS baissier).",
            howToSpot = listOf(
                "1. Confirmez un flux baissier net (sommets et creux de plus en plus bas en H1/H4).",
                "2. Identifiez la petite Base (1 à 3 bougies serrées) située entre deux chutes rouges.",
                "3. Vérifiez que le 2e Drop laisse un FVG baissier franc.",
                "4. Tracez la zone rouge du bas des corps (Proximale) jusqu'au haut de la mèche de la Base (Distale)."
            ),
            entryRule = "Vente au 1er retour sur la Ligne Proximale (souvent alignée avec la zone Premium > 50 %).",
            stopLossRule = "Au-dessus de la Ligne Distale (mèche haute de la Base).",
            takeProfitRule = "Prochaine zone de Demande fraîche en dessous ou extension -0.272.",
            typicalRr = "1:2.5 à 1:4",
            commonMistake = "Vendre une DBD déjà testée plusieurs fois ou juste au-dessus d'un gros support journalier (marge de profit trop faible).",
            diagramLegend = "1: DROP → 2: BASE (pause) → 3: DROP explosif (BOS) → 4: Retest & Continuation"
        )
    )

    val validVsFakeBaseRules: List<Triple<String, String, String>> = listOf(
        Triple("Nombre de bougies", "Long range de 10 à 20 bougies confuses", "Base serrée et propre (1 à 3 petites bougies)"),
        Triple("Force du Leg-Out", "Départ lent avec petites mèches collées", "Explosion franche (bougies ERC larges + FVG)"),
        Triple("Fraîcheur de la zone", "Déjà retestée 2 ou 3 fois (épuisée)", "Zone 100 % vierge (1er retour uniquement)"),
        Triple("Cassure / Marge", "Aucune cassure ni espace jusqu'à l'autre zone", "Casse la structure (BOS/CHoCH) avec R:R ≥ 1:2")
    )

    val anatomyLegend: List<Pair<String, String>> = listOf(
        "Leg-In" to "Mouvement d'arrivée qui précède la zone.",
        "Base (1–3 bougies)" to "Petite pause serrée où s'accumulent les ordres.",
        "Ligne Proximale" to "Bord le plus proche du prix actuel → zone d'ENTRÉE.",
        "Ligne Distale" to "Bord le plus éloigné (mèche extrême) → STOP-LOSS.",
        "Leg-Out (ERC)" to "Départ explosif (grandes bougies + FVG) qui valide la zone."
    )
}
