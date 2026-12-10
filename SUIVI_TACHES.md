# Suivi des tâches — Application mobile Android « Recense Pro » (Java)

> **Dossier du projet** : `C:\Users\MARC DIDIER\.gemini\antigravity\scratch\recense-pro-mobile`  
> **Package** : `com.recensepro.mobile`  
> **JDK configuré** : `C:\Program Files\Java\jdk-17` (Java 17)  
> **Android SDK configuré** : `C:\Android\Sdk` (`compileSdk 35`, `minSdk 24`)  
> **API Backend associée** : `C:\Users\MARC DIDIER\.gemini\antigravity\scratch\recense-pro` (port `8009`, `http://10.0.2.2:8009/`)

---

## Étape 0 — Préparer l'API backend (`recense-pro`)
- [x] **0.1** Configurer le backend `recense-pro` sur le port `8009` et exposer la compatibilité `/api/v1/personnes` (`localisationID`)
- [ ] **0.2** *(En local)* Démarrer MySQL et lancer l'API (`mvnw.cmd spring-boot:run`) pour vérifier `http://localhost:8009/api/v1/localisations`

## Étape 1 — Création et configuration du projet Android
- [x] **1.1** Créer le projet Gradle Kotlin DSL (`Recense Pro`, `com.recensepro.mobile`, Java 17, `minSdk 24`, `compileSdk 35`)
- [x] **1.2** Ajouter les dépendances (`retrofit:2.11.0`, `converter-gson:2.11.0`, `logging-interceptor:4.12.0`, `recyclerview:1.3.2`, `appcompat`, `material`)
- [x] **1.3** Configurer `AndroidManifest.xml` (`INTERNET`, `usesCleartextTraffic="true"`, déclaration de toutes les activités)
- [x] **1.4** Organiser les packages (`model`, `network`, `adapter`, `ui`) et externaliser les textes dans `res/values/strings.xml`
- [x] **1.5** Initialiser Git et créer le commit : `chore: initialisation du projet Android Recense Pro`

## Étape 2 — Les modèles (`package model`)
- [x] **2.1** Créer `LocalisationRequest.java`
- [x] **2.2** Créer `Localisation.java` (avec `@SerializedName(value = "localisationId", alternate = {"id"})` et `toString()`)
- [x] **2.3** Créer `PersonneRequest.java` (avec `localisationID`)
- [x] **2.4** Créer `Personne.java` (avec `getNomComplet()`)
- [x] **2.5** Créer `ErrorResponse.java`
- [x] **2.6** Créer `RegionCountResponse.java` *(Travail personnel : statistiques par région)*
- [x] **2.7** Commit Git : `feat: ajout des modeles JSON (Personne, Localisation, ErrorResponse)`

## Étape 3 — La couche réseau (`package network`)
- [x] **3.1** Créer `ApiService.java` (endpoints `personnes`, `localisations`, `region/{region}/count`, `localisation/{id}`)
- [x] **3.2** Créer `RetrofitClient.java` (`BASE_URL = "http://10.0.2.2:8009/"`, `HttpLoggingInterceptor`)
- [x] **3.3** Créer `ApiErrorUtils.java` (lecture propre de `ErrorResponse` + extraction par champ)
- [x] **3.4** Commit Git : `feat: ajout de la couche reseau Retrofit et gestion des erreurs`

## Étape 4 — L'écran Localisations
- [x] **4.1** Créer `res/layout/item_localisation.xml` et `res/layout/activity_localisations.xml`
- [x] **4.2** Créer `LocalisationAdapter.java` (clic simple pour voir les habitants + appui long pour supprimer)
- [x] **4.3** Créer `LocalisationsActivity.java` (ajout, liste, suppression avec confirmation et gestion 400/409, erreurs `setError` sur champs)
- [x] **4.4** Commit Git : `feat: ecran Localisations (liste, ajout, suppression)`

## Étape 5 — L'écran principal : liste et recherche des personnes
- [x] **5.1** Créer `res/layout/item_personne.xml` et `res/layout/activity_main.xml`
- [x] **5.2** Créer `PersonneAdapter.java`
- [x] **5.3** Créer `MainActivity.java` (liste, recherche par nom, `onResume()`, navigation vers Formulaire, Détail, Localisations et Statistiques)
- [x] **5.4** Commit Git : `feat: ecran principal avec liste, recherche et navigation`

## Étape 6 — Le formulaire de recensement
- [x] **6.1** Créer `res/layout/activity_personne_form.xml`
- [x] **6.2** Créer `PersonneFormActivity.java` (création POST + modification PUT, `DatePickerDialog`, `Spinner`, validation champ par champ via `EditText.setError(...)`)
- [x] **6.3** Commit Git : `feat: formulaire de recensement et modification avec validation par champ`

## Étape 7 — L'écran de détail
- [x] **7.1** Créer `res/layout/activity_personne_detail.xml`
- [x] **7.2** Créer `PersonneDetailActivity.java` (affichage complet, Modifier, Supprimer avec `AlertDialog`)
- [x] **7.3** Commit Git : `feat: ecran de detail d'une personne (modification et suppression)`

## Travail personnel & Bonus
- [x] **TP.1** Ajouter l'écran **Statistiques par région** (`StatistiquesActivity`, `StatistiqueRegionAdapter`, `activity_statistiques.xml`, `item_statistique_region.xml`) interrogeant les 10 régions du Cameroun
- [x] **TP.2** Validation côté mobile via `EditText.setError(...)` à partir de `ErrorResponse.getErrors()`
- [x] **TP.3** Externalisation complète des chaînes dans `res/values/strings.xml`
- [x] **TP.4** Rédiger l'étude **MVVM** (`RECHERCHE_MVVM.md` — 1 page minimum)
- [x] **Bonus 1** Écran `LocalisationPersonnesActivity` affichant les personnes d'une localisation au clic sur une ligne
- [x] **Bonus 2** Icône et nom d'application personnalisés (`ic_launcher`)
- [x] **TP.5** Commit Git : `feat: travail personnel (statistiques regions, setError, strings, MVVM, bonus)`

## Étape 8 — Compilation, tests unitaires et documentation
- [x] **8.1** Compiler le projet (`gradlew.bat assembleDebug`) et exécuter les tests unitaires (`gradlew.bat test`)
- [x] **8.2** Rédiger `README.md` (architecture, 4+ écrans, URL API, guide des 10 scénarios de l'étape 8)
- [x] **8.3** Commit Git : `docs: ajout du README, suivi et documentation`
- [ ] **8.4** *(En local par l'étudiant)* Tester les 10 scénarios sur l'émulateur Android, prendre les captures + vidéo (3 min max) et pousser sur GitHub (`recense-pro-mobile-<nom1>-<nom2>`)
