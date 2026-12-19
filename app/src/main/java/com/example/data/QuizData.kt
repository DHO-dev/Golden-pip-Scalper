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
        ),
        QuizDefinition(
            id = "quiz_order_blocks",
            title = "Maîtrise des 6 Order Blocks",
            subtitle = "OB haussier/baissier, Breaker, Mitigation, Rejection & Propulsion",
            badge = "Expert SMC",
            tone = AccentTone.GREEN,
            questions = listOf(
                QuizQuestion(
                    id = "qob_1",
                    question = "Comment reconnaître un vrai Order Block Haussier ?",
                    options = listOf(
                        "N'importe quelle bougie rouge dans un range plat",
                        "La dernière bougie rouge avant une impulsion verte qui crée un FVG et casse la structure (BOS)",
                        "Une grosse bougie verte au plus haut du marché",
                        "Une moyenne mobile 50"
                    ),
                    correctIndex = 1,
                    explanation = "Un OB haussier valide provoque un BOS/CHoCH, laisse un déséquilibre (FVG) et se situe idéalement en Discount (< 50 %)."
                ),
                QuizQuestion(
                    id = "qob_2",
                    question = "Quelle est la caractéristique d'un Breaker Block ?",
                    options = listOf(
                        "Un ancien OB qui a été cassé violemment APRÈS un balayage de liquidité (Sweep) et change de rôle",
                        "Un OB qui n'a jamais été touché",
                        "Un Doji isolé sur M1",
                        "Une bougie sans mèche"
                    ),
                    correctIndex = 0,
                    explanation = "Le Breaker Block inverse sa polarité : un OB haussier cassé après sweep devient une zone de vente puissante."
                ),
                QuizQuestion(
                    id = "qob_3",
                    question = "Quelle différence distingue un Mitigation Block d'un Breaker Block ?",
                    options = listOf(
                        "Le Mitigation Block n'a PAS de prise de liquidité préalable (sommet plus bas / creux plus haut)",
                        "Le Mitigation Block n'existe que sur le Bitcoin",
                        "Le Mitigation Block n'a pas besoin de Stop-Loss",
                        "Aucune différence"
                    ),
                    correctIndex = 0,
                    explanation = "Dans un Mitigation Block, l'échec à faire un nouveau sommet/creux avant la cassure traduit une sortie d'ordres institutionnels."
                ),
                QuizQuestion(
                    id = "qob_4",
                    question = "Où place-t-on la zone d'entrée d'un Rejection Block ?",
                    options = listOf(
                        "Au milieu d'une petite bougie calme",
                        "Sur la très longue mèche de rejet (entre le corps et l'extrémité, souvent à 50 %)",
                        "Au-dessus de la résistance opposée",
                        "20 dollars plus loin au hasard"
                    ),
                    correctIndex = 1,
                    explanation = "La longue mèche signale un rejet violent : viser son niveau 50 % permet un Stop-Loss très précis."
                ),
                QuizQuestion(
                    id = "qob_5",
                    question = "Qu'est-ce qu'un Propulsion Block (OB 2) ?",
                    options = listOf(
                        "Un second Order Block qui rebondit dans un premier OB puis accélère fortement dans la même direction",
                        "Un faux OB sans volume",
                        "Un ordre Sell Stop pendant NFP",
                        "Une figure Double Sommet"
                    ),
                    correctIndex = 0,
                    explanation = "Dans une forte tendance XAUUSD, OB 2 confirme la puissance acheteuse/vendeuse et évite d'attendre inutilement OB 1."
                ),
                QuizQuestion(
                    id = "qob_6",
                    question = "Quel indice vous alerte qu'un Order Block est probablement un PIÈGE (Faux OB) ?",
                    options = listOf(
                        "Il a cassé la structure avec un FVG",
                        "Il n'y a eu ni Sweep, ni FVG, ni BOS, et il est mal placé (ex. achat en zone Premium)",
                        "Il est sur une zone H1 fraîche",
                        "Le Stop-Loss est placé sous la mèche"
                    ),
                    correctIndex = 1,
                    explanation = "Ne tradez jamais toutes les bougies contraires : filtrez toujours avec BOS, FVG, liquidité et Premium/Discount."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_fvg_fibo_ote",
            title = "Maîtrise FVG, Fibo & OTE",
            subtitle = "FVG, IFVG, BPR, retracements Fibonacci, 0.705 & extensions",
            badge = "Précision",
            tone = AccentTone.BLUE,
            questions = listOf(
                QuizQuestion(
                    id = "qff_1",
                    question = "Sur une séquence de 3 bougies, comment se forme un FVG Haussier ?",
                    options = listOf(
                        "Un vide entre le HAUT de la mèche de bougie 1 et le BAS de la mèche de bougie 3",
                        "Trois petits Dojis collés",
                        "Une longue mèche rouge sur un sommet",
                        "Quand le RSI dépasse 80"
                    ),
                    correctIndex = 0,
                    explanation = "Cette absence de chevauchement traduit une forte pression acheteuse que le prix revient souvent combler partiellement."
                ),
                QuizQuestion(
                    id = "qff_2",
                    question = "Que signifie le sigle IFVG (Inversion Fair Value Gap) ?",
                    options = listOf(
                        "Un indicateur gratuit TradingView",
                        "Un FVG invalidé par une clôture franche de bougie qui inverse son rôle (support ↔ résistance)",
                        "Un écart de spread le week-end",
                        "Une figure Double Creux"
                    ),
                    correctIndex = 1,
                    explanation = "Un FVG baissier franchi avec clôture nette devient une zone de support haussier lors du retest."
                ),
                QuizQuestion(
                    id = "qff_3",
                    question = "Qu'est-ce qu'un BPR (Balanced Price Range) ?",
                    options = listOf(
                        "La zone de chevauchement entre un FVG baissier et un FVG haussier opposés",
                        "Une limite de perte journalière",
                        "Un compte démo de 500 $",
                        "Le prix moyen d'ouverture de Londres"
                    ),
                    correctIndex = 0,
                    explanation = "Le BPR représente une double empreinte institutionnelle (aller-retour explosif) très respectée par XAUUSD."
                ),
                QuizQuestion(
                    id = "qff_4",
                    question = "Pour tracer Fibonacci en vue d'un ACHAT après une impulsion haussière, comment placez-vous l'outil ?",
                    options = listOf(
                        "Du Swing Low (1.00) vers le Swing High (0.00)",
                        "Du Swing High (1.00) vers le Swing Low (0.00)",
                        "Horizontalement sur une seule bougie",
                        "Toujours sur les deux dernières bougies M1"
                    ),
                    correctIndex = 0,
                    explanation = "On part du point d'origine de l'impulsion (1.00) jusqu'à son sommet (0.00) pour mesurer le repli."
                ),
                QuizQuestion(
                    id = "qff_5",
                    question = "Quels niveaux forment la poche OTE (Optimal Trade Entry) et quel est son point « Sweet Spot » ?",
                    options = listOf(
                        "0.10 à 0.236 (sweet spot 0.15)",
                        "0.618 à 0.786 (sweet spot 0.705)",
                        "0.382 à 0.50 (sweet spot 0.44)",
                        "1.50 à 2.00"
                    ),
                    correctIndex = 1,
                    explanation = "La zone 0.618–0.786 (cœur à 0.705) offre un équilibre idéal entre forte probabilité de réaction et Stop-Loss serré."
                ),
                QuizQuestion(
                    id = "qff_6",
                    question = "À quoi servent principalement les extensions négatives Fibonacci (-0.272 et -0.618) ?",
                    options = listOf(
                        "À calculer la taille du lot",
                        "À fixer des objectifs Take-Profit précis au-delà de l'ancien sommet ou creux (0.00)",
                        "À supprimer le spread sur MT5",
                        "À détecter la session asiatique"
                    ),
                    correctIndex = 1,
                    explanation = "TP1 est souvent placé à 0.00 (ancien sommet/creux), puis TP2 à -0.272 et TP3 à -0.618."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_snd_bases",
            title = "Maîtrise des 4 Bases SND",
            subtitle = "DBR, RBR, RBD, DBD, lignes proximale/distale & bases fraîches",
            badge = "Offre/Dem.",
            tone = AccentTone.GREEN,
            questions = listOf(
                QuizQuestion(
                    id = "qsnd_1",
                    question = "Que signifie DBR (Drop-Base-Rally) et quel type de zone crée-t-il ?",
                    options = listOf(
                        "Une zone de Demande (achat) de retournement haussier",
                        "Une zone d'Offre (vente) de continuation baissière",
                        "Une zone neutre à ignorer",
                        "Un indicateur de volume MT5"
                    ),
                    correctIndex = 0,
                    explanation = "Après une chute (Drop) et une pause serrée (Base), le départ explosif vert (Rally) révèle une forte Demande."
                ),
                QuizQuestion(
                    id = "qsnd_2",
                    question = "Quelle figure SND utilise-t-on pour rejoindre une tendance HAUSSIÈRE déjà en cours ?",
                    options = listOf(
                        "RBD (Rally-Base-Drop)",
                        "RBR (Rally-Base-Rally)",
                        "DBD (Drop-Base-Drop)",
                        "Double Sommet"
                    ),
                    correctIndex = 1,
                    explanation = "Le RBR est une base de continuation haussière : on achète le 1er repli sur la pause entre deux rallyes."
                ),
                QuizQuestion(
                    id = "qsnd_3",
                    question = "Quelle est la différence entre RBD et DBD ?",
                    options = listOf(
                        "RBD est un retournement baissier (Offre), DBD est une continuation baissière (Offre)",
                        "RBD sert à acheter, DBD sert à vendre",
                        "DBD n'a jamais de Base",
                        "Aucune différence"
                    ),
                    correctIndex = 0,
                    explanation = "Les deux créent des zones d'Offre (vente) : RBD termine une hausse, alors que DBD poursuit une baisse."
                ),
                QuizQuestion(
                    id = "qsnd_4",
                    question = "Lors du tracé d'une zone SND, à quoi correspondent la Ligne Proximale et la Ligne Distale ?",
                    options = listOf(
                        "Proximale = Entrée (bord proche du prix) • Distale = Stop-Loss (mèche extrême de la base)",
                        "Proximale = Take-Profit • Distale = Spread",
                        "Les deux servent uniquement à mesurer le levier",
                        "Elles remplacent la session de Londres"
                    ),
                    correctIndex = 0,
                    explanation = "On entre idéalement sur la ligne Proximale et on invalide la zone derrière la ligne Distale."
                ),
                QuizQuestion(
                    id = "qsnd_5",
                    question = "Combien de bougies compose idéalement une « bonne » Base (Base A+) ?",
                    options = listOf(
                        "1 à 3 petites bougies serrées suivies d'un départ explosif (ERC)",
                        "15 à 25 bougies lentes en range",
                        "Une seule grande bougie plate sans mouvement après",
                        "Plus de 40 bougies"
                    ),
                    correctIndex = 0,
                    explanation = "Une Base courte suivie de bougies impulsives (ERC + FVG) montre un déséquilibre net entre acheteurs et vendeurs."
                ),
                QuizQuestion(
                    id = "qsnd_6",
                    question = "Pourquoi privilégier le 1er retour (zone fraîche) sur une base SND ?",
                    options = listOf(
                        "Parce que le broker réduit le spread uniquement au 1er retour",
                        "Parce qu'à chaque retest, les ordres institutionnels restants dans la base s'épuisent",
                        "Parce que le 3e retour rapporte toujours plus",
                        "Parce qu'il est interdit d'entrer après le 1er retour"
                    ),
                    correctIndex = 1,
                    explanation = "Une zone déjà testée 2 ou 3 fois a absorbé la majorité de ses ordres en attente et risque davantage de casser."
                )
            )
        ),
        QuizDefinition(
            id = "quiz_liquidity_amd",
            title = "Liquidité & AMD (PO3)",
            subtitle = "BSL/SSL, Inducement, Trendline, Asian High/Low, IRL↔ERL & Judas Swing",
            badge = "Institutionnel",
            tone = AccentTone.RED,
            questions = listOf(
                QuizQuestion(
                    id = "qliq_1",
                    question = "Où se trouvent exactement la BSL (Buy-Side Liquidity) et la SSL (Sell-Side Liquidity) ?",
                    options = listOf(
                        "BSL au-dessus des sommets égaux (EQH) • SSL sous les creux égaux (EQL)",
                        "BSL sous les supports • SSL au-dessus des résistances",
                        "Uniquement sur le RSI (14)",
                        "Sur les moyennes mobiles 200"
                    ),
                    correctIndex = 0,
                    explanation = "Les stops des vendeurs s'accumulent au-dessus des sommets (BSL) et ceux des acheteurs sous les creux (SSL)."
                ),
                QuizQuestion(
                    id = "qliq_2",
                    question = "Quel est le rôle de l'Inducement (IDM) en SMC ?",
                    options = listOf(
                        "Servir d'appât pour piéger les entrées précoces avant que le prix ne touche le vrai OB / FVG",
                        "Remplacer le Take-Profit",
                        "Réduire le spread sur MT5",
                        "Indiquer la fin de la semaine"
                    ),
                    correctIndex = 0,
                    explanation = "Attendre le balayage de l'IDM évite de devenir soi-même la liquidité juste devant l'Order Block institutionnel."
                ),
                QuizQuestion(
                    id = "qliq_3",
                    question = "Que font souvent les institutions face à une ligne de tendance (Trendline) très « propre » touchée 3 ou 4 fois ?",
                    options = listOf(
                        "Elles la respectent éternellement",
                        "Elles la percent rapidement pour balayer les stops accumulés dessous/dessus avant de repartir",
                        "Elles ferment le marché de l'or",
                        "Elles doublent le levier"
                    ),
                    correctIndex = 1,
                    explanation = "La cassure brutale d'une trendline liquide la cascade de Stop-Loss et alimente le vrai mouvement institutionnel."
                ),
                QuizQuestion(
                    id = "qliq_4",
                    question = "Comment le prix voyage-t-il en permanence entre IRL et ERL ?",
                    options = listOf(
                        "Il alterne entre liquidité interne (FVG/OB) et liquidité externe (Swing High/Low)",
                        "Il ne touche jamais les FVG",
                        "Il reste bloqué toute la journée en Asie",
                        "Il monte uniquement en ligne droite"
                    ),
                    correctIndex = 0,
                    explanation = "Le cycle de livraison du prix suit la boucle : IRL (FVG/OB) → ERL (sommet/creux) → IRL → ERL."
                ),
                QuizQuestion(
                    id = "qliq_5",
                    question = "Que signifient les 3 lettres du cycle AMD (Power of Three) ?",
                    options = listOf(
                        "Achat – Marge – Dividende",
                        "Accumulation – Manipulation – Distribution",
                        "Analyse – Moyenne – Drawdown",
                        "Asie – Midi – Dimanche"
                    ),
                    correctIndex = 1,
                    explanation = "Le marché accumule (range Asie), manipule (Judas Swing qui balaye un bord), puis distribue dans la vraie direction."
                ),
                QuizQuestion(
                    id = "qliq_6",
                    question = "Dans un AMD Haussier (PO3 Bullish), qu'est-ce que le « Judas Swing » ?",
                    options = listOf(
                        "Une fausse cassure baissière sous le range asiatique pour piéger les vendeurs avant la vraie hausse",
                        "La clôture définitive de la semaine",
                        "Un indicateur de tendance sur Free Chart",
                        "Un ordre Take-Profit trop éloigné"
                    ),
                    correctIndex = 0,
                    explanation = "Le Judas Swing correspond à la phase M (Manipulation) qui crée souvent le plus bas de la journée sur XAUUSD."
                )
            )
        )
    )
}
