# mongostore

A simple Spring Boot 3.5 application (Java 21) using MongoDB for persistence and Thymeleaf for a minimal web UI to manage books and authors.

## Status

- CI: ![CI](https://github.com/MichaelBohn67/mongostore/actions/workflows/ci.yml/badge.svg)
- CodeQL: ![CodeQL](https://github.com/MichaelBohn67/mongostore/actions/workflows/codeql.yml/badge.svg)

## Features

- Domain: Book and Author
- Persistence: Spring Data MongoDB
- Web: Spring MVC + Thymeleaf templates (templates/books/*.html)
- Tests: JUnit 5, ArchUnit, Testcontainers (for MongoDB where needed)
- Code Style: Spotless (Google Java Format)
- Mutation Testing: PIT

## Getting started

Prerequisites:
- Java 21
- Gradle wrapper included (`./gradlew`)
- Optional for local dev: Docker + Docker Compose (to run MongoDB)

Build and test:
- Build: `./gradlew clean build`
- Run tests: `./gradlew test`
- Apply formatting: `./gradlew spotlessApply`
- Mutation tests (reports in build/reports/pitest): `./gradlew pitest`

Run the app:
- `./gradlew bootRun`
- App will start on `http://localhost:8080`

MongoDB options for local dev:
- Use Docker Compose (recommended on Linux): `docker compose up -d` (see compose.yaml)
- Or install MongoDB natively; see HELP.md for distro-specific notes.

Spring configuration (example):
- `spring.data.mongodb.uri=mongodb://root:secret@localhost:27017/mydatabase?authSource=admin`

## Project structure

- src/main/java/de/bohnottensen/mongostore/
  - Model/ (Author, Book)
  - controller/ (BookController)
  - repository/ (BookRepository)
  - service/ (BookQueryService, impl)
  - util/ (PriceCalculator)
- src/main/resources/templates/books/ (form/list/view)
- src/test/java/de/bohnottensen/mongostore/ (controller, repository, service, util, architecture)

## CI/CD

- GitHub Actions workflow runs on pushes and PRs to main/master:
  - Validates Gradle wrapper
  - Builds with Java 21
  - Runs Spotless check and tests (PIT is skipped for speed in CI)
- CodeQL analysis runs on PRs and weekly schedule.
- Dependabot keeps Gradle deps and GitHub Actions up to date.

To reproduce CI locally:
- `./gradlew clean build -x pitest`

## Contributing

- Keep diffs minimal and focused on the issue.
- Ensure tests pass: `./gradlew test`.
- Follow formatting: `./gradlew spotlessApply`.
- See .github/copilot-instructions.md for additional conventions and guidance.

## Help

See HELP.md for more detailed setup, Docker Compose, and testing/mutation testing guidance.
