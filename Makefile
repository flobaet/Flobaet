.PHONY: e2e install dev-backend dev-frontend build test clean

install:
	cd frontend && npm install

dev-backend:
	cd backend && ./mvnw spring-boot:run

dev-frontend:
	cd frontend && npm run dev

build:
	cd backend && ./mvnw -q package
	cd frontend && npm run build

test:
	cd backend && ./mvnw -q test
	cd frontend && npm run build

clean:
	cd backend && ./mvnw -q clean
	rm -rf frontend/dist

e2e:
	cd e2e && npm install && npx playwright install chromium && npx playwright test
