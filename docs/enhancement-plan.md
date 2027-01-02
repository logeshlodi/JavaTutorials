# Enhancement plan

Where this repository stands, and what to improve next, in order. The same page is in each of
these learning repositories. Tick items off in the pull request that does them.

## Where it stands (January 2027)

| Area | State |
| --- | --- |
| Lessons | 38 lesson packages (00 to 37) and 161 practice programs, every `main` run in CI |
| Tests | Every lesson runs in `AllLessonsRunTest`; answers and edge cases checked in the output, interview, design and lesson tests |
| Beginner docs | [Start here](learning/start-here.md), [learning order](learning/README.md), seven chapters, a [cricket worked example](learning/worked-example-cricket.md), [glossary](learning/glossary.md), [cheat sheet](cheat-sheet.md) |
| Architecture | [Three diagrams](architecture.md): the parts, one test run, CI |
| Interview prep | [interview-prep.md](interview-prep.md), plus a quiz in every chapter |
| CI | Build and tests on Ubuntu and Windows, docs check, security scan, test summary, weekly branch clean-up |

## Done in the beginner-kit pull request

- [x] Beginner chapters that follow one [template](learning/chapter-template.md), with a cricket comparison for every idea; chapter 0 teaches Java from zero
- [x] A worked example, a cricket scorecard: CSV data, records, an enum, a class that keeps the rules, streams and tests (`lesson00_cricket`)
- [x] Start here, learning order with Read, Run, Try and Check, glossary and cheat sheet
- [x] Architecture page with Mermaid diagrams
- [x] Docs check workflow: Markdown, links and diagrams
- [x] Security workflow: CodeQL for Java and the workflows, a secret scan of new commits, a review of new dependencies
- [x] A test summary on every CI run's page

## Next, in order

1. **An exercise with a test to fill in, per chapter.** A failing test in a separate `exercises`
   folder for each chapter (for example "count the sixes in an innings"), skipped by default and
   run with a Maven profile, so learners check their own answer.
2. **Coverage with JaCoCo.** Publish a coverage report from CI as an artifact, and show which lesson
   methods no test checks. Branch coverage is not measured yet.
3. **More cricket in the later lessons.** A tournament points table with net run rate (collections
   and `BigDecimal`), parallel scoring of several matches (lesson 34), and the scorecard as JSON
   from the lesson 37 practice API.
4. **Move the 2019 practice programs into tests.** Many `practice` programs only print. Turn the
   most useful ones into methods that return answers, with a table test like `InterviewProgramsTest`.
5. **A chapter on debugging:** reading a stack trace, using the IDE debugger on the worked example,
   and re-running one failed test from the CI summary locally.
6. **A Gradle build beside Maven**, so the same lessons can be built with both tools.

## Not planned

- Lessons that need a database server or internet access: H2 and the local practice API keep every
  run repeatable.
- Lowering the Java version below 25: the modern-Java lessons use the newest features on purpose.
