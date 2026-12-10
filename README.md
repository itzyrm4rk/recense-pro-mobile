# Recense Pro — Application Mobile Android (Java)

Application mobile Android développée en **Java** consommant l'API REST Spring Boot **Recense Pro** (BUCREP Cameroun) via **Retrofit 2** et **Gson**.

---

## Prérequis & Configuration

- **Android Studio** (SDK Android `C:\Android\Sdk`, `compileSdk 35`, `minSdk 24`)
- **JDK 17** (`C:\Program Files\Java\jdk-17`)
- **Backend Spring Boot `recense-pro`** démarré sur le port **`8009`** avec MySQL actif

### Adresse de l'API utilisée (`RetrofitClient.java`)
- **Téléphone physique en USB (configuration actuelle) :** `http://127.0.0.1:8009/` avec `adb reverse tcp:8009 tcp:8009`
- **Émulateur Android :** `http://10.0.2.2:8009/` (`10.0.2.2` pointe vers le `localhost` du PC)
- **Téléphone physique en Wi-Fi :** `http://<IP_DU_PC>:8009/` (ex. `http://192.168.1.169:8009/`)

---

## Architecture et Écrans

| Package | Rôle |
| :--- | :--- |
| `com.recensepro.mobile.model` | POJO JSON (`Localisation`, `LocalisationRequest`, `Personne`, `PersonneRequest`, `ErrorResponse`, `RegionCountResponse`) |
| `com.recensepro.mobile.network` | Couche réseau Retrofit (`ApiService`, `RetrofitClient`, `ApiErrorUtils`) |
| `com.recensepro.mobile.adapter` | Adaptateurs `RecyclerView` (`PersonneAdapter`, `LocalisationAdapter`, `StatistiqueRegionAdapter`) |
| `com.recensepro.mobile.ui` | Écrans (`MainActivity`, `LocalisationsActivity`, `PersonneFormActivity`, `PersonneDetailActivity`, `StatistiquesActivity`, `LocalisationPersonnesActivity`) |

### Écrans de l'application
1. **`MainActivity`** : Liste des citoyens recensés, recherche par nom, accès au formulaire de recensement (`FAB`), aux localisations et aux statistiques par région.
2. **`LocalisationsActivity`** : Liste des localisations, formulaire d'ajout, consultation des habitants au clic (bonus) et suppression par appui long (refusée par l'API si habitée).
3. **`PersonneFormActivity`** : Création (`POST`) et modification (`PUT`) d'une fiche citoyen avec `DatePickerDialog`, `RadioGroup`, `Spinner` et affichage des erreurs de validation directement sous chaque `EditText` via `setError(...)`.
4. **`PersonneDetailActivity`** : Détail complet d'un citoyen avec actions **Modifier** et **Supprimer**.
5. **`StatistiquesActivity`** *(Travail personnel)* : Répartition des recensés sur les **10 régions du Cameroun** (`GET /api/v1/personnes/region/{region}/count`).
6. **`LocalisationPersonnesActivity`** *(Bonus)* : Liste des personnes habitant une localisation donnée (`GET /api/v1/personnes/localisation/{id}`).

---

## Compilation & Tests unitaires

```powershell
cd "C:\Users\MARC DIDIER\.gemini\antigravity\scratch\recense-pro-mobile"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
.\gradlew.bat assembleDebug test
```

---

## Scénarios de test (Étape 8)

| N° | Scénario | Résultat attendu |
| :-: | :--- | :--- |
| 1 | Ajouter `Sud / Mvila / Ebolowa 1er / Nko'ovos` | Localisation ajoutée et visible dans la liste |
| 2 | Ajouter la même localisation une 2e fois | Message « Cette localisation existe déjà » (`409`) |
| 3 | Recenser une personne complète | Retour à la liste, personne affichée avec âge et quartier |
| 4 | Recenser avec la même CNI | Dialogue « Impossible d'enregistrer » (`409`) |
| 5 | Recenser sans sexe, tél `22233`, nom vide | Erreurs affichées sous chaque champ (`setError`) + dialogue (`400`) |
| 6 | Rechercher `mba` dans l'accueil | Filtrage des fiches correspondantes |
| 7 | Modifier profession et localisation | Détail mis à jour après retour |
| 8 | Appui long puis supprimer localisation habitée | Refusé avec message `400` |
| 9 | Supprimer une fiche depuis le détail | Retour à la liste, fiche disparue |
| 10 | Arrêter l'API puis rechercher | Toast « Serveur injoignable », aucun crash |

---

## Étude MVVM

Voir [RECHERCHE_MVVM.md](RECHERCHE_MVVM.md).
