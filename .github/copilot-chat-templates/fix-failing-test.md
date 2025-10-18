# Template: Fix a failing test

Goal
- Identify root cause and introduce the smallest, safest change to get tests green.

Steps
1) Run tests with debug output: `./gradlew test`.
2) Read the failure stacktrace; locate the exact class and line.
3) Inspect the corresponding production code and tests to verify expected behavior.
4) Decide whether the test or the code is wrong; prefer adjusting code to match contract unless the test is clearly incorrect.
5) Add or adjust tests to cover edge cases uncovered by the failure.
6) Run `./gradlew spotlessApply` if formatting changes.
7) Re-run `./gradlew test` (and `./gradlew pitest` if applicable).

Checklist
- [ ] Minimal fix with clear reasoning
- [ ] Tests updated/added and all green
- [ ] Spotless formatting applied
- [ ] ArchUnit constraints still pass
