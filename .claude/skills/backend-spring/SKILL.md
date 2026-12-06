---
name: backend-spring
description: Conventions et procédure pour écrire du code backend dans ce monorepo (Java 25, Spring Boot 4, Maven, JPA + H2). À utiliser pour créer ou modifier des contrôleurs, services, entités, repositories, DTO ou tests dans backend/.
---

# Backend : Java 25 + Spring Boot 4 (Maven)

Package racine : `be.flobaet` dans `backend/src/main/java/`. Starters : webmvc, actuator, validation, data-jpa, h2.

## Structure (par couche)
Packages sous `be.flobaet` :
```
config/         configuration (SecurityFilterChain, OpenAPI)
controller/     REST, préfixe /api/<ressource>
service/        logique métier, @Transactional si écriture
repository/     interfaces Spring Data JPA
model/          entités JPA
dto/            DTO de l'API (records XxxRequest / XxxResponse)
dto/external/   DTO des APIs externes à la nôtre (records)
utils/          classes utilitaires (statiques, sans état)
pricing/        moteur de calcul pur, sans dépendance Spring (vérifié par test d'architecture) ; voir backend/src/main/java/be/flobaet/pricing/README.md
```
Pas de package par fonctionnalité : on range par couche. `controller/` n'est pas dans la liste de départ mais est nécessaire aux endpoints REST.

## Règles de code
- Java moderne : `record` pour les DTO, switch expressions, `Optional` en retour de recherche.
- Ne jamais exposer une entité JPA dans l'API : mapper vers un DTO record (`dto/`). Les réponses d'APIs tierces sont désérialisées dans `dto/external/`, jamais réutilisées comme DTO de notre API.
- Injection par constructeur (pas de `@Autowired` sur champ).
- Contrôleurs fins : validation (`@Valid`, contraintes Jakarta sur les records de requête), délégation au service, codes HTTP corrects (201 + `Location` à la création, 404 si absent, 400 si invalide).
- Erreurs : exceptions métier + un `@RestControllerAdvice` unique renvoyant `ProblemDetail`.
- Entités : `@Entity`, id `Long` avec `@GeneratedValue`, constructeur sans argument protégé, pas de Lombok.
- Endpoints sous `/api/**` (le frontend proxifie `/api`) ; JSON en camelCase.
- Config dans `application.properties` ; H2 en mémoire (données non persistées). Pas de nouvelle dépendance sans accord.

## Documentation OpenAPI
- Dépendance : `springdoc-openapi-starter-webmvc-ui` (version compatible Spring Boot 4, à vérifier avant ajout). Spec sur `/v3/api-docs`, UI sur `/swagger-ui.html`.
- Chaque endpoint est documenté : `@Operation(summary, description)` sur la méthode, `@ApiResponse` pour chaque code retourné (succès + 400/401/403/404 pertinents), `@Tag` sur le contrôleur.
- Les DTO (`dto/`) portent `@Schema(description, example)` sur le record et ses champs ; les contraintes Jakarta sont reprises automatiquement.
- Le schéma de sécurité est déclaré une seule fois (bean `OpenAPI` avec `SecurityScheme`) et référencé via `@SecurityRequirement` sur les contrôleurs.
- Les erreurs sont documentées avec le schéma `ProblemDetail`.

## Sécurité
- Dépendance : `spring-boot-starter-security`. Un seul `SecurityFilterChain` (package `config/`), politique **deny by default** : `anyRequest().authenticated()`.
- **Chaque endpoint est sécurisé** : aucun endpoint public sauf exceptions explicites listées dans le `SecurityFilterChain` (`/actuator/health`, et la doc OpenAPI uniquement hors production). Toute nouvelle exception est signalée à l'utilisateur.
- Autorisation par méthode : `@PreAuthorize` (rôles/permissions) sur chaque méthode de contrôleur ou de service ; activer `@EnableMethodSecurity`.
- API stateless sous `/api/**` : pas de session, CSRF désactivé uniquement pour cette API stateless, CORS limité à l'origine du frontend.
- Ne jamais logguer de secrets ni de jetons ; secrets via variables d'environnement, pas dans `application.properties`.
- Tests : `@WithMockUser` ou `spring-security-test` ; pour chaque endpoint, un test 401 (non authentifié) et un test 403 (rôle insuffisant) en plus du cas nominal.

## Tests
- Unitaires purs (JUnit 5 + AssertJ) pour services et logique.
- `@WebMvcTest` pour les contrôleurs, `@DataJpaTest` pour les repositories, `@SpringBootTest` seulement si nécessaire.
- Tests de sécurité : voir la section Sécurité.
- Un test par comportement, nommé selon le comportement (`createReturns201WhenValid`).

## Workflow
1. Lire le code voisin et suivre ses patterns.
2. Écrire code + tests.
3. Vérifier : `cd backend && ./mvn clean install`.
4. Si le contrat d'API change, prévenir côté frontend (voir la skill `frontend-react`) : types dans `frontend/src/types/`.
