# Golden pip Scalper

Application Android (Kotlin & Jetpack Compose, mode sombre bleu / vert / rouge) dédiée à l'apprentissage du trading pour débutants et à la maîtrise de **XAUUSD (Or)**.

## Contenu de l'application

- **Parcours en 6 étapes** (fidèle à l'infographie de référence, visualisable en plein écran avec zoom) :
  1. Les bases (marchés, ordres, spread, levier, marge, pips & lots)
  2. Analyse technique et graphiques (S/R, figures chartistes, chandeliers, RSI, MACD, moyennes mobiles)
  3. Stratégie et gestion du risque (money management, R:R, taille de lot, SL/TP)
  4. Trading en démo & psychologie (émotions, discipline, journal de trading)
  5. Passage en réel (petit capital, micro-lots, défi interactif des 30 trades)
  6. Optimisation et scalabilité (métriques de performance, compte propre / prop firm)
- **Spécial XAUUSD** : fiche technique (100 oz), calculateur de lot & R:R en temps réel, sessions de trading (GMT) et facteurs macroéconomiques (DXY, Fed, CPI, NFP).
- **Stratégies SMC & SND** : schémas visuels et guides détaillés **Smart Money Concepts** (BOS, CHoCH, Liquidity Sweep, Order Block, FVG, Premium/Discount) et **Supply & Demand** (DBR, RBR, RBD, DBD).
- **Graphiques interactifs** : chandeliers XAUUSD avec zoom/défilement, inspection OHLC au toucher, EMA 9/21, zones S/R, plans SL/TP, RSI (14), MACD et scénarios SMC/SND.
- **Quiz interactifs** : 9 quiz corrigés (45 questions) avec explications pédagogiques et suivi de progression local.
- **Guides pratiques** : **MetaTrader 5** (avec simulateur d'ordre) et **Free Chart** (avec checklist pré-trade).

## Obtenir l'APK de debug via GitHub

Le projet inclut le workflow GitHub Actions `.github/workflows/android-debug.yml`.

1. Poussez ce dépôt sur GitHub (branche `main` ou `master`).
2. Ouvrez l'onglet **Actions** dans votre dépôt GitHub.
3. Sélectionnez l'exécution **Android Debug APK**.
4. Téléchargez le fichier `Golden-pip-Scalper-debug-apk` dans la section **Artifacts** pour récupérer `app-debug.apk`.

## Compilation locale (Android Studio / CLI)

Prérequis : **JDK 17+** et Android SDK.

```bash
chmod +x gradlew
./gradlew :app:assembleDebug
```

L'APK généré se trouve dans :

```text
app/build/outputs/apk/debug/app-debug.apk
```

> Remarque : si `debug.keystore` n'existe pas en local, décodez `debug.keystore.base64` (`base64 -d debug.keystore.base64 > debug.keystore`) ou générez un keystore de debug avec `keytool`.
