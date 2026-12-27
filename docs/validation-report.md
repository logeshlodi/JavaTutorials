# Validation report

> Class and file names below are the ones from the December 2026 modernization. They have since been renamed to the
> shared naming convention; `docs/programs-index.md` and the CHANGELOG map old names to new ones.

Modernization of JavaTutorials, December 2026, in four pull requests (#1 foundation, #2 crash course topics and
modern Java, #3 interview programs, #4 documentation). Baseline: `main` at commit `4954b72` (April 2024).

## Executive summary

| Area | Before | After | Notes |
|---|---|---|---|
| **Overall** | **28 / 100** | **88 / 100** | |
| Learning quality | 50 | 90 | 29 numbered lessons in crash course order; every concept explained in the lesson's Javadoc |
| Enterprise readiness | 10 | 80 | Maven, CI, logging, config without secrets, JDBC and Excel done safely; no UI or API automation here by design |
| Interview readiness | 40 | 90 | ~100 tested programs, trick questions, a question bank per topic |
| Code quality | 30 | 90 | Java naming, zero compiler warnings with `-Xlint:all`, no swallowed exceptions |
| Maintainability | 15 | 90 | builds anywhere with one command; Dependabot; every lesson run by CI |
| Documentation | 0 | 85 | README, roadmap, interview questions, enterprise notes, this report |

Scores are a judgement against the goals in the modernization brief, not a tool's output.

**How it was validated:** `./mvnw clean verify` on JDK 25 locally and in GitHub Actions on Ubuntu and Windows.
379 tests: `AllLessonsRunTest` runs the `main` of all 142 lessons with captured output and supplied keyboard input
and fails on any exception or empty output; `PracticeProgramsRunTest` runs each of the 161 original 2019 programs
in its own JVM; `LessonOutputTest`, `CrashCourseTopicsTest` and `InterviewProgramsTest` check the actual answers
(76 checks).

**What could not be validated automatically:** the timing-dependent output of the thread lessons (the order of
"Hi"/"Hello"-style lines changes between runs; only their totals are asserted), and `GarbageCollectionExample`,
where the JVM decides whether the clean-up messages appear.

## File-by-file review

Grouped by kind of change; every file in the old tree is accounted for.

| Files | Purpose | Problems found | Changes | Impact |
|---|---|---|---|---|
| `bin/**` (217 `.class` files), `.classpath`, `.project`, `logfile.log`, `Using*.txt` | build output and IDE files | committed generated files; `.classpath` pointed at jars on a `D:` drive | removed; `.gitignore` added | **Breaking for Eclipse users:** re-import as a Maven project |
| `src/<topic>Concepts/*.java` (123 files) | lessons | no package structure, non-standard class names (`arrayOperations`, `Thread_Demo`) | moved to `src/main/java/io/github/logeshlodi/javacore/lessonNN_topic`, renamed to Java conventions | **Breaking:** class names and packages changed; see the README table |
| `locators.properties` | properties lesson | another person's email and password committed | removed; `config/app.properties` with harmless settings; password from `APP_PASSWORD` | the old values remain in git history |
| `log4j.properties`, `log4j.xml`, `log4jExamples/*` | logging lesson | Log4j 1.x API (end of life, vulnerable); log path `D:\log` | Log4j 2.26.1 configured in code, XML and properties; logs in `target/logs` | safe, cross-platform |
| `dbconnector/dbConnection.java` | JDBC lesson | needed MySQL running in XAMPP and a pre-made table | H2 in memory, PreparedStatement, try-with-resources, env-var credentials | runs anywhere |
| `excelDataReader/*`, `Test-Data/TestData.xlsx` | Excel lesson | relative path, NPE on missing file, real name in the data | classpath resource, WorkbookFactory, null-safe, made-up data | runs anywhere |
| `fileOperationConcepts/*`, `propertiesOperations/*` | file lessons | wrote into the project root, platform charset, unclosed streams, infinite loop at end of input | `target/lesson-output`, UTF-8, try-with-resources, `Files.writeString` | no files left behind |
| `arrayConcepts/Array_Manipulation_Hackerrank.java` | HackerRank problem | printed the minimum instead of the maximum | fixed and tested | correct answer |
| `collectionConcepts/*Comparator*`, `*Comparable*` | sorting lessons | comparators never returned 0 (contract violation); subtraction comparators can overflow | `Integer.compare`, `Comparator.comparing...` | no "violates its general contract" crashes |
| `stringConcepts/DuplicateElements.java` | duplicates | compared strings with `==` | `equals`, explained | correct for runtime strings |
| `simplePrograms/DesignPattern.java`, `TrianglePattern.java` | patterns | off-by-one loop bounds | fixed, tested | correct shapes |
| `oopsConcepts/GarbageCollectionExample.java` | GC | `finalize()` deprecated for removal | `java.lang.ref.Cleaner` | compiles on future JDKs |
| `oopsConcepts/SingletonExample.java` | singleton | not thread-safe | enum and holder idiom | correct under concurrency |
| `exceptionHandlingConcepts/*` | exceptions | NPE in `finally`, double close, empty catch | fixed and explained | |
| `threadConcepts/*` | threads | swallowed `InterruptedException`, `main` ended before threads, 1 s sleeps | interrupt flag restored, `join`, 200 ms pauses | faster, correct |
| `interfaceConcepts/Customer.java` | interfaces | printed nothing | demo code made live | |
| `tasks/loan/*` | mini project | exit printed "Invalid Loan Type", crash at end of input, static Scanner, Malay method names | injected Scanner, `calculate`/`display`, fixed flow | testable |
| `interviewQuestions/Gainsight_InterviewQuestion.java` | interview question | company name in the file name, hand-parsed times | `TimeAgoFormatter` with `LocalTime.parse` | |
| ~40 lessons copied from the Telusko crash course, GeeksforGeeks, Studytonight and JournalDev | various | third-party text without a licence | rewritten with this repository's own examples; sources credited in the README | clear licensing under MIT |
| `All Programs.zip` (161 programs) | coding practice | never built or run; ~90 needed typing; many duplicates; some copied | kept as written in the `practice` package, 16 fixed so they build and run, all run by CI; tested modern versions in `lesson27_programs`; mapping in `docs/programs-index.md` | the zip file is replaced by real source files |

New in this modernization: lessons 01 (basics), 02 (control flow), 08 (access modifiers), 19 (Scanner input),
23 (modern Java), generics, Map, immutable collections, PriorityQueue, wait/notify, trick questions, and the
docs and GitHub files listed below.

## Dependency report

| Dependency | Before | After | Why |
|---|---|---|---|
| Java | whatever Eclipse used (Java 17+ features in one file) | 25 (LTS), enforced | current LTS, same as the other modernized repos |
| Maven | none | 3.10.3 via the wrapper | one-command build |
| Log4j | 1.x API with 2.14.1 jars | 2.26.1 (BOM) | end-of-life API and Log4Shell-era version |
| Apache POI | 5.2.3 jars plus 30 auxiliary jars | `poi-ooxml` 6.0.1 | only what the lesson uses |
| MySQL Connector/J | 8.3.0 jar | removed | H2 2.6.260 runs in memory; MySQL is described in the lesson |
| json-simple | 1.1.1 jar | removed | unused; abandoned since 2012 |
| commons-io, commons-codec | transitive | pinned 2.22.0, 1.23.0 | dependency convergence between POI and commons-compress |
| JUnit, AssertJ | none | JUnit 6.1.3, AssertJ 3.27.7 | tests for every lesson |
| Build plugins | none | compiler 3.16.0, surefire 3.7.0, enforcer 3.7.0, exec 3.8.0 | |
| GitHub Actions | none | checkout v7, setup-java v6 (Temurin 25), upload-artifact v7 | CI on Ubuntu and Windows |

**Deprecated APIs removed:** `Object.finalize`, wrapper constructors (`new Integer`), Log4j 1.x configurators,
`Class.forName` for JDBC drivers.

**Recommended next libraries for learners:** Jackson (JSON), TestNG, Mockito, Testcontainers.

## Code quality report

- **Duplicate code:** the 161 zip programs are kept for reference, and their problems are also solved once each in
  about 100 tested methods; `AggComExample` merged into `CompositionExample`.
- **Complexity:** each lesson is one concept in one short file; algorithm complexity is noted where it matters
  (sieve, binary search, bubble sort, recursive Fibonacci).
- **Naming:** packages `lessonNN_topic`, classes in PascalCase, methods and variables in camelCase, constants in
  UPPER_SNAKE_CASE.
- **Test quality:** every lesson runs in CI; answers are asserted for the lessons with deterministic output,
  including edge cases (overflow, empty input, negatives, ties).
- **Coverage observations:** all lesson `main` methods execute; branch coverage is not measured. JaCoCo is a
  future improvement.
- **Compiler:** `-Xlint:all` with zero warnings in the lessons; the kept 2019 programs give 18 lint warnings (raw types and similar), left as written.

## Compatibility report

| Item | Supported |
|---|---|
| Java | 25 or newer (enforced by the build) |
| Maven | 3.9+ (the wrapper downloads 3.10.3) |
| Gradle, Node | not used |
| Browsers | not used: this is a core Java repository |
| Operating systems | Linux and Windows tested in CI; macOS expected to work (same JDK, no OS-specific paths) |
| IDEs | IntelliJ IDEA, Eclipse and VS Code (with the Java extension pack) as a Maven project |

## Risk report

| Level | Item | Mitigation |
|---|---|---|
| High | The removed demo password is still in git history | It belonged to a third-party practice site; rewrite history only if the owner asks. Never reuse such values |
| Medium | Renamed classes and packages break bookmarks and old notes | The README table and `docs/programs-index.md` map old names to new ones |
| Medium | Thread lesson output order varies between runs | Only deterministic totals are asserted |
| Low | Java 25 is required; older JDKs fail fast at the enforcer step | Clear error message; JDK 25 is the current LTS |
| Low | `GarbageCollectionExample` output depends on the JVM | Documented in the lesson |

## Future improvements

- **High:** JaCoCo coverage report in CI; a short exercise with a test to fill in at the end of each lesson.
- **Medium:** JShell snippets for the basics; a `java.net.http.HttpClient` lesson against a public mock API; a
  JSON lesson with Jackson; a Gradle build alongside Maven.
- **Nice to have:** a small Spring Boot follow-up module; GitHub Pages site generated from the docs; Checkstyle or
  Spotless formatting rules.
