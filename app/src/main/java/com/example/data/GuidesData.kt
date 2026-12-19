package com.example.data

object GuidesData {
    val xauSessions: List<XauSessionInfo> = listOf(
        XauSessionInfo(
            name = "Asie (Tokyo / Sydney)",
            hoursGmt = "00:00 – 07:00 GMT",
            startHour = 0f,
            endHour = 7f,
            volatilityLevel = "Calme / Range",
            tone = AccentTone.BLUE,
            advice = "Idéale pour repérer le range du jour (plus haut / plus bas asiatique) avant l'arrivée de Londres."
        ),
        XauSessionInfo(
            name = "Londres (Europe)",
            hoursGmt = "07:00 – 13:00 GMT",
            startHour = 7f,
            endHour = 13f,
            volatilityLevel = "Modérée à forte",
            tone = AccentTone.GREEN,
            advice = "Souvent la session de lancement de tendance : surveillez les cassures du range asiatique."
        ),
        XauSessionInfo(
            name = "Chevauchement Londres–NY",
            hoursGmt = "13:00 – 16:00 GMT",
            startHour = 13f,
            endHour = 16f,
            volatilityLevel = "Maximale (Peak)",
            tone = AccentTone.RED,
            advice = "Meilleure liquidité mais aussi plus de pièges (news US à 13h30/14h30 GMT). Exigez un SL adapté !"
        ),
        XauSessionInfo(
            name = "New York (fin de journée)",
            hoursGmt = "16:00 – 21:00 GMT",
            startHour = 16f,
            endHour = 21f,
            volatilityLevel = "Modérée à décroissante",
            tone = AccentTone.BLUE,
            advice = "Prises de bénéfices et ralentissement après 19h GMT. Évitez d'ouvrir de nouveaux trades tardifs."
        )
    )

    val macroFactors: List<MacroFactor> = listOf(
        MacroFactor(
            title = "Indice du Dollar (DXY)",
            symbol = "DXY",
            correlation = "Inverse (−)",
            isInverse = true,
            explanation = "Quand le dollar s'affaiblit, l'or devient moins cher pour les acheteurs étrangers : XAUUSD tend à monter."
        ),
        MacroFactor(
            title = "Taux de la Fed & US10Y",
            symbol = "US10Y",
            correlation = "Inverse (−)",
            isInverse = true,
            explanation = "Des rendements obligataires élevés concurrencent l'or (qui ne verse pas d'intérêt). Une baisse des taux favorise l'or."
        ),
        MacroFactor(
            title = "Inflation & CPI",
            symbol = "CPI",
            correlation = "Nuancée (+ / −)",
            isInverse = false,
            explanation = "À long terme l'or protège contre l'inflation, mais à court terme un CPI trop fort peut faire monter le dollar et freiner l'or."
        ),
        MacroFactor(
            title = "Emploi US (NFP)",
            symbol = "NFP",
            correlation = "Forte volatilité",
            isInverse = true,
            explanation = "Publié le 1er vendredi du mois : génère des mouvements de 15 $ à 40 $ en quelques minutes sur XAUUSD."
        ),
        MacroFactor(
            title = "Tensions géopolitiques",
            symbol = "RISK",
            correlation = "Positive (+)",
            isInverse = false,
            explanation = "En période de crise, guerre ou panique bancaire, les investisseurs se réfugient vers l'or physique et XAUUSD."
        )
    )

