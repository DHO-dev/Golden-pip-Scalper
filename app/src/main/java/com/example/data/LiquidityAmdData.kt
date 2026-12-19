package com.example.data

enum class LiquidityAmdDiagramType {
    BSL_SSL_EQUAL,
    INDUCEMENT_IDM,
    TRENDLINE_LIQUIDITY,
    SESSION_ASIAN_PDH,
    INTERNAL_EXTERNAL,
    AMD_BULLISH,
    AMD_BEARISH
}

data class LiquidityAmdGuide(
    val id: String,
    val number: Int,
    val category: String, // "LIQUIDITY", "AMD"
    val title: String,
    val badge: String,
    val tone: AccentTone,
    val type: LiquidityAmdDiagramType,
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

data class AmdSessionPhase(
    val letter: String,
    val title: String,
    val gmtWindow: String,
    val detail: String,
    val tone: AccentTone
)

object LiquidityAmdData {
    val liquidityGuides: List<LiquidityAmdGuide> = listOf(
        LiquidityAmdGuide(
            id = "liq_bsl_ssl",
            number = 1,
            category = "LIQUIDITY",
            title = "BSL & SSL (Equal Highs / Lows)",
            badge = "EQH / EQL",
            tone = AccentTone.RED,
            type = LiquidityAmdDiagramType.BSL_SSL_EQUAL,
            simpleAnalogy = "Quand deux ou trois sommets s'arrêtent au même niveau, tout le monde y place son Stop-Loss juste au-dessus. Pour une banque, c'est un aimant géant rempli de billets : elle vient le toucher avant de repartir !",
            definition = "BSL (Buy-Side Liquidity) désigne les ordres stops acheteurs situés au-dessus de sommets égaux (Equal Highs / EQH). SSL (Sell-Side Liquidity) désigne les ordres stops vendeurs situés sous des creux égaux (Equal Lows / EQL).",
            howToSpot = listOf(
                "1. Repérez au moins 2 sommets presque identiques (double/triple sommet) → zone BSL ($$$).",
                "2. Repérez au moins 2 creux presque identiques (double/triple creux) → zone SSL ($$$).",
                "3. Tracez une ligne horizontale en pointillés avec le symbole $$$ pour ne pas l'oublier.",
                "4. Attendez une longue mèche qui balaye ce niveau puis réintègre rapidement la zone (Sweep)."
            ),
            entryRule = "Ne posez pas de Stop au ras des EQH/EQL : attendez le Sweep + un CHoCH M5/M1 dans le sens opposé.",
            stopLossRule = "Juste au-delà de la pointe de la mèche qui a effectué le balayage (Sweep).",
            takeProfitRule = "La liquidité opposée (ex. sweep de SSL → objectif BSL de l'autre côté du range).",
            typicalRr = "1:3 à 1:5",
            commonMistake = "Penser qu'un double sommet ou double creux est un mur incassable : sur XAUUSD, ces niveaux sont très souvent balayés avant le vrai départ.",
            diagramLegend = "EQH ($$$) = BSL au-dessus • EQL ($$$) = SSL en dessous → Sweep & réintégration"
        ),
        LiquidityAmdGuide(
            id = "liq_inducement",
            number = 2,
            category = "LIQUIDITY",
            title = "Inducement (IDM — L'appât)",
            badge = "PIÈGE DÉBUTANT",
            tone = AccentTone.BLUE,
            type = LiquidityAmdDiagramType.INDUCEMENT_IDM,
            simpleAnalogy = "C'est comme le fromage dans une souricière : le marché montre un petit support évident juste au-dessus du vrai Order Block. Les débutants achètent trop tôt, se font liquider, puis le prix rebondit sur le vrai OB juste dessous !",
            definition = "L'Inducement (IDM) est le premier petit creux (en hausse) ou petit sommet (en baisse) situé juste devant une vraie zone institutionnelle (OB / FVG). Il sert à attirer et piéger les traders impatients.",
            howToSpot = listOf(
                "1. Repérez un BOS récent et identifiez votre vrai Order Block / FVG tout en bas (zone Discount).",
                "2. Regardez le premier petit repli visible juste AU-DESSUS de cet OB : c'est l'IDM.",
                "3. Restez patient : tant que l'IDM n'est pas cassé/balayé, n'achetez PAS.",
                "4. Une fois l'IDM balayé, surveillez la réaction sur le vrai OB / FVG."
            ),
            entryRule = "Entrez uniquement APRÈS le balayage de l'IDM, lorsque le prix touche l'OB/FVG inférieur avec rejet.",
            stopLossRule = "Sous la mèche basse du vrai Order Block (en dessous de l'IDM).",
            takeProfitRule = "Ancien sommet (BOS) ou prochaine liquidité HTF.",
            typicalRr = "1:3.5 à 1:6",
            commonMistake = "Acheter dès le premier petit creux sans vérifier s'il existe un OB/FVG vierge plus bas : vous devenez alors vous-même la liquidité !",
            diagramLegend = "1: BOS → 2: IDM (faux creux appât) → 3: Sweep de l'IDM → 4: Rebond sur le VRAI OB"
        ),
        LiquidityAmdGuide(
            id = "liq_trendline",
            number = 3,
            category = "LIQUIDITY",
            title = "Trendline Liquidity (Oblique)",
            badge = "COMPRESSION",
            tone = AccentTone.RED,
            type = LiquidityAmdDiagramType.TRENDLINE_LIQUIDITY,
            simpleAnalogy = "Quand 3 ou 4 rebonds alignés forment une jolie diagonale, tous les traders particuliers tracent la même ligne de tendance et cachent leurs stops juste dessous. Les banques la percent d'un coup pour faire le plein !",
            definition = "Liquidité accumulée le long d'une droite de tendance diagonale (au moins 3 touches propres). Les institutions cassent souvent cette oblique violemment pour activer la cascade de Stop-Loss avant de reprendre la vraie direction.",
            howToSpot = listOf(
                "1. Repérez une oblique haussière (ou baissière) très « propre » touchée 3 fois ou plus.",
                "2. Regardez s'il y a un OB/FVG vierge ou de la liquidité cachée juste derrière cette ligne.",
                "3. Attendez la grande bougie qui transperce l'oblique et liquide les stops.",
                "4. Cherchez un retournement rapide (CHoCH) juste après le nettoyage de la droite."
            ),
            entryRule = "Achat (ou vente) après la cassure-piège de la trendline et retour dans un OB/FVG + réintégration.",
            stopLossRule = "Derrière la mèche extrême qui a liquidé la trendline.",
            takeProfitRule = "Le sommet de départ de la trendline (souvent tout avalé d'un coup !).",
            typicalRr = "1:3 à 1:5",
            commonMistake = "Continuer d'acheter la 4e ou 5e touche d'une ligne de tendance alors que le prix compresse de plus en plus faiblement.",
            diagramLegend = "Touches 1, 2, 3 (stops accumulés) → Cassure rapide (Sweep) → Rebond sur OB → Explosion"
        ),
        LiquidityAmdGuide(
            id = "liq_session",
            number = 4,
            category = "LIQUIDITY",
            title = "Asian High/Low & PDH / PDL",
            badge = "HORAIRES OR",
            tone = AccentTone.GREEN,
            type = LiquidityAmdDiagramType.SESSION_ASIAN_PDH,
            simpleAnalogy = "Chaque nuit, l'or dort dans un petit couloir (session asiatique). Au réveil de Londres ou New York, le marché sort la tête d'un côté pour attraper les stops de la nuit, puis file souvent vers l'autre côté toute la journée !",
            definition = "Niveaux de liquidité temporels majeurs sur XAUUSD : Asian High / Asian Low (range 00h–07h GMT) et PDH / PDL (Previous Day High / Low — plus haut et plus bas de la veille).",
            howToSpot = listOf(
                "1. Encadrez chaque matin le plus haut et le plus bas de la session Asie (00h–07h GMT).",
                "2. Tracez aussi deux lignes horizontales : PDH (sommet d'hier) et PDL (creux d'hier).",
                "3. À l'ouverture de Londres (07h–10h) ou NY (13h–15h), observez quel bord est balayé en premier.",
                "4. Si la mèche réintègre vite le range avec un CHoCH M5 → visez le bord opposé !"
            ),
            entryRule = "Entrée en réintégration après le Sweep d'un Asian Low/High ou PDL/PDH + CHoCH M5/M1.",
            stopLossRule = "Au-delà de la mèche qui a dépassé le niveau de session.",
            takeProfitRule = "Asian High si le Low a été balayé (ou PDH/PDL opposé).",
            typicalRr = "1:2.5 à 1:4.5",
            commonMistake = "Trader la cassure d'Asie sans attendre la clôture de réintégration : 7 fois sur 10 sur l'or, la 1re sortie est une fausse cassure.",
            diagramLegend = "Range Asie (00h–07h) → Londres balaye Asian Low → Réintégration + CHoCH → Cible Asian High"
        ),
        LiquidityAmdGuide(
            id = "liq_erl_irl",
            number = 5,
            category = "LIQUIDITY",
            title = "Liquidité Interne (IRL) ↔ Externe (ERL)",
            badge = "Boussole SMC",
            tone = AccentTone.BLUE,
            type = LiquidityAmdDiagramType.INTERNAL_EXTERNAL,
            simpleAnalogy = "Le marché fonctionne comme une navette qui fait des allers-retours entre deux gares : il va chercher du carburant à l'intérieur du range (FVG/OB = IRL), puis fonce vers la sortie à l'extérieur (sommet/creux = ERL) !",
            definition = "Le cycle universel du prix en SMC : le marché alterne sans cesse entre la liquidité externe (ERL = sommets et creux majeurs / Swing High & Low) et la liquidité interne (IRL = FVG ou Order Blocks situés à l'intérieur de la jambe).",
            howToSpot = listOf(
                "1. Repérez la jambe de tendance actuelle (entre un creux majeur et un sommet majeur = ERL).",
                "2. Si le prix vient de balayer un sommet externe (ERL) → attendez un repli vers un FVG/OB interne (IRL).",
                "3. Si le prix vient de réagir sur un FVG interne (IRL) → visez le sommet/creux externe (ERL).",
                "4. Règle simple : IRL → ERL → IRL → ERL en boucle !"
            ),
            entryRule = "Entrez depuis l'IRL (FVG/OB en zone Discount/Premium) dans le sens de la tendance HTF.",
            stopLossRule = "Derrière l'OB / FVG interne (ou le creux protégé).",
            takeProfitRule = "Toujours la prochaine liquidité externe (ERL = ancien Swing High ou Low).",
            typicalRr = "1:2.5 à 1:4",
            commonMistake = "Essayer d'acheter juste après un énorme Sweep externe (ERL) alors que le prix a justement besoin de redescendre vers son FVG interne (IRL).",
            diagramLegend = "ERL (Swing High/Low externe) ↔ IRL (FVG/OB interne) : le prix alterne toujours !"
        )
    )

    val amdGuides: List<LiquidityAmdGuide> = listOf(
        LiquidityAmdGuide(
            id = "amd_bullish",
            number = 1,
            category = "AMD",
            title = "AMD Haussier (PO3 Bullish)",
            badge = "POWER OF 3 +",
            tone = AccentTone.GREEN,
            type = LiquidityAmdDiagramType.AMD_BULLISH,
            simpleAnalogy = "C'est le tour de magie classique des grandes banques en 3 actes : (A) elles préparent le terrain en silence dans un petit range, (M) elles font semblant de casser vers le bas pour piéger les vendeurs (Judas Swing), puis (D) elles font exploser l'or vers le haut !",
            definition = "Le modèle AMD (Accumulation – Manipulation – Distribution), aussi appelé Power of Three (PO3), décrit la formation typique d'une bougie journalière haussière : Ouverture → fausse baisse (mèche basse) → forte hausse → Clôture haute.",
            howToSpot = listOf(
                "1. ACCUMULATION (A) : range serré et plat pendant la session asiatique (00h–07h GMT).",
                "2. MANIPULATION (M) : faux mouvement baissier (« Judas Swing ») à Londres ou début NY qui balaye le bas du range (SSL).",
                "3. Vérifiez que le prix réintègre rapidement le range en formant un CHoCH + FVG haussier.",
                "4. DISTRIBUTION (D) : véritable impulsion haussière qui emmène le prix vers la liquidité haute (BSL / PDH)."
            ),
            entryRule = "Achat après la Manipulation (Judas Swing) sur le retour dans le FVG/OB haussier qui suit le CHoCH.",
            stopLossRule = "Sous la pointe de la mèche basse de Manipulation (le « Low of the Day »).",
            takeProfitRule = "Asian High (TP1) puis liquidité majeure H1/H4 ou PDH (TP2).",
            typicalRr = "1:3 à 1:5.5",
            commonMistake = "Vendre dans la phase de Manipulation (Judas Swing) en croyant à une vraie cassure baissière ! Attendez toujours la réintégration.",
            diagramLegend = "A: Range Asie → M: Judas Swing (Sweep bas) → D: Vraie explosion haussière (TP BSL)"
        ),
        LiquidityAmdGuide(
            id = "amd_bearish",
            number = 2,
            category = "AMD",
            title = "AMD Baissier (PO3 Bearish)",
            badge = "POWER OF 3 −",
            tone = AccentTone.RED,
            type = LiquidityAmdDiagramType.AMD_BEARISH,
            simpleAnalogy = "Le miroir exact : les banques accumulent tranquillement, font un faux départ haussier brutal vers le ciel pour piéger les acheteurs FOMO et toucher les stops hauts, puis larguent le prix violemment vers le bas !",
            definition = "Le cycle AMD baissier correspond à une bougie journalière rouge idéale : Accumulation (Asie) → Manipulation haussière (mèche haute / High of the Day) → Distribution baissière vers les objectifs SSL / PDL.",
            howToSpot = listOf(
                "1. Biais HTF baissier (D1/H4) confirmé avant de chercher le modèle.",
                "2. ACCUMULATION (A) : consolidation calme pendant l'Asie.",
                "3. MANIPULATION (M) : spike haussier piégeux balayant l'Asian High ou le PDH (Judas Swing).",
                "4. DISTRIBUTION (D) : chute rapide cassant le creux interne (CHoCH + FVG baissier) vers le bas."
            ),
            entryRule = "Vente sur le retest du FVG / OB baissier (ou Breaker) créé juste après le Judas Swing haussier.",
            stopLossRule = "Au-dessus de la mèche haute de Manipulation (le « High of the Day »).",
            takeProfitRule = "Asian Low (TP1) puis PDL / SSL majeure (TP2).",
            typicalRr = "1:3 à 1:5.5",
            commonMistake = "Acheter le spike haussier de Londres sans vérifier le biais H4/D1 : c'est souvent la mèche haute de la journée !",
            diagramLegend = "A: Range Asie → M: Judas Swing (Sweep haut) → D: Vraie chute baissière (TP SSL)"
        )
    )

    val amdSessionsTimeline: List<AmdSessionPhase> = listOf(
        AmdSessionPhase(
            letter = "A",
            title = "Accumulation",
            gmtWindow = "00h – 07h GMT (Asie)",
            detail = "Volume calme, range serré. Tracez simplement Asian High & Asian Low (ne tradez pas).",
            tone = AccentTone.BLUE
        ),
        AmdSessionPhase(
            letter = "M",
            title = "Manipulation",
            gmtWindow = "07h – 10h / 13h GMT",
            detail = "Judas Swing : fausse cassure rapide d'un bord du range pour balayer les stops (BSL ou SSL).",
            tone = AccentTone.RED
        ),
        AmdSessionPhase(
            letter = "D",
            title = "Distribution",
            gmtWindow = "09h – 17h GMT (LDN/NY)",
            detail = "Vrai mouvement directionnel de la journée vers la liquidité opposée (CHoCH + FVG).",
            tone = AccentTone.GREEN
        )
    )

    val sweepVsBreakoutRules: List<Triple<String, String, String>> = listOf(
        Triple("Clôture de bougie", "Corps plein qui clôture LOIN au-delà du niveau", "Longue mèche puis clôture DE RETOUR dans le range"),
        Triple("Réaction immédiate", "Le prix reste dehors et consolide (vrai BOS)", "CHoCH brutal + FVG dans le sens inverse"),
        Triple("Timing (XAUUSD)", "Milieu de tendance avec fort volume macro", "Ouverture Londres / NY juste après le range Asie"),
        Triple("Votre action", "Attendre un repli (RBR / DBD) pour suivre", "Entrer en sens inverse au retest du FVG / OB")
    )
}
