# Enterprise perspective

How the ideas in the lessons are used in real projects, and when not to use them. Each section covers why teams
use the approach, when to avoid it, advantages and disadvantages, and scalability, maintainability, performance
and security notes.

## Object-oriented design (lessons 03 to 16)

- **Why enterprises use it:** encapsulated classes with small public surfaces let large teams change internals
  without breaking each other. Interfaces make code testable: a test passes a fake implementation.
- **When not to:** deep inheritance trees. Three levels is usually the limit before changes ripple everywhere.
- **Advantages:** clear ownership of rules (an account protects its own balance), polymorphism removes long
  if/else chains.
- **Disadvantages:** over-abstraction: an interface with one implementation and no test fake is just noise.
- **Maintainability:** prefer composition and small classes; mark classes `final` and fields `private` by default.
- **Security:** never expose mutable internals; return copies (`List.copyOf`). Validate in constructors so invalid
  objects cannot exist.

## Records, sealed types and pattern matching (lesson 23)

- **Why:** DTOs, API payloads and test data become one-liners with correct equality; sealed hierarchies make
  `switch` exhaustive, so adding a case is a compile error instead of a production bug.
- **When not to:** entities that change over time (JPA entities need mutable fields and no-arg constructors).
- **Performance:** no cost compared with hand-written classes.

## Exceptions (lesson 18)

- **Why:** a consistent error strategy (custom exception types with context, one handler at the edge) makes
  failures diagnosable.
- **When not to:** exceptions for normal control flow; they are slow to create and hide intent. Return
  `Optional` or a result type for "not found".
- **Security:** don't leak stack traces or secrets in messages shown to users or written to shared logs.

## Collections and generics (lesson 21)

- **Why:** the standard collections are fast, well tested and understood by every Java developer.
- **Scalability:** choose by access pattern: ArrayList for index access, HashMap for lookups, ArrayDeque for
  queues, ConcurrentHashMap for shared state.
- **Performance:** set an initial capacity when the size is known; avoid LinkedList for general use.
- **Maintainability:** program to interfaces (`List`, `Map`), return unmodifiable collections.

## Concurrency (lessons 22, 23)

- **Why:** parallel test execution and service calls cut run times dramatically.
- **When not to:** shared mutable state without a clear owner. Tests that share a browser, a static map or a
  database row will be flaky.
- **Advantages of executors and virtual threads:** no hand-managed threads, cheap blocking I/O, structured
  shutdown with try-with-resources.
- **Disadvantages:** concurrency bugs are hard to reproduce; virtual threads don't speed up CPU-bound work.
- **Practice:** keep state per test or per thread, use `java.util.concurrent` instead of `wait/notify`, never
  swallow `InterruptedException`.

## Logging (lesson 24)

- **Why:** structured, levelled logs are the first tool for diagnosing CI and production failures.
- **When not to:** logging inside tight loops at INFO; logging whole request bodies.
- **Security:** never log passwords, tokens or personal data; keep the logging library patched (Log4Shell,
  CVE-2021-44228, hit Log4j 2.0 to 2.14.1, the version this repository used to reference).
- **Performance:** use parameterised messages (`logger.info("user {}", id)`) so strings are built only when the
  level is enabled.

## Configuration and secrets (lesson 20)

- **Why:** the same build must run locally, in CI and against several environments.
- **Practice:** non-secret settings in properties files on the classpath, overridden by system properties or
  environment variables; secrets only from the environment, CI secret stores or a vault.
- **Security:** a secret that was ever committed must be rotated: deleting the file does not remove it from git
  history.

## Data-driven tests with Excel (lesson 25)

- **Why:** business users can edit test data without touching code.
- **When not to:** large or frequently changing data sets: Excel files are binary, so diffs and reviews are
  impossible. Prefer CSV, JSON or records in code.
- **Maintainability:** read the file once, map rows to records, and fail fast on bad data.

## JDBC (lesson 26)

- **Why:** direct database checks verify what the UI or API claims was saved.
- **Practice:** PreparedStatement always, try-with-resources always, a connection pool (HikariCP) in real
  services, test containers or an in-memory database for isolated tests.
- **Security:** SQL injection is prevented by bound parameters, not by escaping strings yourself. Use read-only
  database users for test verification.

## Build and CI (pom.xml, .github/workflows)

- **Why:** a wrapper-pinned Maven version, an enforced Java version and a CI matrix make "works on my machine"
  impossible to hide.
- **Practice:** Dependabot for updates, dependency convergence checks, zero compiler warnings, test reports kept as
  build artifacts.