    val mt5Steps: List<GuideStep> = listOf(
        GuideStep(
            number = 1,
            title = "Installer & Connecter son compte",
            subtitle = "Commencez TOUJOURS par un compte démo",
            explanation = "MetaTrader 5 (MT5) est l'application d'exécution la plus utilisée pour trader XAUUSD sur mobile et ordinateur.",
            actions = listOf(
                "Ouvrez le menu (≡) → « Gérer les comptes » → appuyez sur « + ».",
                "Tapez le nom de votre courtier (broker) puis sélectionnez le serveur Démo indiqué dans votre email.",
                "Entrez votre identifiant (Login) et mot de passe, puis vérifiez que les cotations bougent."
            ),
            proTip = "Choisissez un solde démo identique à votre futur capital réel (ex. 500 $ ou 1 000 $) pour des réflexes réalistes.",
            tone = AccentTone.BLUE
        ),
        GuideStep(
            number = 2,
            title = "Ajouter & Configurer XAUUSD",
            subtitle = "Personnaliser le graphique en mode sombre propre",
            explanation = "Par défaut, l'or n'est pas toujours visible dans la liste des cotations.",
            actions = listOf(
                "Onglet « Cotations » → icône « + » → recherchez « XAUUSD » (parfois nommé GOLD).",
                "Maintenez XAUUSD → « Graphique » pour l'afficher.",
                "Paramètres du graphique : passez en « Chandeliers », fond sombre, bougies haussières VERTES et baissières ROUGES."
            ),
            proTip = "Activez la ligne « Ask » dans les paramètres graphiques pour visualiser exactement le spread sur XAUUSD.",
            tone = AccentTone.GREEN
        ),
        GuideStep(
            number = 3,
            title = "Comprendre les 5 onglets de MT5",
            subtitle = "Navigation rapide pendant une session",
            explanation = "Chaque onglet a une fonction unique pour garder votre exécution fluide et sans panique.",
            actions = listOf(
                "Cotations : prix Bid/Ask en direct et spread de chaque actif.",
                "Graphique : vue rapide du prix, changement de timeframe (M5, M15, H1, H4, D1).",
                "Trade : solde, équité, marge libre, niveau de marge et positions ouvertes.",
                "Historique : tous vos trades clôturés (gains, pertes, swaps, commissions).",
                "Messages : alertes du serveur et confirmations techniques."
            ),
            proTip = "Évitez de laisser l'onglet Trade ouvert en permanence : fixez votre SL/TP et analysez le résultat après clôture.",
            tone = AccentTone.BLUE
        ),
        GuideStep(
            number = 4,
            title = "Placer un ordre XAUUSD sans erreur",
            subtitle = "Volume, Stop-Loss, Take-Profit & Type d'ordre",
            explanation = "C'est l'étape la plus critique : une seconde d'inattention sur la taille de lot peut coûter cher.",
            actions = listOf(
                "Depuis le graphique XAUUSD, appuyez sur le bouton « + » (Nouvel ordre).",
                "Choisissez le type : « Exécution au marché » ou ordre différé (Buy/Sell Limit, Buy/Sell Stop).",
                "Réglez le VOLUME exact calculé avant (ex. 0.01 lot — vérifiez deux fois la décimale !).",
                "Saisissez le prix EXACT du Stop-Loss (colonne rouge) et du Take-Profit (colonne verte).",
                "Vérifiez la direction (BUY en bleu/vert ou SELL en rouge) puis validez."
            ),
            proTip = "Utilisez notre simulateur MT5 interactif en bas de cet onglet pour vous entraîner sans aucun risque !",
            warning = "Ne cliquez JAMAIS sur BUY/SELL sans avoir saisi votre Stop-Loss et vérifié le lot (0.01 vs 0.10).",
            tone = AccentTone.RED
        ),
        GuideStep(
            number = 5,
            title = "Gérer une position ouverte",
            subtitle = "Modifier, sécuriser (Break-Even) & clôturer",
            explanation = "Une fois le trade lancé, MT5 vous offre trois gestions propres pour appliquer votre plan.",
            actions = listOf(
                "Maintenez la position dans l'onglet « Trade » → « Modifier la position » pour ajuster SL/TP.",
                "Break-Even (BE) : dès que le prix a parcouru +1R, déplacez le SL sur votre prix d'entrée.",
                "Clôture partielle : sélectionnez « Clôturer » → réduisez le volume (ex. 0.02 → fermer 0.01) pour encaisser la moitié."
            ),
            proTip = "Sur XAUUSD, laissez respirer le trade au-dessus du spread avant de déplacer le SL à Break-Even.",
            tone = AccentTone.GREEN
        )
    )

