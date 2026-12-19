package com.example.data

enum class SmcDiagramKind {
    STRUCTURE_BOS_CHOCH,
    LIQUIDITY_SWEEP,
    ORDER_BLOCK_FVG,
    PREMIUM_DISCOUNT
}

enum class SndFormationKind {
    DBR,
    RBR,
    RBD,
    DBD
}

enum class OrderBlockType {
    BULLISH_OB,
    BEARISH_OB,
    BREAKER_BLOCK,
    MITIGATION_BLOCK,
    REJECTION_BLOCK,
    PROPULSION_BLOCK
}

data class OrderBlockGuide(
    val id: String,
    val number: Int,
    val title: String,
    val shortName: String,
    val badge: String,
    val tone: AccentTone,
    val type: OrderBlockType,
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

data class StrategyConcept(
    val id: String,
    val badge: String,
    val title: String,
    val explanation: String,
    val keyPoints: List<String>,
    val xauTip: String,
    val tone: AccentTone,
    val smcKind: SmcDiagramKind? = null,
    val sndKind: SndFormationKind? = null
)

data class StrategyPlaybookStep(
    val number: Int,
    val title: String,
    val detail: String,
    val tone: AccentTone
)

object StrategiesData {

    val orderBlockGuides: List<OrderBlockGuide> = listOf(
        OrderBlockGuide(
            id = "ob_bullish",
            number = 1,
            title = "Order Block Haussier",
            shortName = "OB Haussier",
            badge = "ACHAT (BUY)",
            tone = AccentTone.GREEN,
            type = OrderBlockType.BULLISH_OB,
            simpleAnalogy = "Imaginez un ressort qu'on comprime une dernière fois vers le bas (bougie rouge) juste avant de le lâcher vers le haut (explosion verte). Les banques laissent des ordres d'achat en attente exactement dans cette zone.",
            definition = "C'est la DERNIÈRE bougie baissière (rouge) située juste avant une forte impulsion haussière qui casse la structure du marché (BOS) et laisse un déséquilibre (FVG).",
            howToSpot = listOf(
                "1. Repérez un mouvement haussier brutal (grandes bougies vertes avec FVG).",
                "2. Remontez à la dernière bougie rouge (du bas vers le haut, mèches comprises).",
                "3. Vérifiez que ce mouvement a cassé un sommet précédent (BOS ou CHoCH).",
                "4. Attendez patiemment le retour du prix dans le rectangle vert."
            ),
            entryRule = "Au 1er retour du prix sur le haut de la bougie OB (ou à 50 % du bloc pour un R:R encore meilleur).",
            stopLossRule = "Juste SOUS la mèche basse de l'Order Block (+ 0,50 $ à 1,50 $ de marge sur XAUUSD).",
            takeProfitRule = "Prochain sommet majeur ou liquidité acheteuse (BSL).",
            typicalRr = "1:2.5 à 1:4",
            commonMistake = "Acheter immédiatement la grosse bougie verte par FOMO, ou tracer une bougie rouge qui n'a cassé aucune structure.",
            diagramLegend = "1: Dernière rouge (OB) → 2: Impulsion + BOS/FVG → 3: Retest → 4: Achat vers BSL"
        ),
        OrderBlockGuide(
            id = "ob_bearish",
            number = 2,
            title = "Order Block Baissier",
            shortName = "OB Baissier",
            badge = "VENTE (SELL)",
            tone = AccentTone.RED,
            type = OrderBlockType.BEARISH_OB,
            simpleAnalogy = "C'est le miroir exact de l'OB haussier : un dernier petit saut acheteur (bougie verte) qui attire les particuliers, juste avant que les institutions ne vendent massivement.",
            definition = "C'est la DERNIÈRE bougie haussière (verte) juste avant une chute impulsive rouge qui casse un creux précédent (BOS) et crée un Fair Value Gap (FVG).",
            howToSpot = listOf(
                "1. Repérez une chute violente (grandes bougies rouges avec imbalance).",
                "2. Identifiez la dernière bougie verte avant cette chute.",
                "3. Vérifiez que la baisse a cassé un creux clé (BOS ou CHoCH baissier).",
                "4. Idéalement, l'OB doit être situé en zone Premium (> 50 % de Fibonacci)."
            ),
            entryRule = "Sur le retest du bas de l'OB baissier (ou 50 % de la bougie verte avec confirmation M5).",
            stopLossRule = "Juste AU-DESSUS de la mèche haute de l'OB baissier.",
            takeProfitRule = "Dernier creux significatif ou zone de liquidité vendeuse (SSL).",
            typicalRr = "1:2.5 à 1:4",
            commonMistake = "Vendre une bougie verte alors que le prix est en plein milieu d'une forte tendance haussière H4 ou en zone Discount.",
            diagramLegend = "1: Dernière verte (OB) → 2: Chute + BOS/FVG → 3: Retest → 4: Vente vers SSL"
        ),
        OrderBlockGuide(
            id = "ob_breaker",
            number = 3,
            title = "Breaker Block (OB Inversé)",
            shortName = "Breaker Block",
            badge = "INVERSION",
            tone = AccentTone.BLUE,
            type = OrderBlockType.BREAKER_BLOCK,
            simpleAnalogy = "Un mur (OB) censé soutenir le prix est fracassé après un piège au-dessus du sommet. Quand le prix revient taper ce même mur cassé, il repousse désormais dans l'autre sens !",
            definition = "Un Breaker Block est un ancien Order Block qui a ÉCHOUÉ à retenir le prix et a été cassé violemment APRÈS une prise de liquidité (Sweep). Il change alors totalement de polarité.",
            howToSpot = listOf(
                "1. Le prix fait un premier sommet/creux puis un OB classique (ex. OB haussier).",
                "2. Le prix balaye la liquidité (fausse cassure / nouveau plus haut ou plus bas).",
                "3. Une impulsion violente CASSE l'ancien OB dans le sens inverse (CHoCH).",
                "4. Prolongez la zone cassée : elle devient votre Breaker Block."
            ),
            entryRule = "Au premier retest de l'ancien OB cassé (devenu résistance pour un Breaker baissier, ou support pour un Breaker haussier).",
            stopLossRule = "Au-delà de la zone du Breaker (derrière la bougie qui a fait la base).",
            takeProfitRule = "Ciblez le sommet/creux majeur opposé ou la prochaine liquidité.",
            typicalRr = "1:3 à 1:5",
            commonMistake = "Confondre un Breaker avec un simple OB cassé : sans SWEEP préalable avant la cassure, ce n'est pas un vrai Breaker mais un Mitigation Block.",
            diagramLegend = "1: OB initial → 2: Sweep liquidité → 3: Cassure violente (CHoCH) → 4: Retest inversé"
        ),
        OrderBlockGuide(
            id = "ob_mitigation",
            number = 4,
            title = "Mitigation Block",
            shortName = "Mitigation",
            badge = "RETOUR PROPRE",
            tone = AccentTone.BLUE,
            type = OrderBlockType.MITIGATION_BLOCK,
            simpleAnalogy = "Une banque a pris des ordres qui sont maintenant perdants après un retournement. Elle ramène brièvement le prix sur son point d'entrée pour « couper à zéro » (mitiger) avant de relancer le vrai mouvement.",
            definition = "Semblable au Breaker Block, mais SANS prise de liquidité préalable : le deuxième sommet reste plus bas que le premier (ou le deuxième creux plus haut) avant de casser la structure.",
            howToSpot = listOf(
                "1. Le prix forme un creux/OB haussier puis échoue à faire un nouveau sommet (sommet plus bas).",
                "2. Le prix casse franchement le creux précédent vers le bas (CHoCH).",
                "3. Aucun sweep au-dessus du sommet précédent n'a eu lieu.",
                "4. Le prix revient exactement sur la zone du dernier OB cassé avant de chuter."
            ),
            entryRule = "Sur le retest de la zone de mitigation (souvent confluente avec un FVG M15).",
            stopLossRule = "Juste au-dessus de la mèche du sommet échoué (plus bas que le premier).",
            takeProfitRule = "Prochaine zone de demande / support H1.",
            typicalRr = "1:2 à 1:3.5",
            commonMistake = "Attendre trop longtemps une entrée au sommet : les Mitigation Blocks réagissent souvent très vite sur la première bordure.",
            diagramLegend = "1: Sommet 1 → 2: Échec (Lower High, pas de sweep) → 3: Cassure → 4: Retest Mitigation"
        ),
        OrderBlockGuide(
            id = "ob_rejection",
            number = 5,
            title = "Rejection Block",
            shortName = "Rejection Block",
            badge = "LONGUE MÈCHE",
            tone = AccentTone.RED,
            type = OrderBlockType.REJECTION_BLOCK,
            simpleAnalogy = "Les acheteurs et vendeurs se battent violemment sur un prix : la longue mèche montre qu'un camp a jeté un immense seau d'eau sur l'autre. Le prix revient tester cette mèche avant d'accélérer.",
            definition = "Un bloc formé autour d'une bougie possédant une TRÈS LONGUE mèche de rejet (souvent un Marteau, une Étoile filante ou un Sweep brutal). La zone s'étire du bout de la mèche jusqu'au début du corps.",
            howToSpot = listOf(
                "1. Repérez une bougie avec une longue mèche (≥ 2× la taille du corps).",
                "2. Cette mèche doit balayer un niveau clé (Asian High/Low, chiffre rond 2650 $).",
                "3. Tracez le rectangle ENTRE le corps de la bougie et l'extrémité de la mèche.",
                "4. Attendez un retour dans les 50 % de la mèche pour entrer."
            ),
            entryRule = "Entrée au milieu de la longue mèche (niveau 50 % de rejet) avec confirmation LTF (M5/M1).",
            stopLossRule = "Juste au bout de la mèche extrême (SL très serré sur XAUUSD).",
            takeProfitRule = "Opposite Liquidity ou prochain OB H1.",
            typicalRr = "1:3 à 1:6",
            commonMistake = "Prendre une petite mèche anodine en plein range calme : un vrai Rejection Block apparaît sur un niveau liquide lors d'une session active (Londres/NY).",
            diagramLegend = "1: Sweep violent → 2: Longue mèche (zone rejet) → 3: Retest 50% mèche → 4: Départ"
        ),
        OrderBlockGuide(
            id = "ob_propulsion",
            number = 6,
            title = "Propulsion Block",
            shortName = "Propulsion",
            badge = "TRÈS PUISSANT",
            tone = AccentTone.GREEN,
            type = OrderBlockType.PROPULSION_BLOCK,
            simpleAnalogy = "Imaginez une fusée à deux étages : le premier étage (OB 1) fait décoller le prix, et au lieu de redescendre au sol, le prix recharge du carburant sur un deuxième petit bloc (OB 2) juste au-dessus pour accélérer encore plus !",
            definition = "C'est une bougie d'Order Block (OB 2) qui se pose et rebondit directement DANS la zone d'un précédent Order Block (OB 1), avant de propulser le prix violemment.",
            howToSpot = listOf(
                "1. Identifiez d'abord un premier Order Block solide (OB 1).",
                "2. Lors du retour, une nouvelle bougie contraire (OB 2) touche OB 1 sans casser sous ses 50 %.",
                "3. Une grande bougie explosive part immédiatement depuis OB 2.",
                "4. C'est ce nouvel OB 2 qui devient la zone de propulsion à très haute probabilité."
            ),
            entryRule = "Entrée agressive sur le haut d'OB 2 lors du micro-retest (le prix ne redescend presque jamais plus bas).",
            stopLossRule = "Sous les 50 % d'OB 2 (ou sous le bas d'OB 1 pour plus de sécurité).",
            takeProfitRule = "Extension de tendance / nouveau sommet historique sur l'or.",
            typicalRr = "1:3 à 1:5",
            commonMistake = "Attendre le retour tout en bas d'OB 1 alors que l'élan est déjà très fort : dans une tendance verticale sur XAUUSD, on manque souvent le train sans utiliser OB 2.",
            diagramLegend = "OB 1 (Base) → Retour sur OB 1 → OB 2 (Propulsion) → Accélération explosive"
        )
    )

    val validVsFakeObRules: List<Triple<String, String, String>> = listOf(
        Triple("Cassure de structure", "Aucune cassure (reste dans le range)", "Casse franchement un sommet/creux (BOS / CHoCH)"),
        Triple("Imbalance (FVG)", "Bougies collées et lentes", "Grand départ laissant un FVG clair"),
        Triple("Liquidité", "Pas de balayage avant la bougie", "Précédé d'un Liquidity Sweep (Equal Highs/Lows)"),
        Triple("Zone de prix (Fibo)", "En Premium pour acheter (trop cher)", "En Discount (< 50 %) pour acheter / Premium (> 50 %) pour vendre")
    )

    val smcConcepts: List<StrategyConcept> = listOf(
        StrategyConcept(
            id = "smc_structure",
            badge = "STRUCTURE",
            title = "BOS & CHoCH (Structure de marché)",
            explanation = "En Smart Money Concepts (SMC), le prix bouge par cassures de structure. Comprendre qui contrôle le marché (acheteurs ou vendeurs) évite de trader à contre-courant.",
            keyPoints = listOf(
                "BOS (Break of Structure) : cassure d'un sommet (en hausse) ou d'un creux (en baisse) qui CONFIRME la continuation de la tendance.",
                "CHoCH (Change of Character) : première cassure du dernier creux/sommet opposé qui ALERTE d'un possible retournement.",
                "Règle d'or : privilégiez une clôture franche du corps de bougie (pas juste une mèche) pour valider un vrai BOS."
            ),
            xauTip = "Sur XAUUSD, repérez le BOS en H4/H1 pour le sens général, puis attendez le CHoCH en M15/M5 pour votre entrée.",
            tone = AccentTone.BLUE,
            smcKind = SmcDiagramKind.STRUCTURE_BOS_CHOCH
        ),
        StrategyConcept(
            id = "smc_liquidity",
            badge = "LIQUIDITÉ",
            title = "Liquidity Sweep (Chasse aux stops)",
            explanation = "Les grandes institutions ont besoin de liquidité pour remplir leurs gros ordres. Elles poussent souvent le prix au-dessus des sommets égaux ou sous les creux égaux où se cachent les Stop-Loss des particuliers.",
            keyPoints = listOf(
                "Buy-Side Liquidity (BSL) : ordres stops regroupés au-dessus des anciens sommets (Equal Highs).",
                "Sell-Side Liquidity (SSL) : ordres stops regroupés sous les anciens creux (Equal Lows).",
                "Liquidity Sweep : une longue mèche balaye le niveau, déclenche les stops puis réintègre rapidement la zone."
            ),
            xauTip = "L'or adore balayer le plus haut ou plus bas de la session asiatique (Asian High/Low) à l'ouverture de Londres ou New York.",
            tone = AccentTone.RED,
            smcKind = SmcDiagramKind.LIQUIDITY_SWEEP
        ),
        StrategyConcept(
            id = "smc_ob_fvg",
            badge = "EXÉCUTION",
            title = "Order Block (OB) & Fair Value Gap (FVG)",
            explanation = "Une fois la liquidité prise, le prix accélère violemment (Displacement) en laissant deux empreintes institutionnelles exploitables pour entrer avec un excellent R:R.",
            keyPoints = listOf(
                "Order Block (OB) : dernière bougie contraire (rouge avant forte hausse / verte avant forte baisse) à l'origine du mouvement impulsif qui a cassé la structure.",
                "Fair Value Gap (FVG / Imbalance) : vide entre la mèche de la bougie 1 et la mèche de la bougie 3 créé par une grosse bougie 2 impulsive.",
                "Entrée optimale : attendez le retour du prix (mitigation) dans le FVG ou l'OB plutôt que d'acheter au sommet."
            ),
            xauTip = "Consultez l'onglet « Order Blocks » ci-dessus pour voir les 6 types d'OB illustrés bougie par bougie !",
            tone = AccentTone.GREEN,
            smcKind = SmcDiagramKind.ORDER_BLOCK_FVG
        ),
        StrategyConcept(
            id = "smc_pd",
            badge = "VALORISATION",
            title = "Zones Premium vs Discount (50 %)",
            explanation = "Un trader institutionnel n'achète jamais trop cher et ne vend jamais trop bas. On trace Fibonacci sur l'impulsion récente pour diviser la jambe en deux.",
            keyPoints = listOf(
                "Zone Discount (sous 50 %) : prix « en solde » → cherchez UNIQUEMENT des achats (BUY) sur un OB/FVG haussier.",
                "Zone Premium (au-dessus de 50 %) : prix « cher » → cherchez UNIQUEMENT des ventes (SELL) sur un OB/FVG baissier.",
                "OTE (Optimal Trade Entry) : la poche de retracement entre 0.618 et 0.786 est la zone préférée des traders SMC."
            ),
            xauTip = "Tracez Fibonacci du creux protégé au sommet de l'impulsion H1 sur l'or pour filtrer les faux Order Blocks en zone chère.",
            tone = AccentTone.BLUE,
            smcKind = SmcDiagramKind.PREMIUM_DISCOUNT
        )
    )

    val smcPlaybook: List<StrategyPlaybookStep> = listOf(
        StrategyPlaybookStep(1, "Biais HTF (D1 / H4)", "Identifiez la tendance via le dernier BOS et repérez la prochaine liquidité majeure (BSL ou SSL).", AccentTone.BLUE),
        StrategyPlaybookStep(2, "Zone Discount ou Premium", "Ne cherchez des achats qu'en Discount (< 50 %) et des ventes qu'en Premium (> 50 %).", AccentTone.BLUE),
        StrategyPlaybookStep(3, "Prise de liquidité (Sweep)", "Attendez que XAUUSD balaye un sommet/creux clé ou le High/Low asiatique.", AccentTone.RED),
        StrategyPlaybookStep(4, "CHoCH + Displacement", "Attendez une cassure nette avec FVG et Order Block valide en M15 ou M5.", AccentTone.GREEN),
        StrategyPlaybookStep(5, "Mitigation & Ciblage", "Entrez sur le retest OB/FVG (ou Breaker/Rejection), SL derrière la mèche, TP sur la liquidité opposée.", AccentTone.GREEN)
    )

    val sndConcepts: List<StrategyConcept> = listOf(
        StrategyConcept(
            id = "snd_dbr",
            badge = "RETOURNEMENT +",
            title = "DBR — Drop Base Rally (Demande)",
            explanation = "Le prix chute (Drop), hésite brièvement dans une petite base serrée (Base), puis explose violemment à la hausse (Rally). Cela crée une zone de Demande (achat).",
            keyPoints = listOf(
                "Tracez la zone entre le plus bas de la base et le haut du corps des bougies de la base.",
                "Plus le départ haussier (Rally) est rapide avec de grandes bougies vertes, plus les acheteurs institutionnels sont puissants.",
                "Attendez que le prix revienne toucher cette zone fraîche pour acheter le rebond."
            ),
            xauTip = "Très puissant sur XAUUSD autour des niveaux ronds (2600 $, 2650 $) à l'ouverture de Londres.",
            tone = AccentTone.GREEN,
            sndKind = SndFormationKind.DBR
        ),
        StrategyConcept(
            id = "snd_rbr",
            badge = "CONTINUATION +",
            title = "RBR — Rally Base Rally (Demande)",
            explanation = "Dans une tendance haussière déjà lancée, le prix marque une petite pause (Base) pour reprendre des ordres d'achat avant de poursuivre son ascension.",
            keyPoints = listOf(
                "Sert à rejoindre une forte tendance XAUUSD sans courir après le prix (anti-FOMO).",
                "Vérifiez que la base ne contient que 1 à 3 petites bougies maximum.",
                "Invalidez la zone si le prix clôture nettement en dessous."
            ),
            xauTip = "Idéal en H1/M15 pendant une tendance haussière portée par un dollar (DXY) faible.",
            tone = AccentTone.GREEN,
            sndKind = SndFormationKind.RBR
        ),
        StrategyConcept(
            id = "snd_rbd",
            badge = "RETOURNEMENT −",
            title = "RBD — Rally Base Drop (Offre)",
            explanation = "Le prix monte (Rally), forme une base de distribution (Base), puis chute brutalement (Drop). Cela crée une zone d'Offre (Supply / vente).",
            keyPoints = listOf(
                "Marque souvent la fin d'une impulsion haussière sur une résistance majeure.",
                "Un départ rouge brutal avec FVG prouve la présence massive de vendeurs.",
                "Placez le Stop-Loss légèrement au-dessus de la mèche haute de la base."
            ),
            xauTip = "Repérez les RBD créés juste après un pic de nouvelle économique américaine sur l'or.",
            tone = AccentTone.RED,
            sndKind = SndFormationKind.RBD
        ),
        StrategyConcept(
            id = "snd_dbd",
            badge = "CONTINUATION −",
            title = "DBD — Drop Base Drop (Offre)",
            explanation = "Pendant une tendance baissière, les vendeurs font une courte pause (Base) avant de relancer la baisse violemment (Drop).",
            keyPoints = listOf(
                "Permet de vendre les replis proprement en suivant le flux baissier.",
                "Les zones d'offre alignées avec la tendance D1/H4 ont un taux de réussite bien supérieur.",
                "Évitez une zone qui a déjà été testée 2 ou 3 fois (elle s'épuise)."
            ),
            xauTip = "Placez votre Take-Profit sur la première zone de Demande fraîche en dessous pour sécuriser le R:R.",
            tone = AccentTone.RED,
            sndKind = SndFormationKind.DBD
        )
    )

    val sndQualityCriteria: List<String> = listOf(
        "Zone Fraîche (Unmitigated) : jamais retouchée depuis sa création.",
        "Départ explosif (Imbalance) : 1 à 2 grandes bougies impulsives quittent la base.",
        "Base propre et courte : 1 à 4 petites bougies (évitez les longs ranges confus).",
        "Cassure de structure (BOS) : le départ casse un ancien sommet/creux significatif.",
        "Marge de profit (R:R) : la zone opposée est suffisamment loin (≥ 1:2)."
    )

    val srVsSndComparison: List<Triple<String, String, String>> = listOf(
        Triple("Nombre de touches", "Plus un niveau est touché, plus il semble fort.", "Plus une zone est fraîche (1er retour), plus elle est forte."),
        Triple("Origine", "Dessiné à partir de sommets/creux visibles.", "Repéré par une base suivie d'un départ explosif (déséquilibre)."),
        Triple("Précision du SL", "Souvent large et sujet aux mèches.", "Plus fin : juste derrière la mèche de la base.")
    )
}
