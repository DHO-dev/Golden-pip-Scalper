package com.example.data

object QuizData {
    val quizzes: List<QuizDefinition> = listOf(
        QuizDefinition(
            id = "quiz_step_1",
            title = "Étape 1 : Les Bases",
            subtitle = "Marchés, ordres, spread, levier, marge, pips & lots",
            badge = "Fondations",
            tone = AccentTone.BLUE,
            questions = listOf(
                QuizQuestion(
                    id = "q1_1",
                    question = "Que représente exactement la paire XAUUSD ?",
                    options = listOf(
                        "L'once d'or troy cotée face au dollar américain",
                        "L'euro face au dollar australien",
                        "Le baril de pétrole face au dollar",
                        "L'indice boursier des mines d'or"
                    ),
                    correctIndex = 0,
                    explanation = "XAU est le code ISO de l'once d'or troy (31,1 g) et USD est le dollar américain."
                ),
                QuizQuestion(
                    id = "q1_2",
                    question = "Quel ordre utilisez-vous pour acheter XAUUSD uniquement s'il redescend sur un support SOUS le prix actuel ?",
                    options = listOf(
                        "Buy Stop",
                        "Buy Limit",
                        "Sell Limit",
                        "Sell Stop"
                    ),
                    correctIndex = 1,
                    explanation = "Un Buy Limit est placé sous le prix actuel pour profiter d'un repli vers un meilleur prix d'achat."
                ),
                QuizQuestion(
                    id = "q1_3",
                    question = "Qu'est-ce que le spread ?",
                    options = listOf(
                        "Le bénéfice garanti par le broker",
                        "La différence entre le prix Ask (achat) et Bid (vente)",
                        "La taille minimale d'un micro-lot",
                        "Le pourcentage de levier"
                    ),
                    correctIndex = 1,
                    explanation = "Le spread (Ask − Bid) constitue le coût d'entrée immédiat de votre position."
                ),
                QuizQuestion(
                    id = "q1_4",
                    question = "Quelle phrase décrit le mieux l'effet de levier ?",
                    options = listOf(
                        "Il supprime le risque de perte",
                        "Il amplifie autant les pertes que les gains potentiels",
                        "Il remplace le Stop-Loss",
                        "Il n'existe que sur les cryptos"
                    ),
                    correctIndex = 1,
                    explanation = "Le levier permet de contrôler un grand volume avec peu de marge, ce qui amplifie symétriquement gains et pertes."
                ),
                QuizQuestion(
                    id = "q1_5",
                    question = "Avec 0.01 lot sur XAUUSD (1 once), si le prix monte de 2650.00 $ à 2657.00 $, quel est le résultat brut ?",
                    options = listOf(
                        "+0.70 $",
                        "+7.00 $",
                        "+70.00 $",
                        "+700.00 $"
                    ),
                    correctIndex = 1,
                    explanation = "1 lot = 100 oz, donc 0.01 lot = 1 oz. Une hausse de 7.00 $ par once représente exactement +7.00 $."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_step_2",
            title = "Étape 2 : Analyse Technique",
            subtitle = "Supports/résistances, chandeliers, figures, RSI & MACD",
            badge = "Graphiques",
            tone = AccentTone.GREEN,
            questions = listOf(
                QuizQuestion(
                    id = "q2_1",
                    question = "Un Marteau (Hammer) avec une longue mèche basse apparaît sur un support H1. Qu'indique-t-il ?",
                    options = listOf(
                        "Une poursuite certaine de la baisse",
                        "Un rejet des prix bas par les acheteurs",
                        "Que le marché est fermé",
                        "Un spread anormal"
                    ),
                    correctIndex = 1,
                    explanation = "La longue mèche basse prouve que les vendeurs ont été repoussés avant la clôture."
                ),
                QuizQuestion(
                    id = "q2_2",
                    question = "Sur le RSI (14), quelle zone signale traditionnellement un possible surachat ?",
                    options = listOf(
                        "Sous 30",
                        "Autour de 50",
                        "Au-dessus de 70",
                        "À 0 exactement"
                    ),
                    correctIndex = 2,
                    explanation = "Un RSI supérieur à 70 indique un momentum haussier très tendu (surachat), mais pas forcément une vente immédiate."
                ),
                QuizQuestion(
                    id = "q2_3",
                    question = "Qu'est-ce qu'un Double Sommet (M) ?",
                    options = listOf(
                        "Une figure de retournement baissier après deux échecs sur une résistance",
                        "Un signal d'achat immédiat",
                        "Une moyenne mobile exponentielle",
                        "Une session asiatique"
                    ),
                    correctIndex = 0,
                    explanation = "Le Double Top est confirmé lorsque le prix casse la ligne de cou sous les deux sommets."
                ),
                QuizQuestion(
                    id = "q2_4",
                    question = "Que signifie « inversion de polarité » ?",
                    options = listOf(
                        "Le broker inverse votre ordre",
                        "Une résistance cassée devient un support (ou inversement)",
                        "Le MACD devient négatif",
                        "L'or monte quand la bourse ferme"
                    ),
                    correctIndex = 1,
                    explanation = "C'est l'une des bases du price action : une ancienne zone vendeuse franchie sert souvent d'appui acheteur."
                ),
                QuizQuestion(
                    id = "q2_5",
                    question = "Que se passe-t-il généralement lorsqu'une EMA rapide (9) croise à la hausse une EMA lente (21) ?",
                    options = listOf(
                        "Le compte subit un appel de marge",
                        "Le momentum bascule vers une dynamique haussière",
                        "Le RSI passe à 0",
                        "La bougie devient un Doji"
                    ),
                    correctIndex = 1,
                    explanation = "Ce croisement signale une accélération récente du prix au-dessus de sa tendance intermédiaire."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_step_3",
            title = "Étape 3 : Gestion du Risque",
            subtitle = "Money management, R:R, taille de lot & Stop-Loss",
            badge = "Sécurité",
            tone = AccentTone.BLUE,
            questions = listOf(
                QuizQuestion(
                    id = "q3_1",
                    question = "Quel pourcentage de risque maximal par trade est recommandé pour un débutant ?",
                    options = listOf(
                        "10 % à 20 %",
                        "0,5 % à 1 %",
                        "50 % du capital",
                        "Tout le levier disponible"
                    ),
                    correctIndex = 1,
                    explanation = "Risquer 0,5 % à 1 % permet d'absorber une série de pertes normales sans détruire votre capital."
                ),
                QuizQuestion(
                    id = "q3_2",
                    question = "Avec un R:R de 1:2 et 10 trades (4 gagnants, 6 perdants) à 10 $ risqués par trade, quel est le bilan ?",
                    options = listOf(
                        "-20 $",
                        "0 $",
                        "+20 $",
                        "+80 $"
                    ),
                    correctIndex = 2,
                    explanation = "4 × 20 $ = +80 $ de gains, 6 × 10 $ = -60 $ de pertes → bilan net +20 $ malgré 40 % de réussite !"
                ),
                QuizQuestion(
                    id = "q3_3",
                    question = "Votre capital est de 1 000 $, vous risquez 1 % (10 $) avec un SL de 5.00 $ sur XAUUSD. Quel lot devez-vous prendre ?",
                    options = listOf(
                        "0.02 lot",
                        "0.20 lot",
                        "1.00 lot",
                        "0.50 lot"
                    ),
                    correctIndex = 0,
                    explanation = "Lot = 10 $ ÷ (5 $ × 100) = 0.02 lot (2 onces). En cas de SL touché, vous perdez exactement 10 $."
                ),
                QuizQuestion(
                    id = "q3_4",
                    question = "Où doit être placé votre Stop-Loss ?",
                    options = listOf(
                        "Au point d'invalidation logique de votre scénario graphique",
                        "Nulle part, il suffit d'attendre",
                        "Toujours à 0.10 $ du prix d'entrée",
                        "Déplacé plus loin dès que le trade est perdant"
                    ),
                    correctIndex = 0,
                    explanation = "Le Stop-Loss protège votre compte là où votre analyse technique est prouvée fausse."
                ),
                QuizQuestion(
                    id = "q3_5",
                    question = "Après une perte de 50 % de capital, quel gain est nécessaire pour revenir au point de départ ?",
                    options = listOf(
                        "+50 %",
                        "+75 %",
                        "+100 %",
                        "+25 %"
                    ),
                    correctIndex = 2,
                    explanation = "Passer de 1000 $ à 500 $ (-50 %) oblige ensuite à doubler 500 $ (+100 %) pour retrouver 1000 $."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_step_4",
            title = "Étape 4 : Démo & Psychologie",
            subtitle = "Émotions, discipline, FOMO et journal de trading",
            badge = "Mental",
            tone = AccentTone.BLUE,
            questions = listOf(
                QuizQuestion(
                    id = "q4_1",
                    question = "Que signifie le « FOMO » en trading ?",
                    options = listOf(
                        "Une formule de calcul de marge",
                        "La peur de rater une opportunité qui pousse à entrer trop tard",
                        "Un ordre en attente MT5",
                        "Un indicateur de tendance"
                    ),
                    correctIndex = 1,
                    explanation = "Fear Of Missing Out : entrer tard après une impulsion mène souvent à acheter au plus haut."
                ),
                QuizQuestion(
                    id = "q4_2",
                    question = "Comment configurer intelligemment son compte démo avant le réel ?",
                    options = listOf(
                        "100 000 $ avec des lots de 5.00",
                        "Le même montant et les mêmes lots prévus pour le compte réel",
                        "Sans Stop-Loss pour tester",
                        "Uniquement pendant le week-end"
                    ),
                    correctIndex = 1,
                    explanation = "S'entraîner avec le capital réaliste forge de vrais réflexes transposables au réel."
                ),
                QuizQuestion(
                    id = "q4_3",
                    question = "Qu'est-ce qu'un « bon trade » selon un trader professionnel ?",
                    options = listOf(
                        "Tout trade qui gagne de l'argent, même par hasard",
                        "Un trade qui respecte à 100 % le plan de trading (même s'il finit au SL)",
                        "Un trade sans Take-Profit",
                        "Un trade doublé après une perte"
                    ),
                    correctIndex = 1,
                    explanation = "La qualité d'exécution prime toujours sur le résultat court terme d'un trade isolé."
                ),
                QuizQuestion(
                    id = "q4_4",
                    question = "Quelle émotion pousse à rouvrir un trade plus gros juste après une perte ?",
                    options = listOf(
                        "La patience",
                        "Le Revenge Trading (esprit de revanche)",
                        "L'analyse fondamentale",
                        "La diversification"
                    ),
                    correctIndex = 1,
                    explanation = "Le revenge trading est l'ennemi n°1 des comptes : imposez une pause après 2 pertes."
                ),
                QuizQuestion(
                    id = "q4_5",
                    question = "Pourquoi tenir un journal de trading ?",
                    options = listOf(
                        "C'est obligatoire pour ouvrir MT5",
                        "Identifier ses setups rentables et corriger ses erreurs récurrentes",
                        "Obtenir du levier gratuit",
                        "Supprimer le spread"
                    ),
                    correctIndex = 1,
                    explanation = "Les données chiffrées révèlent vos forces et vos fuites émotionnelles."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_step_5",
            title = "Étape 5 : Passage en Réel",
            subtitle = "Micro-lots, exécution en direct et défi des 30 trades",
            badge = "Discipline",
            tone = AccentTone.RED,
            questions = listOf(
                QuizQuestion(
                    id = "q5_1",
                    question = "Quel est le critère de validation de l'étape 5 dans le parcours ?",
                    options = listOf(
                        "Doubler son capital en 2 jours",
                        "Respecter 100 % du plan sur 30 trades consécutifs sans dévier",
                        "Trader 50 lots d'or en une semaine",
                        "Supprimer son journal de trading"
                    ),
                    correctIndex = 1,
                    explanation = "30 trades consécutifs impeccables valident la maîtrise émotionnelle en conditions réelles."
                ),
                QuizQuestion(
                    id = "q5_2",
                    question = "Pourquoi débuter en réel avec des micro-lots (0.01) ?",
                    options = listOf(
                        "Pour maîtriser les émotions réelles avec un risque minimal",
                        "Parce que le broker interdit les gros lots",
                        "Pour augmenter le spread",
                        "Pour éviter d'utiliser Free Chart"
                    ),
                    correctIndex = 0,
                    explanation = "Les micro-lots limitent la pression financière pendant la phase d'adaptation."
                ),
                QuizQuestion(
                    id = "q5_3",
                    question = "Quelle attitude adopter si un trade en réel part dans le rouge avant de toucher le SL ?",
                    options = listOf(
                        "Retirer immédiatement le Stop-Loss",
                        "Doubler la mise pour moyenner le prix",
                        "Laisser le plan s'exécuter (« Set & Forget »)",
                        "Fermer l'application définitivement"
                    ),
                    correctIndex = 2,
                    explanation = "Toucher son SL par panique ou l'éloigner détruit vos statistiques de R:R."
                ),
                QuizQuestion(
                    id = "q5_4",
                    question = "En réel, vaut-il mieux penser en dollars affichés ou en R (unités de risque) ?",
                    options = listOf(
                        "En R (+2R, -1R) pour rester objectif",
                        "En dollars pour ressentir plus d'adrénaline",
                        "Ne jamais compter les pertes",
                        "En nombre de bougies vertes"
                    ),
                    correctIndex = 0,
                    explanation = "Penser en R permet de rester calme et rend la transition vers de plus gros capitaux indolore."
                ),
                QuizQuestion(
                    id = "q5_5",
                    question = "Quel capital faut-il déposer sur un premier compte réel ?",
                    options = listOf(
                        "L'argent du loyer ou un crédit",
                        "Uniquement un petit capital que l'on peut perdre sans impact vital",
                        "Toutes ses économies de secours",
                        "Le maximum autorisé par la carte bancaire"
                    ),
                    correctIndex = 1,
                    explanation = "Trader avec l'argent dont vous avez besoin pour vivre détruit votre lucidité."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_step_6",
            title = "Étape 6 : Scalabilité",
            subtitle = "Profit factor, drawdown, prop firms et long terme",
            badge = "Expert",
            tone = AccentTone.GREEN,
            questions = listOf(
                QuizQuestion(
                    id = "q6_1",
                    question = "Comment calcule-t-on le Profit Factor ?",
                    options = listOf(
                        "Total des gains bruts ÷ Total des pertes brutes",
                        "Capital initial × Levier",
                        "Nombre de pips ÷ Spread",
                        "Gain moyen + Perte moyenne"
                    ),
                    correctIndex = 0,
                    explanation = "Un Profit Factor > 1.5 indique une stratégie saine ; > 2.0 est très solide."
                ),
                QuizQuestion(
                    id = "q6_2",
                    question = "Qu'est-ce que le Drawdown Maximal ?",
                    options = listOf(
                        "Le gain le plus élevé sur une bougie",
                        "La baisse maximale entre un sommet et un creux de votre capital",
                        "Le spread de la session asiatique",
                        "Le nombre de lots maximum d'un broker"
                    ),
                    correctIndex = 1,
                    explanation = "Le drawdown mesure l'ampleur des périodes difficiles que votre stratégie traverse."
                ),
                QuizQuestion(
                    id = "q6_3",
                    question = "Quelle précaution est cruciale en trading sur Prop Firm ?",
                    options = listOf(
                        "Risquer 4 % par trade",
                        "Respecter scrupuleusement la limite de perte journalière et totale",
                        "Ne jamais mettre de Stop-Loss",
                        "Trader toutes les annonces NFP en levier max"
                    ),
                    correctIndex = 1,
                    explanation = "En prop firm, un risque réduit (0,25 % à 0,5 %) protège le compte financé contre la disqualification."
                ),
                QuizQuestion(
                    id = "q6_4",
                    question = "Quand faut-il augmenter la taille de ses lots ?",
                    options = listOf(
                        "Dès le premier trade gagnant",
                        "Progressivement par paliers après plusieurs mois de rentabilité stable",
                        "Après une série de 3 pertes",
                        "Pendant une annonce de taux de la Fed"
                    ),
                    correctIndex = 1,
                    explanation = "La scalabilité réussie est lente, progressive et validée par des statistiques."
                ),
                QuizQuestion(
                    id = "q6_5",
                    question = "Une stratégie rentable a-t-elle besoin de 80 % de réussite ?",
                    options = listOf(
                        "Oui, absolument",
                        "Non, 40–50 % avec un bon R:R (≥ 1:2) crée une espérance positive",
                        "Non, 10 % avec un R:R de 1:1 suffit",
                        "Seul le levier compte"
                    ),
                    correctIndex = 1,
                    explanation = "C'est le couple (Win Rate × Gain moyen) vs (Loss Rate × Perte moyenne) qui fait la rentabilité."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_xauusd",
            title = "Spécial XAUUSD (Or)",
            subtitle = "Sessions, DXY, volatilité et spécificités de l'or",
            badge = "XAUUSD",
            tone = AccentTone.GREEN,
            questions = listOf(
                QuizQuestion(
                    id = "qx_1",
                    question = "Quelle corrélation historique existe le plus souvent entre l'indice du Dollar (DXY) et l'Or (XAUUSD) ?",
                    options = listOf(
                        "Inverse (quand le dollar baisse, l'or tend à monter)",
                        "Identique à 100 %",
                        "Aucune relation économique",
                        "L'or dépend uniquement du CAC40"
                    ),
                    correctIndex = 0,
                    explanation = "Comme l'or est coté en USD, un dollar faible rend l'or moins cher pour les acheteurs internationaux."
                ),
                QuizQuestion(
                    id = "qx_2",
                    question = "Quelle plage horaire offre généralement la meilleure liquidité et volatilité sur XAUUSD ?",
                    options = listOf(
                        "01h00–03h00 GMT (Asie calme)",
                        "13h00–16h00 GMT (Chevauchement Londres–New York)",
                        "Le samedi après-midi",
                        "La clôture bancaire de 22h00 GMT"
                    ),
                    correctIndex = 1,
                    explanation = "Le croisement Londres–NY concentre les plus gros volumes mondiaux sur l'or."
                ),
                QuizQuestion(
                    id = "qx_3",
                    question = "Pourquoi l'or est-il appelé « valeur refuge » (Safe Haven) ?",
                    options = listOf(
                        "Parce qu'il ne peut jamais baisser",
                        "Parce que les investisseurs s'y réfugient en période d'incertitude ou de crise géopolitique",
                        "Parce que son spread est toujours à zéro",
                        "Parce qu'il est coté le week-end"
                    ),
                    correctIndex = 1,
                    explanation = "En temps de tension mondiale ou d'inflation élevée, les capitaux recherchent souvent la protection de l'or."
                ),
                QuizQuestion(
                    id = "qx_4",
                    question = "Quelle annonce économique américaine provoque le plus souvent de violents pics sur XAUUSD ?",
                    options = listOf(
                        "La météo à Paris",
                        "NFP (emploi US), CPI (inflation US) et décisions de taux de la Fed",
                        "Le cours du blé français",
                        "La fermeture des bourses le dimanche"
                    ),
                    correctIndex = 1,
                    explanation = "Les anticipations de taux d'intérêt américains pilotent directement le dollar et l'or."
                ),
                QuizQuestion(
                    id = "qx_5",
                    question = "Que faut-il vérifier sur le Stop-Loss lorsqu'on trade XAUUSD ?",
                    options = listOf(
                        "Ne pas le mettre trop serré car l'or fait facilement des mèches de 2 $ à 5 $",
                        "Toujours mettre un SL de 0.10 $",
                        "Ne jamais mettre de Stop-Loss sur l'or",
                        "Enlever le SL pendant les annonces NFP"
                    ),
                    correctIndex = 0,
                    explanation = "La volatilité de l'or exige d'adapter la distance de SL et de réduire la taille de lot en conséquence."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_platforms",
            title = "MT5 & Free Chart",
            subtitle = "Exécution MetaTrader 5 et analyse graphique gratuite",
            badge = "Outils",
            tone = AccentTone.RED,
            questions = listOf(
                QuizQuestion(
                    id = "qp_1",
                    question = "Quelle est la bonne répartition des rôles entre Free Chart (ex. TradingView) et MetaTrader 5 ?",
                    options = listOf(
                        "Analyse complète sur Free Chart → Exécution précise sur MT5",
                        "Trader au hasard sur MT5 sans regarder le graphique",
                        "Utiliser Free Chart uniquement pour lire les emails",
                        "Ouvrir les ordres sur des captures d'écran"
                    ),
                    correctIndex = 0,
                    explanation = "Les outils de dessin et le multi-timeframe sont plus fluides sur Free Chart ; MT5 excelle pour l'exécution."
                ),
                QuizQuestion(
                    id = "qp_2",
                    question = "Dans MT5 mobile, dans quel onglet vérifiez-vous vos positions ouvertes et votre profit flottant ?",
                    options = listOf(
                        "Cotations",
                        "Trade",
                        "Messages",
                        "Paramètres"
                    ),
                    correctIndex = 1,
                    explanation = "L'onglet Trade affiche le solde, l'équité, la marge libre et toutes les positions actives."
                ),
                QuizQuestion(
                    id = "qp_3",
                    question = "Sur Free Chart, quel outil permet de visualiser votre Entrée, Stop-Loss, Take-Profit et Ratio R:R avant d'exécuter sur MT5 ?",
                    options = listOf(
                        "La gomme",
                        "Position Longue / Position Courte",
                        "Le texte simple",
                        "La loupe"
                    ),
                    correctIndex = 1,
                    explanation = "L'outil Position Longue/Courte affiche clairement le ratio Risque/Récompense et les niveaux exacts à copier."
                ),
                QuizQuestion(
                    id = "qp_4",
                    question = "Que devez-vous vérifier en PRIORITÉ avant d'appuyer sur BUY/SELL dans MT5 ?",
                    options = listOf(
                        "La couleur de l'icône",
                        "Le symbole (XAUUSD), le volume (lot), le Stop-Loss et le Take-Profit",
                        "Le nombre de notifications",
                        "La langue du téléphone"
                    ),
                    correctIndex = 1,
                    explanation = "Une erreur de décimale sur le lot (0.10 au lieu de 0.01) multiplie votre risque par 10 !"
                ),
                QuizQuestion(
                    id = "qp_5",
                    question = "Que signifie passer son Stop-Loss à « Break-Even » (BE) sur MT5 ?",
                    options = listOf(
                        "Supprimer le trade de l'historique",
                        "Déplacer le Stop-Loss exactement au prix d'entrée (0 perte en cas de retour)",
                        "Doubler le Take-Profit",
                        "Changer de courtier"
                    ),
                    correctIndex = 1,
                    explanation = "Le Break-Even sécurise la position une fois que le prix a bien avancé dans votre sens."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_smc_snd",
            title = "Stratégies SMC & SND",
            subtitle = "BOS, CHoCH, liquidité, OB, FVG, RBR, DBR, RBD & DBD",
            badge = "Avancé",
            tone = AccentTone.BLUE,
            questions = listOf(
                QuizQuestion(
                    id = "qss_1",
                    question = "En SMC, quelle est la différence entre un BOS et un CHoCH ?",
                    options = listOf(
                        "Le BOS confirme la tendance en cours ; le CHoCH signale un possible retournement",
                        "Le BOS sert à acheter et le CHoCH à fermer MT5",
                        "Ce sont deux noms identiques pour le RSI",
                        "Le CHoCH ne fonctionne que sur les cryptomonnaies"
                    ),
                    correctIndex = 0,
                    explanation = "Break of Structure (BOS) prolonge la structure existante, alors que Change of Character (CHoCH) est la première cassure contraire."
                ),
                QuizQuestion(
                    id = "qss_2",
                    question = "Qu'est-ce qu'un Fair Value Gap (FVG) ?",
                    options = listOf(
                        "Une taxe prélevée par le courtier",
                        "Un déséquilibre de prix entre la mèche de la bougie 1 et la mèche de la bougie 3 après une impulsion",
                        "Une session asiatique sans volume",
                        "Une moyenne mobile 200"
                    ),
                    correctIndex = 1,
                    explanation = "Un FVG traduit un fort déséquilibre institutionnel que le prix revient souvent combler partiellement avant de repartir."
                ),
                QuizQuestion(
                    id = "qss_3",
                    question = "En SMC, dans quelle zone (Fibonacci) cherche-t-on idéalement des ACHATS ?",
                    options = listOf(
                        "En zone Premium (au-dessus de 50 %)",
                        "En zone Discount (sous 50 %, idéalement OTE 0.618–0.786)",
                        "Exactement sur un Stop-Loss",
                        "Après une news NFP en plein sommet"
                    ),
                    correctIndex = 1,
                    explanation = "On achète « en solde » (Discount < 50 %) et on vend « cher » (Premium > 50 %)."
                ),
                QuizQuestion(
                    id = "qss_4",
                    question = "En Supply & Demand (SND), que signifie la figure DBR (Drop-Base-Rally) ?",
                    options = listOf(
                        "Une zone d'Offre baissière de continuation",
                        "Une zone de Demande haussière de retournement (baisse → base → forte hausse)",
                        "Une règle de calcul du spread",
                        "Un ordre en attente Sell Stop"
                    ),
                    correctIndex = 1,
                    explanation = "DBR crée une zone de Demande : on attend le premier retour dans la base fraîche pour chercher un achat."
                ),
                QuizQuestion(
                    id = "qss_5",
                    question = "Quelle zone Supply ou Demand a généralement la plus forte probabilité de réaction sur XAUUSD ?",
                    options = listOf(
                        "Une zone déjà testée 4 ou 5 fois",
                        "Une zone fraîche (jamais retestée) suivie d'un départ explosif",
                        "Une base formée de 25 bougies très lentes",
                        "Un niveau tracé sans Stop-Loss"
                    ),
                    correctIndex = 1,
                    explanation = "À chaque retour, les ordres restants dans la zone diminuent : privilégiez toujours le premier retest d'une zone fraîche."
                )
            )
        )
    )
}