    val freeChartSteps: List<GuideStep> = listOf(
        GuideStep(
            number = 1,
            title = "Configurer son Free Chart (TradingView)",
            subtitle = "Un espace d'analyse sombre, lisible et gratuit",
            explanation = "Les plateformes « Free Chart » comme TradingView offrent des outils de dessin nettement plus fluides que MT5 pour lire XAUUSD.",
            actions = listOf(
                "Recherchez le symbole « OANDA:XAUUSD » ou « FOREXCOM:XAUUSD » (flux très proche des brokers MT5).",
                "Passez l'interface en mode sombre : fond bleu nuit/noir, bougies vertes (#10B981) et rouges (#EF4444).",
                "Masquez la grille inutile pour ne voir que le prix et vos zones clés."
            ),
            proTip = "Créez une Watchlist gratuite minimaliste : XAUUSD, DXY (Dollar Index) et US10Y (Rendements US).",
            tone = AccentTone.BLUE
        ),
        GuideStep(
            number = 2,
            title = "Maîtriser le Multi-Timeframe",
            subtitle = "Du macro au micro en 3 unités de temps",
            explanation = "Ne prenez jamais une décision en ne regardant qu'une seule unité de temps (ex. M1 ou M5).",
            actions = listOf(
                "D1 / H4 (Biais global) : identifiez la tendance principale et les gros supports/résistances.",
                "H1 (Zone d'action) : tracez la zone précise où vous attendez une réaction du prix.",
                "M15 / M5 (Déclencheur) : attendez un chandelier de confirmation (marteau, avalement, cassure + retest)."
            ),
            proTip = "Si H4 est haussier et M15 est baissier, privilégiez la patience pour acheter le repli plutôt que vendre contre-tendance.",
            tone = AccentTone.GREEN
        ),
        GuideStep(
            number = 3,
            title = "Les 4 outils de dessin indispensables",
            subtitle = "Épurez votre graphique pour décider plus vite",
            explanation = "Inutile d'utiliser 20 outils : ces 4 classiques suffisent pour structurer XAUUSD proprement.",
            actions = listOf(
                "Rectangle : idéal pour tracer des ZONES de support/résistance (plutôt qu'une simple ligne).",
                "Ligne de tendance : relie au moins 2 à 3 creux ou sommets nets.",
                "Retracement de Fibonacci : repère les zones de repli clés (0.50 et 0.618).",
                "Position Longue / Courte : calcule instantanément Entrée, SL, TP et Ratio R:R !"
            ),
            proTip = "Ajoutez ces 4 outils en barre de « Favoris » pour les avoir en un clic sur téléphone ou ordinateur.",
            tone = AccentTone.BLUE
        ),
        GuideStep(
            number = 4,
            title = "Astuces pour les indicateurs gratuits",
            subtitle = "Tirer le maximum du plan Free",
            explanation = "Les versions gratuites limitent souvent le nombre d'indicateurs simultanés (ex. 2 indicateurs).",
            actions = listOf(
                "Indicateur 1 : choisissez un script communautaire « Multi EMA » (qui combine EMA 9, 21 et 50 en un seul slot).",
                "Indicateur 2 : ajoutez le RSI (14) ou le MACD selon votre stratégie.",
                "Masquez les indicateurs grâce à l'icône œil pour vérifier d'abord la structure nue du prix."
            ),
            proTip = "L'indicateur confirme le prix ; ne prenez jamais un trade uniquement parce que le RSI passe sous 30.",
            tone = AccentTone.GREEN
        ),
        GuideStep(
            number = 5,
            title = "Routine Free Chart → MetaTrader 5",
            subtitle = "Le pont exact entre l'analyse et l'exécution",
            explanation = "Attention : il peut exister un petit écart de prix (0,20 $ à 1,00 $) entre Free Chart et votre broker MT5.",
            actions = listOf(
                "1. Analysez XAUUSD sur Free Chart (H4 → H1 → M15).",
                "2. Placez l'outil Position Longue / Courte et vérifiez que le R:R ≥ 1:2.",
                "3. Relevez l'écart exact entre le prix Free Chart et le prix MT5 avant de copier SL/TP.",
                "4. Calculez votre taille de lot exacte dans l'onglet XAUUSD.",
                "5. Exécutez calmement sur MT5 puis sauvegardez une capture pour votre journal."
            ),
            proTip = "Prenez l'habitude d'annoter votre graphique avec la raison d'entrée avant de cliquer sur MT5 : cela élimine les trades impulsifs.",
            warning = "Ne copiez jamais un niveau SL/TP aveuglément sans vérifier l'écart de cotation entre TradingView et votre broker MT5.",
            tone = AccentTone.RED
        )
    )

    val preTradeChecklist: List<String> = listOf(
        "Aucune annonce majeure (NFP / CPI / Fed) dans les 30 min",
        "Tendance H4 / H1 claire et alignée avec mon sens (BUY/SELL)",
        "Le prix est sur une ZONE clé (support/résistance ou retest)",
        "Signal de confirmation clôturé (Marteau, Avalement, Breakout)",
        "Ratio Risque/Récompense (R:R) vérifié ≥ 1:2 sur Free Chart",
        "Taille de lot exacte calculée (risque ≤ 1 % du capital)",
        "Écart de prix Free Chart ↔ MT5 vérifié et SL/TP renseignés",
        "État émotionnel calme (pas de FOMO ni de revenge trading)"
    )
}
