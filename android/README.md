# Application Android (Kotlin, Jetpack Compose)

## Lancer

Ouvrir le dossier `android/` dans Android Studio (JDK 17 ou plus), puis lancer `app`.
Sans `app/google-services.json`, la version debug utilise une **fausse authentification** :
e-mail valide et mot de passe d'au moins 8 caractères.
Le début de l'e-mail choisit le rôle : `admin@…`, `gerant@…`, `employe@…`.

```bash
./gradlew testDebugUnitTest   # tests unitaires
./gradlew installDebug        # installer sur un appareil ou un émulateur
```

## Brancher Firebase

1. Déclarer l'application `fr.saveursparmentier.atelier` dans le projet Firebase de staging.
2. Placer `google-services.json` dans `android/app/` (ignoré par Git).
3. Activer Authentication > E-mail / mot de passe et **désactiver la création de compte par
   les utilisateurs** (réglage « User actions » ; les comptes viennent du back-office).

Drapeaux (debug uniquement) : `-PuseFakeAuth=true`, `-PuseAuthEmulator=true`
(émulateur Auth sur le port 9099).

## Architecture MVVM

| Dossier | Rôle |
| --- | --- |
| `features/auth/model` | Données et règles : modèles, rôles, `repository/` |
| `features/auth/viewmodel` | État des écrans (`StateFlow`) et actions |
| `features/auth/view` | Composables : affichent l'état, remontent les actions |
| `features/home/view` | Accueil provisoire |
| `core/`, `di/`, `ui/theme/` | Validateurs, câblage Hilt, thème |

La View ne parle qu'au ViewModel, le ViewModel qu'au contrat `AuthRepository`.

## Rôles

Lus dans le custom claim Firebase `role` : `admin`, `gerant` ou `employe`. Il est posé côté
serveur (Admin SDK), jamais par l'application. Les droits réels doivent être vérifiés par
les Security Rules et l'API.
