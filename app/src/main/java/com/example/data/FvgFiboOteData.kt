package com.example.data

enum class FvgFiboDiagramType {
    BULLISH_FVG,
    BEARISH_FVG,
    INVERSION_FVG,
    BALANCED_PRICE_RANGE,
    FIBO_RETRACEMENT_BUY,
    FIBO_EXTENSIONS_TP,
    OTE_BULLISH,
    OTE_BEARISH
}

data class VisualConceptGuide(
    val id: String,
    val number: Int,
    val category: String, // "FVG", "FIBONACCI", "OTE"
    val title: String,
    val badge: String,
    val tone: AccentTone,
    val type: FvgFiboDiagramType,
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

object FvgFiboOteData {
    val guides: List<VisualConceptGuide> = listOf(
        // ---- FVG (4 types) ----
        VisualConceptGuide(
            id = "fvg_bullish",
            number = 1,
            category = "FVG",
            title = "FVG Haussier (Bullish FVG)",
            badge = "IMBALANCE +",
            tone = AccentTone.GREEN,
            type = FvgFiboDiagramType.BULLISH_FVG,
            simpleAnalogy = "Imaginez un peintre qui passe un coup de rouleau si vite sur un mur qu'il laisse une bande blanche non peinte. Le marché revient presque toujours « repasser » sur ce vide avant de repartir plus haut !",
            definition = "Le Fair Value Gap (FVG) haussier est un vide de prix créé par une séquence de 3 bougies : la mèche basse de la bougie 3 ne touche pas la mèche haute de la bougie 1. Le milieu du FVG (50 %) s'appelle le Consequent Encroachment (CE).",
            howToSpot = listOf(
                "1. Repérez 3 bougies successives : bougie 1, grande bougie 2 verte impulsive, bougie 3.",
                "2. Tracez un rectangle entre le HAUT de la mèche de bougie 1 et le BAS de la mèche de bougie 3.",
                "3. Tracez la ligne médiane à 50 % (CE) : c'est la zone la plus précise.",
                "4. Vérifiez que cette impulsion casse la structure (BOS ou CHoCH)."
            ),
            entryRule = "Au retour du prix dans le FVG (idéalement sur son niveau 50 % CE) avec confirmation M5/M1.",
            stopLossRule = "Sous la bougie 1 (ou sous l'Order Block collé juste en dessous du FVG).",
            takeProfitRule = "Sommet de la bougie 3 puis liquidité acheteuse (BSL).",
            typicalRr = "1:2 à 1:4",
            commonMistake = "Tracer un tout petit vide de 0,10 $ sans volume sur XAUUSD. Cherchez un FVG large créé par une bougie de déplacement franche.",
            diagramLegend = "Bougie 1 (High) ← Vide FVG (50% CE) → Bougie 3 (Low) → Retest & Achat"
        ),
        VisualConceptGuide(
            id = "fvg_bearish",
            number = 2,
            category = "FVG",
            title = "FVG Baissier (Bearish FVG)",
            badge = "IMBALANCE −",
            tone = AccentTone.RED,
            type = FvgFiboDiagramType.BEARISH_FVG,
            simpleAnalogy = "Exactement le miroir du FVG haussier : une chute si brutale que les acheteurs n'ont même pas eu le temps de réagir. Le prix remonte légèrement combler cette zone vide avant de replonger.",
            definition = "Vide de prix entre la mèche BASSE de la bougie 1 et la mèche HAUTE de la bougie 3 après une grande bougie 2 rouge impulsive (Displacement baissier).",
            howToSpot = listOf(
                "1. Repérez une forte bougie rouge (bougie 2) cassant un support ou creux clé.",
                "2. Vérifiez qu'il existe un écart net entre le bas de bougie 1 et le haut de bougie 3.",
                "3. Tracez la zone rouge et marquez le niveau médian 50 % (CE).",
                "4. Idéalement, le FVG se trouve en zone Premium (> 50 % de Fibonacci)."
            ),
            entryRule = "Vente au premier retour dans le FVG baissier (ou rejet sous le niveau 50 % CE).",
            stopLossRule = "Au-dessus de la bougie 1 (ou au-dessus de l'OB baissier juste au-dessus).",
            takeProfitRule = "Prochain creux majeur ou liquidité vendeuse (SSL).",
            typicalRr = "1:2 à 1:4",
            commonMistake = "Vendre immédiatement après une bougie rouge en pleine panique au lieu d'attendre le retracement calme dans le FVG.",
            diagramLegend = "Bougie 1 (Low) ← Vide FVG (50% CE) → Bougie 3 (High) → Retest & Vente"
        ),
        VisualConceptGuide(
            id = "fvg_ifvg",
            number = 3,
            category = "FVG",
            title = "IFVG (Inversion FVG)",
            badge = "INVERSION",
            tone = AccentTone.BLUE,
            type = FvgFiboDiagramType.INVERSION_FVG,
            simpleAnalogy = "Comme un Breaker Block : un FVG censé freiner le prix se fait transpercer par une clôture franche. Au lieu de servir de support, ce même vide devient un plafond résistant (ou l'inverse) !",
            definition = "Un Inversion Fair Value Gap (IFVG) apparaît lorsqu'un FVG existant est invalidé par une clôture du corps de bougie à travers toute la zone. Son rôle s'inverse instantanément.",
            howToSpot = listOf(
                "1. Identifiez un FVG classique (ex. FVG baissier rouge).",
                "2. Le prix ne respecte pas ce FVG : une bougie verte CLÔTURE franchement au-dessus.",
                "3. Prolongez ce même rectangle en bleu/vert : il devient un IFVG haussier.",
                "4. Attendez le retest par le dessus pour entrer dans la nouvelle direction."
            ),
            entryRule = "Au premier retest de l'IFVG (ex-FVG baissier devenu support haussier).",
            stopLossRule = "De l'autre côté du rectangle IFVG.",
            takeProfitRule = "Prochaine liquidité opposée ou FVG non comblé plus haut.",
            typicalRr = "1:2.5 à 1:4.5",
            commonMistake = "Confondre une simple mèche qui traverse le FVG avec une vraie inversion : il faut une CLÔTURE du corps au-delà du FVG.",
            diagramLegend = "1: FVG baissier initial → 2: Clôture au-dessus → 3: Devient IFVG haussier → 4: Retest"
        ),
        VisualConceptGuide(
            id = "fvg_bpr",
            number = 4,
            category = "FVG",
            title = "BPR (Balanced Price Range)",
            badge = "CONFLUENCE +",
            tone = AccentTone.GREEN,
            type = FvgFiboDiagramType.BALANCED_PRICE_RANGE,
            simpleAnalogy = "Imaginez deux autoroutes qui se croisent au même endroit : un FVG rouge puis un FVG vert immédiatement après. Cette zone de chevauchement agit comme un aimant ultra puissant pour le prix !",
            definition = "Un Balanced Price Range (BPR) se forme lorsque deux FVG opposés (un baissier et un haussier) se superposent sur les mêmes prix suite à un violent retournement en V.",
            howToSpot = listOf(
                "1. Repérez un FVG baissier créé par une forte chute.",
                "2. Presque aussitôt, le prix repart violemment à la hausse en créant un FVG haussier.",
                "3. Coloriez UNIQUEMENT la zone de chevauchement commun aux deux FVG : c'est le BPR.",
                "4. Le premier retour sur ce chevauchement déclenche souvent un rebond net."
            ),
            entryRule = "Entrée au bord supérieur (ou à 50 %) de la zone de chevauchement BPR.",
            stopLossRule = "Juste sous le bord inférieur du BPR (ou sous la mèche du retournement en V).",
            takeProfitRule = "Sommet récent ou prochaine zone d'offre H1.",
            typicalRr = "1:3 à 1:5",
            commonMistake = "Utiliser un BPR trop ancien déjà retravaillé 2 fois : privilégiez les BPR frais créés sur Londres ou New York.",
            diagramLegend = "FVG Baissier + FVG Haussier = Zone commune BPR → Retest ultra précis"
        ),
        // ---- FIBONACCI (2 guides) ----
        VisualConceptGuide(
            id = "fibo_retracement",
            number = 5,
            category = "FIBONACCI",
            title = "Tracer Fibonacci (Retracements)",
            badge = "RETRAÇAGE",
            tone = AccentTone.BLUE,
            type = FvgFiboDiagramType.FIBO_RETRACEMENT_BUY,
            simpleAnalogy = "Après avoir couru un sprint (impulsion), un athlète reprend son souffle (repli). Fibonacci mesure exactement où il est le plus logique qu'il reprenne appui avant de repartir.",
            definition = "Outil de mesure proportionnelle basé sur la suite de Fibonacci. On relie le point de départ d'une impulsion (Swing Low = 1.00) à son extrémité (Swing High = 0.00) pour anticiper la profondeur du repli.",
            howToSpot = listOf(
                "1. Pour un ACHAT (hausse) : cliquez d'abord sur le creux (1.00), tirez jusqu'au sommet (0.00).",
                "2. Pour une VENTE (baisse) : cliquez d'abord sur le sommet (1.00), tirez jusqu'au creux (0.00).",
                "3. Niveaux clés : 0.382 (repli léger), 0.50 (Équilibre), 0.618 (Ratio d'or), 0.786 (repli profond).",
                "4. En SMC, ignorez les achats au-dessus de 0.50 (zone Premium trop chère)."
            ),
            entryRule = "Attendez que le prix revienne sous 0.50 et combinez un niveau Fibo (0.618 / 0.705 / 0.786) avec un OB ou un FVG.",
            stopLossRule = "Sous le niveau 1.00 (invalidation totale de l'impulsion).",
            takeProfitRule = "Niveau 0.00 (ancien sommet) puis extensions négatives (-0.272 et -0.618).",
            typicalRr = "1:2.5 à 1:4",
            commonMistake = "Tracer Fibonacci à l'envers (du sommet au creux pour un achat) ou sur un petit mouvement sans cassure de structure (BOS).",
            diagramLegend = "1.00 (Swing Low) → 0.00 (Swing High) • Zone verte < 0.50 = Discount • OTE = 0.618–0.786"
        ),
        VisualConceptGuide(
            id = "fibo_extensions",
            number = 6,
            category = "FIBONACCI",
            title = "Extensions Fibonacci (Objectifs TP)",
            badge = "TAKE-PROFIT",
            tone = AccentTone.GREEN,
            type = FvgFiboDiagramType.FIBO_EXTENSIONS_TP,
            simpleAnalogy = "Quand l'or casse un record historique (plus aucun sommet à gauche), où placer votre Take-Profit ? Les extensions Fibonacci projettent les prochaines cibles mathématiques au-dessus de 0.00 !",
            definition = "Paramètres négatifs ajoutés à l'outil Retracement de Fibonacci sur TradingView / Free Chart : -0.272 (cible conservatrice) et -0.618 (cible étendue). Parfait pour sortir au bon endroit sans cupidité.",
            howToSpot = listOf(
                "1. Dans les réglages Fibonacci de Free Chart, activez les niveaux -0.272 et -0.618.",
                "2. TP1 sécurisé = 0.00 (ancien sommet / liquidité évidente).",
                "3. TP2 principal = -0.272 (très souvent touché sur XAUUSD).",
                "4. TP3 bonus = -0.618 (gardez une petite clôture partielle si forte tendance)."
            ),
            entryRule = "Entrée validée dans la zone OTE (0.618–0.786) après confirmation.",
            stopLossRule = "Sous 1.00 (ou 0.886 pour optimiser le R:R).",
            takeProfitRule = "Clôture partielle à 0.00 (passage Break-Even), objectif final à -0.272 / -0.618.",
            typicalRr = "1:3 à 1:6",
            commonMistake = "Supprimer son TP en espérant « que ça monte à l'infini ». Fixez vos sorties à -0.272 / -0.618 avant de cliquer.",
            diagramLegend = "TP1 = 0.00 (Sommet) • TP2 = -0.272 (Standard) • TP3 = -0.618 (Extension max)"
        ),
        // ---- OTE (2 guides) ----
        VisualConceptGuide(
            id = "ote_bullish",
            number = 7,
            category = "OTE",
            title = "OTE Haussier (Optimal Trade Entry)",
            badge = "SWEET SPOT BUY",
            tone = AccentTone.GREEN,
            type = FvgFiboDiagramType.OTE_BULLISH,
            simpleAnalogy = "Si un article coûte 100 $ et passe en solde entre 62 % et 79 % de réduction (sweet spot 70,5 %), c'est là que les acheteurs malins achètent avec un petit risque et un énorme potentiel de rebond.",
            definition = "L'Optimal Trade Entry (OTE) est la zone dorée de retracement située entre 0.618 et 0.786 de Fibonacci (avec son cœur exact à 0.705), en pleine zone Discount. C'est l'un des setups phares de SMC sur XAUUSD.",
            howToSpot = listOf(
                "1. Attendez une impulsion haussière qui casse un sommet (BOS / CHoCH).",
                "2. Tracez Fibonacci du Swing Low (1.00) au Swing High (0.00).",
                "3. Surlignez la poche verte entre 0.618, 0.705 et 0.786.",
                "4. Cherchez un Order Block ou un FVG caché À L'INTÉRIEUR de cette poche OTE."
            ),
            entryRule = "Achat sur 0.618 (conservateur) ou 0.705 (Sweet Spot pour un R:R maximal).",
            stopLossRule = "Sous 1.00 (sécurité) ou sous la mèche de l'OB aligné avec 0.786.",
            takeProfitRule = "TP1 à 0.00 (sommet), TP2 à -0.272, TP3 à -0.618.",
            typicalRr = "1:3.5 à 1:6",
            commonMistake = "Poser un Buy Limit aveugle à 0.705 alors qu'aucun BOS/FVG n'a précédé ni pendant une annonce NFP.",
            diagramLegend = "1. BOS haussier → 2. Retracement Discount → 3. Entrée OTE (0.618–0.705–0.786) → 4. TP -0.272"
        ),
        VisualConceptGuide(
            id = "ote_bearish",
            number = 8,
            category = "OTE",
            title = "OTE Baissier (Optimal Trade Entry)",
            badge = "SWEET SPOT SELL",
            tone = AccentTone.RED,
            type = FvgFiboDiagramType.OTE_BEARISH,
            simpleAnalogy = "En tendance baissière, vous ne vendez jamais au plus bas ! Vous attendez que le prix remonte « trop cher » (zone Premium 61,8 % à 78,6 %) pour vendre avec un Stop-Loss très court.",
            definition = "Le miroir baissier : après une chute impulsive validant un BOS ou CHoCH baissier, tracez Fibonacci du Swing High (1.00) au Swing Low (0.00) et vendez le repli dans la poche 0.618 – 0.705 – 0.786.",
            howToSpot = listOf(
                "1. Identifiez un BOS/CHoCH baissier net (idéalement après un Sweep haut).",
                "2. Tracez Fibonacci du Swing High (1.00) vers le Swing Low (0.00).",
                "3. Surlignez la poche OTE rouge (0.618 – 0.705 – 0.786) en zone Premium.",
                "4. Validez la confluence avec un OB baissier ou un FVG rouge."
            ),
            entryRule = "Vente sur 0.705 (ou 0.618) dès qu'une bougie de rejet M15/M5 confirme.",
            stopLossRule = "Au-dessus du Swing High (1.00) ou de la mèche d'invalidation.",
            takeProfitRule = "TP1 à 0.00 (creux récent), TP2 à -0.272, TP3 à -0.618.",
            typicalRr = "1:3.5 à 1:6",
            commonMistake = "Tracer OTE contre une forte tendance haussière D1/H4 : vérifiez toujours le biais de l'unité supérieure avant de vendre.",
            diagramLegend = "1. BOS baissier → 2. Repli Premium → 3. Entrée OTE (0.618–0.705–0.786) → 4. TP -0.272"
        )
    )

    val validVsFakeFvgRules: List<Triple<String, String, String>> = listOf(
        Triple("Taille du vide", "Minuscule mèche de 0,10 $ dans du bruit", "Vrai déplacement (Displacement) clair et net"),
        Triple("Structure (BOS)", "Aucune cassure de sommet/creux", "Casse un sommet/creux significatif ou suit un Sweep"),
        Triple("Valorisation (Fibo)", "FVG haussier en Premium (> 50 %)", "FVG haussier en Discount / OTE (0.618–0.786)"),
        Triple("Fraîcheur", "Déjà comblé 2 ou 3 fois", "1er retour sur un FVG vierge (non mitigé)")
    )
}
