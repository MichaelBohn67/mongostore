# Template: Add a new REST endpoint

Goal
- Add a minimal, well-tested endpoint to an existing controller or a new one.

Steps
1) Define the desired path and method (GET/POST/PUT/DELETE) and request/response DTOs if needed.
2) Update or create a service method to encapsulate logic.
3) Add/extend repository query methods using Spring Data query derivation or @Query.
4) Add tests:
   - Controller test (WebMvcTest or slice test) for happy path and validation errors.
   - Service test for business logic.
   - Repository tests if adding new queries (Testcontainers if integration).
5) Update Thymeleaf view if applicable (keep model attributes consistent).
6) Run: ./gradlew test and ensure ArchUnit constraints still pass.

Checklist
- [ ] Minimal diff
- [ ] Input validation with annotations and BindingResult
- [ ] Tests added/updated and passing
- [ ] Spotless formatting applied
- [ ] Docs updated if needed
