# Étude de recherche personnelle : Le patron d'architecture MVVM sous Android

**Projet :** Application mobile « Recense Pro » (Java / Android)  
**Objectif :** Comprendre l'intérêt du patron **MVVM (Model – View – ViewModel)** avec `ViewModel` et `LiveData` pour structurer et fiabiliser une application Android connectée à une API REST.

---

## 1. Qu'est-ce que le patron MVVM ?

Le patron **MVVM (Model – View – ViewModel)** sépare l'application en trois couches aux responsabilités bien distinctes :

```
┌──────────────────┐       observe (LiveData)       ┌──────────────────┐       appelle       ┌──────────────────┐
│       View       │ <────────────────────────────  │    ViewModel     │ ──────────────────> │    Repository    │
│  (Activity/XML)  │  ───────────────────────────>  │ (État + Logique) │ <────────────────── │ (Retrofit + API) │
└──────────────────┘       actions utilisateur      └──────────────────┘    données/erreurs  └──────────────────┘
```

1. **Model (Modèle & Repository) :** Représente les données métier (`Personne`, `Localisation`) et la source de données (`ApiService`, `RetrofitClient`), idéalement encapsulées dans un `Repository`.
2. **View (Vue — `Activity` / `Fragment` / XML) :** S'occupe uniquement de l'affichage à l'écran et de la transmission des interactions utilisateur au `ViewModel`. Elle ne contient ni appels Retrofit directs ni logique métier.
3. **ViewModel (`androidx.lifecycle.ViewModel`) :** Détient et gère les données destinées à l'interface (`LiveData`) ainsi que la logique de présentation. Il ne conserve aucune référence vers une `Activity` ou une `View` (ce qui évite les fuites mémoire).

---

## 2. Le rôle de `ViewModel` face à la rotation de l'écran

### Le problème actuel dans une `Activity` classique
Dans l'implémentation actuelle de **Recense Pro**, lorsque l'utilisateur tourne son téléphone (changement de configuration : portrait ↔ paysage), Android **détruit et recrée** entièrement `MainActivity` (appel de `onDestroy()` puis `onCreate()`). Conséquences :
- L'état en mémoire (liste chargée, texte de recherche, progression) est perdu.
- `charger()` relance inutilement une requête HTTP vers `/api/v1/personnes`.
- Si une requête Retrofit était en cours au moment de la rotation, son callback risque de s'exécuter sur une `Activity` déjà détruite.

### La solution apportée par `ViewModel`
Un `ViewModel` possède un **cycle de vie plus long** que celui de l'`Activity` : il survit automatiquement aux rotations d'écran et n'est détruit (`onCleared()`) que lorsque l'écran est définitivement fermé (`finish()`).
- Au moment de la rotation, la nouvelle instance de `MainActivity` récupère **le même `PersonneViewModel`** via `new ViewModelProvider(this).get(PersonneViewModel.class)`.
- La liste des citoyens déjà téléchargée est immédiatement réaffichée sans nouvel appel réseau.

---

## 3. Le rôle de `LiveData` (réactivité et cycle de vie)

`LiveData<T>` est un conteneur de données **observable et conscient du cycle de vie** (*lifecycle-aware*) :
- L'`Activity` s'abonne dans `onCreate()` via :
  ```java
  viewModel.getPersonnes().observe(this, personnes -> {
      adapter.setPersonnes(personnes);
      tvVide.setVisibility(personnes.isEmpty() ? View.VISIBLE : View.GONE);
  });
  ```
- **Sécurité :** `LiveData` ne notifie la `View` que si celle-ci est dans un état actif (`STARTED` ou `RESUMED`). Si l'utilisateur a quitté l'application pendant l'appel Retrofit, aucune mise à jour UI n'est déclenchée sur un écran détruit (zéro `NullPointerException` ou fuite mémoire).
- **Mise à jour automatique :** Dès que `MutableLiveData.setValue(...)` ou `postValue(...)` est appelé après la réponse de l'API, tous les observateurs actifs mettent à jour l'interface automatiquement.

---

## 4. Ce que MVVM apporterait concrètement à « Recense Pro »

| Aspect | Sans MVVM (actuel) | Avec MVVM (`ViewModel` + `LiveData` + `Repository`) |
| :--- | :--- | :--- |
| **Séparation des responsabilités** | `PersonneFormActivity` gère à la fois les widgets XML, la validation, les `Call<...>` Retrofit et les dialogues d'erreur | L'`Activity` observe `uiState` / `fieldErrors` ; le `PersonneViewModel` orchestre les appels via un `PersonneRepository` |
| **Rotation d'écran** | Perte de la liste et relance des requêtes réseau dans `MainActivity` et `StatistiquesActivity` | Données conservées en mémoire instantanément, notamment les 10 appels de `StatistiquesActivity` |
| **Testabilité** | Difficile de tester les `Activity` sans émulateur Android | Le `ViewModel` en pur Java se teste rapidement en test unitaire JUnit + Mockito sans appareil Android |
| **Réutilisation** | La logique de chargement des localisations est dupliquée entre `LocalisationsActivity` et `PersonneFormActivity` | Un `LocalisationRepository` partagé centralise les appels et peut même mettre en cache les localisations |

---

## Conclusion

L'adoption de **MVVM** constitue l'étape naturelle suivante pour faire passer **Recense Pro** d'un prototype pédagogique à une application Android de production : code plus propre, zéro perte d'état lors des rotations, et tests unitaires simplifiés de toute la logique applicative.
