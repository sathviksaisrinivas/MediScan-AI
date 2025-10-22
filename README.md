# MediScan-AI (Fullstack)
This repository is a starter fullstack project for a medical-scan AI platform.

Services included:
- `backend` — Spring Boot REST API (Java 17) with JWT auth, file upload, PostgreSQL integration.
- `ai-service` — Python FastAPI microservice exposing `/predict` (placeholder TensorFlow integration).
- `frontend` — React app (login, upload, view results).
- `docker-compose.yml` — Compose to run backend, ai-service, frontend, and postgres.

**Database**: PostgreSQL (configured via Docker).

## Quick start (development)
1. Build and run everything with Docker Compose:
```bash
docker-compose up --build
```

2. Backend API will be at `http://localhost:8080` by default.
3. Frontend will be at `http://localhost:3000`.
4. AI service will be at `http://localhost:8000` and exposes `/predict`.

## GitHub
Create a GitHub repo, then run from the project root:
```bash
git init
git add .
git commit -m "Initial commit - MediScan AI fullstack scaffold"
git branch -M main
git remote add origin https://github.com/<your-username>/mediscan-ai.git
git push -u origin main
```

## Notes
- The AI service includes a placeholder for TensorFlow/PyTorch model loading. Implement model loading & inference in `ai-service/app/main.py`.
- The backend expects the AI service to accept `multipart/form-data` or `base64` images at `/predict` and return JSON: `{ "label": "...", "confidence": 0.0 }`.
- Security: JWT skeleton is provided. Replace secret and hard-coded users for production.
