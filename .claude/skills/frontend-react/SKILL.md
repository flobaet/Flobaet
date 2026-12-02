---
name: frontend-react
description: Conventions et procédure pour écrire du code frontend dans ce monorepo (React 19, TypeScript, Vite). À utiliser pour créer ou modifier des composants, hooks, appels API ou styles dans frontend/.
---

# Frontend : React 19 + TypeScript + Vite

Code dans `frontend/src/`. Le backend est joignable via le proxy Vite : toujours appeler `/api/...` en chemin relatif (jamais `http://localhost:8080`).

## Structure
```
src/
  api/          clients HTTP typés (un fichier par ressource)
  components/   composants UI réutilisables (un dossier ou fichier par composant)
  features/     écrans/fonctionnalités (composants + hooks propres à la feature)
  hooks/        hooks partagés
  types/        types partagés (miroir des DTO backend)
```
Créer les dossiers à la demande, ne pas les anticiper.

## Règles de code
- Composants fonctionnels uniquement, un composant par fichier, nom en PascalCase (`UserList.tsx`), export par défaut pour le composant principal.
- TypeScript strict : pas de `any`, types explicites pour les props (`type Props = {...}`) et les réponses d'API.
- Hooks : `useState`/`useEffect` pour l'état local ; extraire un hook `useXxx` dès que la logique d'appel API est réutilisée. Gérer les trois états : chargement, erreur, succès.
- Les appels réseau passent par `src/api/` (fonction `fetch` typée qui vérifie `res.ok` et lève une erreur), jamais directement dans le JSX.
- Dans `useEffect` avec `fetch`, annuler via `AbortController` au démontage.
- Les types des DTO reflètent exactement les records Java du backend (mêmes noms de champs, camelCase).
- Styles : CSS simple par composant (`Composant.css`) ou `index.css` global ; pas de nouvelle lib de style sans accord.
- Design system : la référence visuelle (couleurs, typographie, espacements, composants) est dans `doc/Design-system.html`. La lire avant de créer ou modifier de l'UI et la respecter.
- Accessibilité : éléments sémantiques (`main`, `button`, `label`), `alt` sur les images.
- Pas de nouvelle dépendance sans la justifier à l'utilisateur.

## Workflow
1. Lire le code voisin et suivre ses patterns.
2. Écrire le code.
3. Vérifier : `cd frontend && npm run build` (inclut `tsc -b`) et `npm run lint` s'il existe.
4. Si un endpoint backend est nécessaire et absent, le signaler (voir la skill `backend-spring`).
