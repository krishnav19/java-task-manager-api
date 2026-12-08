# Java Task Manager API
Java 17 and Maven required. Run mvn spring-boot:run. GET /tasks lists tasks; POST /tasks creates one with JSON {"title":"Study Java","completed":false}; GET, PUT and DELETE /tasks/{id} operate on individual tasks. Blank titles are rejected. Storage is in-memory and resets on restart. AI-assisted implementation pending review and tests.
