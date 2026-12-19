package com.example.data

object StepsContent {
    val steps: List<TradingStep> = listOf(
        TradingStep(
            number = 1,
            title = "Les Bases du Trading",
            shortTitle = "Les Bases",
            period = "Semaines 1–3",
            imageSummary = "Marchés (forex, actions, crypto), types d'ordres, spread, levier, marge, pips et lots",
            validationCriterion = "Expliquer chaque notion avec ses propres mots",
            validationChecks = listOf(
                "Distinguer Forex, Actions, Matières premières (XAUUSD) et Crypto",
                "Savoir placer un ordre Market, Limit et Stop",
                "Comprendre le spread, l'effet de levier et la marge",
                "Calculer la valeur d'un pip et d'un lot sur XAUUSD"
            ),
            tone = AccentTone.BLUE,
            diagramType = DiagramType.ORDER_TYPES,
            xauApplicationTitle = "Application directe sur XAUUSD (Or)",
            xauApplicationPoints = listOf(
                "Symbole : XAU = once d'or troy (31,1 g), USD = dollar américain.",
                "Contrat standard : 1.00 lot = 100 onces d'or. 0.01 lot (micro-lot) = 1 once.",
                "Variation : quand l'or passe de 2650.00 à 2651.00 (+1 $), 0.01 lot gagne +1.00 $ et 1.00 lot gagne +100.00 $.",
                "Spread typique sur XAUUSD : souvent 15 à 35 points (0,15 $ à 0,35 $), plus large pendant les news."
            ),
            sections = listOf(
                LessonSection(
                    id = "s1_markets",
                    title = "1. Les grands marchés financiers",
                    summary = "Avant de trader l'or, vous devez savoir comment s'organisent les principaux marchés.",
                    bullets = listOf(
                        "Forex (Devises) : échange de monnaies (EUR/USD, GBP/USD). Ouvert 24h/24, 5j/7, très liquide.",
                        "Matières premières (Métaux) : l'or (XAUUSD), l'argent (XAGUSD) et le pétrole. L'or réagit fortement au dollar et aux crises.",
                        "Actions & Indices : parts d'entreprises (Apple, LVMH) ou paniers (US30, NAS100, CAC40).",
                        "Cryptomonnaies : actifs numériques (BTC, ETH), cotés 24h/24 et 7j/7 avec forte volatilité."
                    ),
                    keyFormulaOrTip = "Conseil débutant : maîtrisez UN seul actif principal (comme XAUUSD) avant de vous disperser.",
                    tone = AccentTone.BLUE
                ),
                LessonSection(
                    id = "s1_orders",
                    title = "2. Les types d'ordres essentiels",
                    summary = "Un ordre indique au courtier (broker) comment et à quel prix ouvrir votre position.",
                    bullets = listOf(
                        "Exécution au marché (Buy / Sell Market) : entrée immédiate au meilleur prix disponible (Ask pour acheter, Bid pour vendre).",
                        "Buy Limit : ordre d'achat en attente SOUS le prix actuel (acheter moins cher sur un repli vers un support).",
                        "Sell Limit : ordre de vente en attente AU-DESSUS du prix actuel (vendre plus cher sur une résistance).",
                        "Buy Stop : ordre d'achat AU-DESSUS du prix actuel (suivre une cassure haussière / breakout).",
                        "Sell Stop : ordre de vente SOUS le prix actuel (suivre une cassure baissière)."
                    ),
                    keyFormulaOrTip = "Astuce mémo : LIMIT = je veux un meilleur prix (rebond). STOP = je veux une confirmation de cassure.",
                    tone = AccentTone.GREEN
                ),
                LessonSection(
                    id = "s1_spread_leverage",
                    title = "3. Spread, Levier et Marge",
                    summary = "Les 3 mécanismes de base qui déterminent vos coûts et votre capacité d'exposition.",
                    bullets = listOf(
                        "Spread : différence entre le prix d'achat (Ask) et le prix de vente (Bid). C'est la rémunération de base du broker. Plus il est bas, mieux c'est.",
                        "Effet de levier (ex. 1:100) : permet de contrôler un capital plus grand avec un dépôt réduit. Il multiplie les GAINS mais aussi les PERTES.",
                        "Marge (Margin) : montant bloqué par le broker en garantie pour maintenir une position ouverte.",
                        "Niveau de marge (Margin Level) : s'il tombe trop bas, risque d'appel de marge (Margin Call) et clôture forcée (Stop Out)."
                    ),
                    keyFormulaOrTip = "Attention : le levier ne détermine PAS votre risque ! C'est la taille de lot combinée au Stop-Loss qui protège votre compte.",
                    tone = AccentTone.RED
                ),
                LessonSection(
                    id = "s1_pips_lots",
                    title = "4. Pips, Points et Lots",
                    summary = "Le langage universel pour mesurer les mouvements de prix et le volume de vos trades.",
                    bullets = listOf(
                        "Pip (Forex classique) : généralement la 4e décimale (0.0001). Sur XAUUSD, on parle souvent en dollars ($) ou en 1re décimale (0.10 $ = 1 pip courant).",
                        "Micro-lot (0.01) : plus petit volume standard. Indispensable pour les débutants et les petits comptes.",
                        "Mini-lot (0.10) : dix fois plus grand qu'un micro-lot.",
                        "Lot standard (1.00) : 100 000 unités sur le Forex, 100 onces d'or sur XAUUSD."
                    ),
                    keyFormulaOrTip = "Repère XAUUSD : avec 0.01 lot, un mouvement de 5 $ (50 pips) = 5.00 $ de gain ou perte.",
                    tone = AccentTone.BLUE
                )
            ),
            quizId = "quiz_step_1"
        ),
        TradingStep(
            number = 2,
            title = "Analyse Technique & Graphiques",
            shortTitle = "Analyse Tech.",
            period = "Semaines 4–6",
            imageSummary = "Supports & résistances, figures chartistes, chandeliers japonais, indicateurs (RSI, MACD, moyennes mobiles)",
            validationCriterion = "Identifier des zones clés et tracer des tendances sur un graphique",
            validationChecks = listOf(
                "Repérer un support et une résistance pertinents en H4/H1",
                "Reconnaître les chandeliers clés (Marteau, Doji, Avalement)",
                "Identifier au moins 3 figures chartistes majeures",
                "Utiliser RSI, MACD et moyennes mobiles en confirmation"
            ),
            tone = AccentTone.GREEN,
            diagramType = DiagramType.CANDLE_ANATOMY,
            xauApplicationTitle = "Spécificités graphiques de l'Or (XAUUSD)",
            xauApplicationPoints = listOf(
                "L'or respecte fortement les chiffres ronds psychologiques (ex. 2600 $, 2650 $, 2700 $).",
                "Les mèches de rejet (chasses aux liquidités) sont fréquentes autour des supports/résistances.",
                "Analysez d'abord la tendance en H4 / D1, puis affinez la zone en H1 et l'entrée en M15."
            ),
            sections = listOf(
                LessonSection(
                    id = "s2_sr",
                    title = "1. Supports, Résistances & Tendances",
                    summary = "Les zones où acheteurs et vendeurs s'affrontent durablement.",
                    bullets = listOf(
                        "Support : zone de prix basse où la demande freine la baisse (plancher). Tracez une ZONE, pas seulement une ligne fine.",
                        "Résistance : zone de prix haute où l'offre freine la hausse (plafond).",
                        "Inversion de polarité : une résistance cassée proprement devient souvent un nouveau support (Retest).",
                        "Structure de tendance : haussière (creux et sommets de plus en plus hauts), baissière (creux et sommets de plus en plus bas), range (marché latéral)."
                    ),
                    keyFormulaOrTip = "Ne tradez jamais en plein milieu d'un range : attendez les extrêmes ou une cassure confirmée avec retest.",
                    tone = AccentTone.GREEN
                ),
                LessonSection(
                    id = "s2_candles",
                    title = "2. Lire les chandeliers japonais",
                    summary = "Chaque bougie raconte un duel entre acheteurs (vert) et vendeurs (rouge) sur une période donnée.",
                    bullets = listOf(
                        "Anatomie : Open (ouverture), Close (clôture), High (plus haut), Low (plus bas). Le corps montre la force, la mèche montre le rejet.",
                        "Marteau (Hammer) : petit corps en haut + longue mèche basse sur support → signal potentiel de rebond haussier.",
                        "Étoile filante : petit corps en bas + longue mèche haute sur résistance → rejet vendeur.",
                        "Doji : ouverture ≈ clôture → indécision du marché, surveillez la bougie suivante.",
                        "Avalement (Engulfing) : le corps de la bougie actuelle englobe totalement le corps de la précédente → retournement puissant."
                    ),
                    keyFormulaOrTip = "Un chandelier ne veut rien dire isolé : il n'a de valeur que sur une ZONE clé (support, résistance, EMA).",
                    tone = AccentTone.BLUE
                ),
                LessonSection(
                    id = "s2_patterns",
                    title = "3. Figures chartistes essentielles",
                    summary = "Des formes géométriques répétitives créées par la psychologie des foules.",
                    bullets = listOf(
                        "Double Sommet (M) : retournement baissier après deux échecs sur la même résistance.",
                        "Double Creux (W) : retournement haussier après deux rebonds sur le même support.",
                        "Tête et Épaules : figure de retournement majeure avec cassure de la ligne de cou (Neckline).",
                        "Triangles (ascendant, descendant, symétrique) : compression de volatilité avant une impulsion.",
                        "Drapeau (Flag) : pause courte dans une forte tendance, souvent suivie d'une continuation."
                    ),
                    keyFormulaOrTip = "Testez ces figures directement dans l'onglet Graphiques interactifs !",
                    tone = AccentTone.GREEN
                ),
                LessonSection(
                    id = "s2_indicators",
                    title = "4. Indicateurs : RSI, MACD et Moyennes Mobiles",
                    summary = "Des outils mathématiques pour CONFIRMER le prix (jamais pour le remplacer).",
                    bullets = listOf(
                        "Moyennes Mobiles (EMA 9 / EMA 21 / EMA 50) : lissent le prix et montrent la tendance dynamique. Croisement haussier/baissier = changement de momentum.",
                        "RSI (14) : mesure la force entre 0 et 100. > 70 = surachat (vigilance), < 30 = survente (vigilance). Les divergences RSI/Prix sont très fiables.",
                        "MACD (12, 26, 9) : croisement de la ligne MACD et du signal + histogramme pour repérer l'accélération ou l'essoufflement d'un mouvement."
                    ),
                    keyFormulaOrTip = "Évitez l'arbre de Noël ! 1 à 2 indicateurs suffisent en complément d'un price action propre.",
                    tone = AccentTone.RED
                )
            ),
            quizId = "quiz_step_2"
        ),
        TradingStep(
            number = 3,
            title = "Stratégie & Gestion du Risque",
            shortTitle = "Risque & Plan",
            period = "Semaines 7–9",
            imageSummary = "Money management, ratio risque/récompense (R:R), calcul des tailles de lot, stop-loss & take-profit",
            validationCriterion = "Définir un plan de trading strict avec perte maximale par trade",
            validationChecks = listOf(
                "Fixer un risque maximal fixe (0,5 % à 1 % par trade)",
                "Exiger un ratio Risque/Récompense (R:R) minimum de 1:2",
                "Maîtriser la formule de calcul de lot avant chaque ordre",
                "Placer systématiquement un Stop-Loss ET un Take-Profit"
            ),
            tone = AccentTone.BLUE,
            diagramType = DiagramType.RISK_BALANCE,
            xauApplicationTitle = "Gestion du risque adaptée à XAUUSD",
            xauApplicationPoints = listOf(
                "L'or bouge vite (15 $ à 40 $/jour) : ne placez JAMAIS un Stop-Loss trop serré (ex. 0,50 $) qui sauterait sur du bruit.",
                "Exemple : capital 500 $, risque 1 % = 5.00 $. Si votre SL est à 5.00 $ de distance (50 pips), prenez 0.01 lot exactement.",
                "Évitez de prendre position 5 minutes avant NFP, CPI ou décision de la Fed (slippage et spread x3)."
            ),
            sections = listOf(
                LessonSection(
                    id = "s3_mm",
                    title = "1. Money Management : la survie d'abord",
                    summary = "Votre premier travail n'est pas de gagner gros, mais de protéger votre capital.",
                    bullets = listOf(
                        "Règle des 1 % : ne risquez jamais plus de 1 % (ou 0,5 % débutant) de votre capital total sur un seul trade.",
                        "Limite de perte journalière : stoppez la journée après -2 % ou 2 pertes consécutives.",
                        "Asymétrie des pertes : perdre 50 % exige de gagner +100 % juste pour revenir à zéro !",
                        "Ne jamais moyenner à la baisse : n'ajoutez pas une position perdante en espérant que le marché se retourne."
                    ),
                    keyFormulaOrTip = "Avec 1 % de risque par trade, il faudrait 100 pertes consécutives pour vider un compte (contre 5 à 20 % !).",
                    tone = AccentTone.RED
                ),
                LessonSection(
                    id = "s3_rr",
                    title = "2. Le Ratio Risque / Récompense (R:R)",
                    summary = "Le secret mathématique pour être rentable même avec moins de 50 % de trades gagnants.",
                    bullets = listOf(
                        "R:R 1:1 : pour gagner 10 $, vous risquez 10 $. Il faut > 50 % de réussite.",
                        "R:R 1:2 : pour gagner 20 $, vous risquez 10 $. À seulement 40 % de réussite sur 10 trades = 4×20 $ - 6×10 $ = +20 $ net !",
                        "R:R 1:3 : 30 % de réussite suffisent déjà pour générer du profit positif."
                    ),
                    keyFormulaOrTip = "Privilégiez toujours des configurations offrant au moins R:R 1:2 vers la prochaine zone clé.",
                    tone = AccentTone.GREEN
                ),
                LessonSection(
                    id = "s3_lot_sl_tp",
                    title = "3. Calcul du lot, Stop-Loss & Take-Profit",
                    summary = "Transformez votre analyse graphique en paramètres numériques précis.",
                    bullets = listOf(
                        "Formule XAUUSD : Lot = Risque en $ ÷ (Distance SL en $ × 100).",
                        "Stop-Loss (SL) : placez-le au point d'INVALIDATION de votre scénario (derrière la structure/mèche), jamais au hasard.",
                        "Take-Profit (TP) : placez-le légèrement avant la résistance/support opposé pour faciliter l'exécution.",
                        "Utilisez le calculateur intégré dans l'onglet XAUUSD pour éviter toute erreur de calcul."
                    ),
                    keyFormulaOrTip = "Formule rapide : Capital × (Risque % ÷ 100) = Perte max en $. Divisez par (SL en $ × 100) → Taille de lot.",
                    tone = AccentTone.BLUE
                ),
                LessonSection(
                    id = "s3_plan",
                    title = "4. Écrire son plan de trading strict",
                    summary = "Un plan écrit élimine l'improvisation au moment où le marché accélère.",
                    bullets = listOf(
                        "Actif & horaires autorisés (ex. uniquement XAUUSD entre 13h00 et 16h30 GMT).",
                        "Setup précis (ex. tendance H4 haussière + retest support H1 + avalement M15).",
                        "Risque fixe (ex. 0,5 % par trade, max 2 trades par jour).",
                        "Règles de sortie (TP fixe 1:2, passage à Break-Even après +1R, interdiction de déplacer le SL pour l'élargir)."
                    ),
                    tone = AccentTone.BLUE
                )
            ),
            quizId = "quiz_step_3"
        ),
        TradingStep(
            number = 4,
            title = "Trading en Démo & Psychologie",
            shortTitle = "Démo & Psycho",
            period = "Semaines 10–12",
            imageSummary = "Pratique sur compte démo, maîtrise des émotions, discipline, journal de trading et analyse des erreurs",
            validationCriterion = "Maintenir une régularité positive sur compte démo pendant 1 mois",
            validationChecks = listOf(
                "Ouvrir un compte démo avec le MÊME capital prévu en réel",
                "Documenter chaque trade (setup, émotion, capture, résultat)",
                "Identifier ses déclencheurs émotionnels (FOMO, peur, revanche)",
                "Boucler 4 semaines régulières en respectant le plan"
            ),
            tone = AccentTone.BLUE,
            diagramType = DiagramType.EMOTION_CYCLE,
            xauApplicationTitle = "Traiter la démo XAUUSD comme du réel",
            xauApplicationPoints = listOf(
                "Erreur classique : ouvrir une démo à 100 000 $ et trader 5 lots d'or. Cela crée de très mauvaises habitudes !",
                "Paramétrez votre démo MT5 sur 500 $ ou 1 000 $ et pratiquez uniquement avec des micro-lots (0.01 à 0.05).",
                "La rapidité des bougies de l'or amplifie le FOMO : apprenez à rester spectateur quand aucun setup n'est présent."
            ),
            sections = listOf(
                LessonSection(
                    id = "s4_demo",
                    title = "1. Bien utiliser le compte démo",
                    summary = "Le compte démo est votre simulateur de vol : ne le prenez jamais pour un jeu.",
                    bullets = listOf(
                        "Choisissez un capital réaliste proche de votre futur dépôt réel.",
                        "Appliquez exactement la même taille de lot, les mêmes SL et TP.",
                        "Testez la mécanique de MetaTrader 5 jusqu'à ne plus faire aucune erreur de bouton ou de volume."
                    ),
                    tone = AccentTone.BLUE
                ),
                LessonSection(
                    id = "s4_emotions",
                    title = "2. Les 4 pièges psychologiques majeurs",
                    summary = "80 % des échecs chez les débutants viennent de l'émotion, pas de l'indicateur.",
                    bullets = listOf(
                        "FOMO (peur de rater le train) : acheter tard après une grosse bougie verte XAUUSD et se faire piéger au sommet.",
                        "Revenge Trading (revanche) : doubler le lot après une perte pour se refaire immédiatement → destruction du compte.",
                        "Peur de perdre : couper un trade gagnant trop tôt ou refuser d'exécuter un setup valide.",
                        "Cupidité / Excès de confiance : supprimer le Take-Profit ou augmenter soudainement le risque après 3 gains."
                    ),
                    keyFormulaOrTip = "Solution anti-FOMO : le marché XAUUSD offre de nouvelles opportunités CHAQUE semaine. Rater un trade = 0 $ perdu.",
                    tone = AccentTone.RED
                ),
                LessonSection(
                    id = "s4_journal",
                    title = "3. Le Journal de trading & l'analyse des erreurs",
                    summary = "Ce que vous ne mesurez pas, vous ne pouvez pas l'améliorer.",
                    bullets = listOf(
                        "Notez avant le trade : Date, Actif, Direction, R:R prévu, Capture Free Chart, Raison technique.",
                        "Notez après le trade : Résultat en R (+2R / -1R), Respect du plan (Oui/Non), État émotionnel (Calme, Stressé, Pressé).",
                        "Faites un bilan chaque week-end : repérez l'heure et le setup qui rapportent vraiment — et éliminez les autres."
                    ),
                    keyFormulaOrTip = "Un trade perdant qui respecte 100 % du plan est un BON trade. Un trade gagnant hors plan est un MAUVAIS trade.",
                    tone = AccentTone.GREEN
                )
            ),
            quizId = "quiz_step_4"
        ),
        TradingStep(
            number = 5,
            title = "Passage en Réel (Petit Capital)",
            shortTitle = "Passage Réel",
            period = "Mois 4–5",
            imageSummary = "Gestion des émotions réelles, exécution en direct, gestion de micro-lots, application rigoureuse du plan",
            validationCriterion = "Respecter 100% du plan de trading sur 30 trades consécutifs sans dévier",
            validationChecks = listOf(
                "Utiliser exclusivement de l'argent que l'on peut se permettre de perdre",
                "Démarrer uniquement avec des micro-lots (0.01 lot)",
                "Ne pas regarder le solde en $ mais raisonner en R (unités de risque)",
                "Atteindre 30 trades consécutifs avec 100 % de discipline"
            ),
            tone = AccentTone.RED,
            diagramType = DiagramType.DISCIPLINE_GRID,
            xauApplicationTitle = "Survivre aux premiers trades réels sur l'Or",
            xauApplicationPoints = listOf(
                "Le cœur bat plus vite dès que de vrais euros/dollars bougent de ±5 $ sur XAUUSD.",
                "Fermez votre écran après avoir posé SL et TP (« Set & Forget ») pour éviter de micro-manager chaque tic.",
                "Un seul écart (lot trop gros pendant une news US) peut effacer un mois de travail discipliné."
            ),
            sections = listOf(
                LessonSection(
                    id = "s5_real_emotions",
                    title = "1. Le choc émotionnel du réel",
                    summary = "Pourquoi un trader rentable en démo peut perdre dès sa première semaine en réel.",
                    bullets = listOf(
                        "L'attachement à l'argent réel crée un biais : vous voyez des pertes comme un échec personnel.",
                        "Pensez en probabilités et en série de 20 à 30 trades — jamais au résultat d'un seul trade isolé.",
                        "Affichez le graphique propre sans surveiller en permanence l'onglet profit/perte flottant."
                    ),
                    tone = AccentTone.RED
                ),
                LessonSection(
                    id = "s5_microlots",
                    title = "2. La puissance des micro-lots (0.01)",
                    summary = "Votre objectif en mois 4–5 n'est PAS de devenir riche, mais de valider votre exécution.",
                    bullets = listOf(
                        "Un micro-lot sur XAUUSD permet d'apprendre avec des pertes émotionnellement indolores.",
                        "Vous vérifiez la vraie vitesse d'exécution, le slippage réel et les frais de swap/commission de votre broker.",
                        "Ne montez à 0.02 lot qu'après avoir prouvé 30 trades impeccables sans dévier."
                    ),
                    tone = AccentTone.BLUE
                ),
                LessonSection(
                    id = "s5_30_trades",
                    title = "3. Le défi des 30 trades consécutifs",
                    summary = "Utilisez le compteur interactif ci-dessous pour cocher chaque trade respectant 100 % du plan.",
                    bullets = listOf(
                        "Si un trade viole une seule règle (pas de SL, FOMO, lot doublé) → analysez pourquoi et repartez avec exigence.",
                        "Après 30 trades propres, vous possédez une vraie donnée statistique fiable sur votre stratégie.",
                        "La discipline est la seule variable que vous contrôlez à 100 %."
                    ),
                    keyFormulaOrTip = "Objectif prioritaire : régularité d'exécution > montant en dollars.",
                    tone = AccentTone.GREEN
                )
            ),
            quizId = "quiz_step_5"
        ),
        TradingStep(
            number = 6,
            title = "Optimisation & Scalabilité",
            shortTitle = "Scalabilité",
            period = "Mois 6+",
            imageSummary = "Analyse de performance, augmentation progressive du capital (compte propre ou prop firm), perfectionnement",
            validationCriterion = "Rentabilité stable et gestion de capital accrue sur le long terme",
            validationChecks = listOf(
                "Calculer son Win Rate, Profit Factor et Drawdown maximal",
                "Maîtriser l'espérance mathématique positive de sa stratégie",
                "Planifier une augmentation progressive du capital par paliers",
                "Continuer à se perfectionner via des revues mensuelles"
            ),
            tone = AccentTone.GREEN,
            diagramType = DiagramType.EQUITY_CURVE,
            xauApplicationTitle = "Passer à l'échelle sur XAUUSD",
            xauApplicationPoints = listOf(
                "Vérifiez si vos meilleurs résultats arrivent sur Londres, New York ou le chevauchement 13h–16h GMT.",
                "Attention aux règles de Prop Firm (drawdown journalier max 4–5 %) : réduisez le risque à 0,25 %–0,5 % sur XAUUSD.",
                "Conservez une réserve de cash hors trading et retirez régulièrement une partie des bénéfices."
            ),
            sections = listOf(
                LessonSection(
                    id = "s6_metrics",
                    title = "1. Indicateurs clés de performance",
                    summary = "Pilotez votre trading comme une vraie entreprise grâce aux chiffres objectifs.",
                    bullets = listOf(
                        "Win Rate (taux de réussite) : (Trades gagnants ÷ Total trades) × 100.",
                        "Profit Factor : Total gains bruts ÷ Total pertes brutes. > 1.5 est bon, > 2.0 est excellent.",
                        "Drawdown Maximal : baisse maximale entre un sommet et un creux de capital. C'est votre jauge de risque réel.",
                        "Espérance mathématique : (Win Rate × Gain moyen) - (Loss Rate × Perte moyenne). Doit être strictement positive."
                    ),
                    keyFormulaOrTip = "Une stratégie rentable n'a pas besoin de 90 % de réussite : 45 % avec un R:R 1:2.2 suffit largement !",
                    tone = AccentTone.GREEN
                ),
                LessonSection(
                    id = "s6_scaling",
                    title = "2. Augmenter son capital intelligemment",
                    summary = "Deux chemins possibles une fois votre régularité démontrée sur plusieurs mois.",
                    bullets = listOf(
                        "Compte propre (Scaling progressif) : augmentez par paliers (+25 % à +50 % de capital) ou réinvestissez vos gains sans brusquer votre confort psychologique.",
                        "Prop Firm (Comptes financés) : permet d'accéder à un capital plus élevé après réussite d'un challenge. Lisez attentivement les règles de drawdown quotidien et trading pendant les news.",
                        "Attention au piège du changement d'échelle : passer de 500 $ à 50 000 $ change la taille en dollars affichée. Cachez les $ et pensez en % !"
                    ),
                    tone = AccentTone.BLUE
                ),
                LessonSection(
                    id = "s6_perfection",
                    title = "3. Amélioration continue & routines de pro",
                    summary = "Les meilleurs traders restent éternellement étudiants du marché.",
                    bullets = listOf(
                        "Routine hebdomadaire : backtest du week-end, revue de vos 5 meilleurs et 5 pires trades.",
                        "Adaptation aux régimes de marché : l'or alterne phases directionnelles fortes et consolidations larges.",
                        "Équilibre de vie : sommeil, pauses après une grosse série et discipline hors écran protègent vos décisions."
                    ),
                    tone = AccentTone.BLUE
                )
            ),
            quizId = "quiz_step_6"
        )
    )
}
