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
            xauTip = "Un OB combiné à un FVG juste après un Liquidity Sweep offre souvent des ratios R:R de 1:3 à 1:5 sur XAUUSD.",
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
        StrategyPlaybookStep(5, "Mitigation & Ciblage", "Entrez sur le retest OB/FVG, SL derrière la mèche du sweep, TP sur la liquidité opposée.", AccentTone.GREEN)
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
