# Atelier connecté — Les Saveurs de Parmentier

Dépôt du projet semestriel (Tech Lead × NoCode). Pour l'instant : **uniquement la chaîne CI/CD**.

## Flux

```
feature/* ──PR──▶ develop ──▶ staging (déploiement auto)
                     │
                     └──PR──▶ main ──▶ production (déploiement auto)
```

Chaque Pull Request obtient aussi une URL de prévisualisation (sur le projet de staging).

## Workflows

| Fichier | Déclencheur | Rôle |
| --- | --- | --- |
| `ci.yml` | PR + push sur `main` / `develop` | Lint, tests, build des Functions ; validation de `firebase.json` |
| `preview.yml` | PR | URL de prévisualisation Hosting (7 jours), projet staging |
| `deploy.yml` | push sur `develop` → staging, `main` → production, ou manuel | Déploie Functions, règles et index Firestore, Hosting |

Les étapes s'activent d'elles-mêmes quand les dossiers/fichiers correspondants apparaissent
(`functions/`, `firestore.rules`, `firestore.indexes.json`, `public/`).

## Configuration GitHub à faire une fois

1. Créer **2 projets Firebase** (staging et production) ; le plan **Blaze** est requis pour les Cloud Functions.
2. Settings → Environments : créer `staging` et `production`.
3. Dans **chaque** environnement, ajouter :
   - le **secret** `FIREBASE_SERVICE_ACCOUNT` : clé JSON d'un compte de service du projet correspondant ;
   - la **variable** `FIREBASE_PROJECT_ID` : l'identifiant du projet correspondant.
4. Sur `production` : activer « Required reviewers » pour exiger une approbation avant déploiement.
5. Protéger `main` et `develop` : PR obligatoire et job CI vert avant merge.

## Sécurité (dépôt public)

- Ne jamais committer de clé JSON, `.env` ou identifiants : tout passe par les secrets GitHub.
- Les PR venant de forks n'ont pas accès aux secrets ; `preview.yml` les ignore.
