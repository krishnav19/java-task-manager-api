[![CI](https://github.com/krishnav19/java-task-manager-api/actions/workflows/ci.yml/badge.svg)](https://github.com/krishnav19/java-task-manager-api/actions)

# Java Task Manager API
Java 17 and Maven required. Run mvn spring-boot:run. GET /tasks lists tasks; POST /tasks creates one with JSON {"title":"Study Java","completed":false}; GET, PUT and DELETE /tasks/{id} operate on individual tasks. Blank titles are rejected. Storage is in-memory and resets on restart. AI-assisted implementation pending review and tests.

## Tests
See GitHub Actions for actual test results. Real-data metrics remain unverified where applicable.
