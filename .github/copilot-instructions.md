# Copilot instructions for this repository

These conventions are guidance for contributors, human or automated. Nothing in this file is enforced by tooling.

- Use Java 21 and Spring Boot as set in `pom.xml`; do not add dependencies without a reason.
- Keep the package layout: everything lives in `com.example.records` (controller, service, repository, entity, exception handler).
- Every behaviour change needs tests in `src/test/java/com/example/records`; run `./mvnw test` before you finish.
- Do not change unrelated endpoints; touch only the code the change needs.
- Prefer the term "application record" in code, tests and text.
- Never add secrets, credentials or personal data; all data in this repository is synthetic.
- Keep changes small and easy to review.
