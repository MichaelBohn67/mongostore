# GitHub Copilot Instructions for this Repository

These instructions tell GitHub Copilot Chat and code-completion tools how to assist effectively in this project. Keep these up to date when the project evolves.

Project: mongostore (Spring Boot + MongoDB + Thymeleaf)
Language/Build: Java 21, Gradle, Spring Boot 3.5

1) Project overview
- Purpose: Manage books and authors, exposing a simple CRUD web UI with Thymeleaf and persistence on MongoDB.
- Key packages
  - de.bohnottensen.mongostore.Model: Domain model (Book, Author)
  - de.bohnottensen.mongostore.controller: Web controllers (BookController)
  - de.bohnottensen.mongostore.repository: Spring Data MongoDB repositories (BookRepository)
  - de.bohnottensen.mongostore.service: Query services (BookQueryService, impl)
  - de.bohnottensen.mongostore.util: Utility classes (PriceCalculator)
- Views: src/main/resources/templates/books/*.html

2) How to build and run
- Build: ./gradlew clean build
- Run app: ./gradlew bootRun
- Run tests: ./gradlew test
- Mutation testing (PIT): ./gradlew pitest (outputs reports in build/reports/pitest)
- Java version: 21 (Gradle toolchain configured)

3) Development conventions
- Code style: Spotless with Google Java Format 1.22.0 is enforced.
  - Check: ./gradlew spotlessCheck
  - Apply: ./gradlew spotlessApply
- Tests: JUnit 5; Spring Boot test starter; ArchUnit tests in src/test/java/de/bohnottensen/mongostore/architecture
- Persistence: Use Spring Data repositories (avoid manual MongoTemplate unless justified).
- Controller endpoints should remain simple and delegate to services when logic grows.

4) Boundaries for Copilot contributions
- Prefer minimal diffs that solve the issue, with clear reasoning in PR descriptions.
- Maintain or improve existing test coverage. If behavior changes, update or add tests accordingly.
- Keep public APIs backward compatible unless the issue explicitly requests a breaking change.
- Avoid introducing new libraries unless absolutely necessary; prefer standard Spring Boot/Data/Thymeleaf.
- Follow existing package structure and naming conventions.

5) Typical tasks and patterns
- Add repository methods: Prefer Spring Data query derivation or @Query before custom implementations.
- Add service methods: Keep transactional boundaries at the service layer if needed; validate inputs.
- Add controller endpoints: Map using @GetMapping/@PostMapping, validate using javax/jakarta validation annotations and BindingResult.
- Update Thymeleaf templates: Keep model attribute names consistent with controllers.
- Write tests: Place alongside corresponding package in src/test/...; use @DataMongoTest or Testcontainers for repository/integration tests as appropriate.

6) Running MongoDB locally
- This project uses Testcontainers for tests; for local dev runs, you can use Docker with docker compose if needed. See compose.yaml if present.

7) Files to consult first
- AI_RULES.md: Organization-level rules for AI assistants (follow strictly).
- HELP.md: Onboarding help and common commands.
- build.gradle: Dependencies, plugins (Spotless, PIT), Java version.
- settings.gradle: Project settings.

8) Security and secrets
- Never hardcode credentials or connection strings. Use Spring Boot configuration in application.properties or environment variables.
- Do not commit secrets. If secrets are accidentally introduced, rotate and remove immediately.

9) Definition of Done for changes suggested by Copilot
- Code compiles and ./gradlew test passes locally.
- Spotless checks pass, or formatting has been applied.
- If relevant, pitest runs without catastrophic failures; mutation score may be low but build should succeed per current config.
- New or updated tests cover the change.
- Documentation updated where applicable (README, comments, or this file).

10) Common commands
- Build: ./gradlew clean build
- Tests: ./gradlew test
- Format: ./gradlew spotlessApply
- Mutation tests: ./gradlew pitest
- Run app: ./gradlew bootRun

11) Architecture constraints checked by tests
- See src/test/java/de/bohnottensen/mongostore/architecture/ArchitectureTest.java for constraints between layers. Keep code aligned so ArchUnit tests pass.

12) Known pitfalls
- Ensure compatibility with Java 21 features and language level.
- When adding repository methods, confirm index field names and query derivation align with domain model fields.
- Thymeleaf templates must match model attributes supplied by controllers to avoid runtime view errors.

13) PR guidance for AI-generated changes
- Keep changes minimal and focused on the issue.
- Include a succinct summary of the problem, approach, and tests added/updated.
- Note any trade-offs or follow-ups if you choose minimal viable fixes.

14) How to interact with this repo via Copilot Chat
- Always read AI_RULES.md and HELP.md in the repository root first.
- Ask for/produce small, reviewable patches and run tests.
- If a test fails, prefer fixing the production code to satisfy tests unless the test is clearly incorrect.

Appendix: Repository map (abbreviated)
- src/main/java/de/bohnottensen/mongostore/
  - Model/
  - controller/
  - repository/
  - service/
  - util/
- src/main/resources/
  - templates/books/
- src/test/java/de/bohnottensen/mongostore/
  - controller/, repository/, service/, util/, architecture/
