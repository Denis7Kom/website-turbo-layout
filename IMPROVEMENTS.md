# Improvement proposals — VibeShop

Proposals for team discussion; verify current implementation before scheduling. Preserve course requirements and coordinate shared changes.

## High priority
- Document and test checkout, inventory and order state transitions, including concurrent purchases, cancellation and transaction rollback.
- Review authorization on every privileged operation, CSRF protection, session handling and output escaping. Add integration tests for guest, customer and administrator permissions.
- Make local setup reproducible with a documented Java/Tomcat/MySQL version and, if useful, Docker Compose. Keep credentials outside the repository.
- Add automated tests for login, cart, ordering and database access; run the existing checks in CI.

## Next
- Introduce migration scripts for schema changes and a managed dependency/build tool if compatible with course constraints.
- Document and test ticket issuance, validation and refunds before exposing them to real customers. Do not store card data directly; use a payment provider's hosted flow if payments are implemented.
- Improve accessibility and mobile checkout; measure performance before introducing a frontend framework.

## Optional learning
Build a separate Spring Boot API proof of concept for one feature, with tests and an OpenAPI contract. Migrate incrementally only if the team agrees; Java remains a suitable language.
