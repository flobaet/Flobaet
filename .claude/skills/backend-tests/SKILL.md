---
name: backend-tests
description: Conventions et procédure pour écrire des tests backend dans ce monorepo (JUnit 5, AssertJ, Mockito, Spring Boot Test, Spring Security Test). À utiliser pour créer ou modifier des tests de services, contrôleurs, repositories ou utils dans backend/src/test/.
---

# Tests backend : JUnit 5 + AssertJ + Spring Boot Test

Tests dans `backend/src/test/java/be/flobaet/`, en miroir exact des packages de `main` (`service/`, `controller/`, `repository/`, `dto/`, `utils/`). Voir la skill `backend-spring` pour l'architecture et la sécurité.

## Choix du type de test
Critère : la nature de la classe testée.

- **Beaucoup de logique** (calculs, règles métier, transformations, branches nombreuses) → **test unitaire** : JUnit 5 + Mockito (`@ExtendWith(MockitoExtension.class)`), sans Spring, dépendances mockées. Typique pour `utils/` et les services riches en logique.
- **Classe avec des dépendances, un peu de logique et surtout de la coordination** (orchestration de repositories, services, clients externes) → **test d'intégration** : la classe étend `AbstractIntegrationTest`, avec le contexte Spring réel et H2 ; seules les APIs externes sont mockées.
- Cas particuliers :
  - `repository/` : test d'intégration (requêtes réelles sur H2).
  - `controller/` : la classe étend **`AbstractControllerTest`** (et non `AbstractIntegrationTest` directement) ; test via `MockMvc` (contrat HTTP + sécurité).
  - Appels vers APIs externes (`dto/external/`) : `MockRestServiceServer` ou serveur HTTP factice, jamais d'appel réseau réel.

En cas de doute : la logique se teste en unitaire, la coordination en intégration.

### `AbstractIntegrationTest`
Classe de base unique dans `src/test/java/be/flobaet/AbstractIntegrationTest.java` :
- `@SpringBootTest` + `@AutoConfigureMockMvc` (Spring Boot 4 : `org.springframework.boot.webmvc.test.autoconfigure`), `@ActiveProfiles("test")` ;
- centralise la configuration commune (mocks des clients externes via `@MockitoBean`, nettoyage de la base entre tests, helpers d'authentification).

### `AbstractControllerTest`
`src/test/java/be/flobaet/AbstractControllerTest.java`, `extends AbstractIntegrationTest` (même contexte Spring partagé) ; expose `MockMvc` (`@Autowired protected mockMvc`) et les helpers communs aux tests de contrôleur (authentification, sérialisation JSON). Tout test de `controller/` l'étend obligatoirement.

Les tests d'intégration n'ajoutent pas leurs propres `@SpringBootTest`/`@WebMvcTest`/`@DataJpaTest` : ils héritent de la base, pour partager un seul contexte Spring mis en cache. Si la classe n'existe pas encore, la créer d'abord.

## Règles
- Nom de classe : `XxxTests` ; nom de méthode décrivant le comportement : `createReturns201WhenRequestIsValid`.
- Structure Given / When / Then (commentaires facultatifs), un comportement par test.
- Assertions avec AssertJ (`assertThat`), pas d'assertions JUnit natives sauf `assertThrows` → préférer `assertThatThrownBy`.
- Mocks : `@Mock` + `@InjectMocks` en unitaire ; en intégration, `@MockitoBean` (Spring Boot 4, pas `@MockBean`), déclaré dans `AbstractIntegrationTest` pour ne pas multiplier les contextes.
- Données de test : builders/méthodes utilitaires privées ou classes dans `src/test/.../fixtures/`, pas de duplication.
- Tests indépendants et déterministes : pas d'ordre, pas d'horloge ni d'aléatoire réels (injecter `Clock`), pas de réseau.
- Ne pas tester le framework (getters, Spring Data générique) ; tester la logique et les contrats.
- Couvrir cas nominal, cas limites, erreurs (exceptions, `ProblemDetail`), validation (400).

## Sécurité (obligatoire pour chaque endpoint)
- `spring-security-test` : `@WithMockUser(roles = "...")` ou `jwt()`/`httpBasic` selon le mécanisme.
- Par endpoint : un test **401** (non authentifié), un test **403** (rôle insuffisant) et le cas nominal.
- Les tests de contrôleur étendent `AbstractControllerTest` : la vraie configuration de sécurité est donc appliquée.
- Requêtes d'écriture : ajouter `csrf()` seulement si le CSRF est activé.

## Contrat d'API
- Vérifier statut, en-têtes (`Location` à la création) et corps JSON avec `jsonPath`.
- Les erreurs doivent respecter `ProblemDetail` (`type`, `title`, `status`, `detail`).

## Workflow
1. Lire le code à tester et un test voisin ; suivre ses patterns.
2. Écrire le test (idéalement avant ou avec le code), le voir échouer pour la bonne raison.
3. Lancer : `cd backend && ./mvnw -q test` (ou `-Dtest=XxxTests` pour cibler).
4. Ne jamais désactiver un test (`@Disabled`) ni affaiblir une assertion pour le faire passer ; corriger le code ou signaler le problème.
