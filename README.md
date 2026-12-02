# Flobaet

Monorepo : backend Java 25 / Spring Boot 4 (Maven) + frontend React / Vite / TypeScript.

```
backend/   API Spring Boot (port 8080)
frontend/  SPA React (port 5173, proxy /api -> 8080)
```

## Commandes

| Commande | Action |
|---|---|
| `make install` | installe les dépendances frontend |
| `make dev-backend` | lance l'API |
| `make dev-frontend` | lance le frontend |
| `make test` | tests backend + build frontend |
| `make e2e` | tests end-to-end Playwright (démarre backend et frontend) |
| `make build` | jar backend + bundle frontend |

## Documentation de l'API

Swagger UI (backend démarré via `make dev-backend`) : http://localhost:8080/swagger-ui.html
Spec OpenAPI : http://localhost:8080/v3/api-docs


## Links

- [Software factory](https://github.com/zazencodes/zazencodes-season-3/tree/main/src/software-factory-claude-code-v2)