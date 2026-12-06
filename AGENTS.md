# Flobaet

Monorepo: Spring Boot 4 / Java 25 API (`backend/`, Maven, JPA + H2) and React 19 / TypeScript / Vite SPA (`frontend/`). Conventions per area live in skills: `backend-spring`, `backend-tests`, `frontend-react` (`.claude/skills/`). Read the matching one before touching that area.

The calculation engine lives in `be.flobaet.pricing` and never imports Spring; its README (`backend/src/main/java/be/flobaet/pricing/README.md`) describes the notation. Read it before touching that package.

## Set up a fresh checkout

- Frontend: `cd frontend && npm ci` (or `make install`). No env files needed.
- Backend: nothing to install; `./mvnw` downloads dependencies. Java 25 required.
- e2e (optional): `cd e2e && npm install && npx playwright install chromium`.

## Run

- Backend: `cd backend && ./mvnw spring-boot:run` (port 8080; Swagger at `/swagger-ui.html`). Pass `--server.port=<port>` via `-Dspring-boot.run.arguments=--server.port=<port>`.
- Frontend: `cd frontend && npm run dev -- --port <port> --strictPort`. The Vite proxy forwards `/api` to `localhost:8080`, so start a backend for pages that call the API.

## Validation (same as `.claude/agents/factory/scripts/checks.sh`)

```bash
cd backend && ./mvnw -B -q test
cd frontend && npm ci && npm run lint && npm run build   # build = tsc -b + vite build
```

`make e2e` runs the Playwright tests (starts both servers on fixed ports 8080/5173); it is not part of `.claude/agents/factory/scripts/checks.sh`.

