# Scalable Task Tracking Platform

Java 17 + Spring Boot reference project showcasing modular services (users, tasks, analytics-ready data) with PostgreSQL.
This mirrors the "Scalable Task Tracking Platform" entry on your resume.

## Features
- REST APIs for Tasks (CRUD + status update)
- JPA + PostgreSQL, ready for Docker Compose
- Room to add JWT auth, Redis caching, ELB/Auto Scaling when deploying to AWS

## Quick start
```bash
# build
mvn -q -DskipTests package

# run infra + app
docker compose up --build
```

Then visit `http://localhost:8080/api/tasks`

## API (sample)
- `GET /api/tasks` → list tasks
- `POST /api/tasks` with JSON body `{ "title": "Write README" }`
- `GET /api/tasks/{id}`
- `PATCH /api/tasks/{id}/status?status=IN_PROGRESS`

## Project structure
```
src/main/java/com/paridhi/tasktracker/...
src/main/resources/application.properties
Dockerfile
docker-compose.yml
```

## Next steps (to mirror your resume bullets)
- Add JWT filter and secure endpoints
- Add Redis cache for list endpoints
- Containerize and deploy behind an ALB with Auto Scaling on AWS
- Add CloudWatch log collection and alarms
```

# CI
A simple GitHub Actions workflow is provided to build & test.
