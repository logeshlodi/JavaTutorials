# Chapter 6: design (lessons 30 to 32)

## About this chapter

- **Read time:** 35 minutes
- **Level:** Intermediate to advanced
- **You need first:** [Chapter 2](02-objects-and-classes.md) and [Chapter 3](03-standard-library.md)
- **By the end you can:** name each SOLID principle with an example, say which design pattern a test
  framework uses where, and design a small system such as an LRU cache in an interview

## The big picture

```mermaid
flowchart TB
  P[SOLID principles<br/>lesson 30] --> PAT[Design patterns<br/>lesson 31]
  PAT --> LLD[Low-level design<br/>lesson 32]
  PAT --> CR[Creating objects:<br/>Factory, Builder]
  PAT --> BE[Choosing behaviour:<br/>Strategy, Template Method]
  PAT --> ST[Wrapping and reacting:<br/>Decorator, Adapter, Observer]
  LLD --> CASES[Parking lot, vending machine,<br/>LRU cache, rate limiter]
```

## Idea: single responsibility and open-closed (lesson 30)

### What it is

**Single responsibility:** a class should have one reason to change. **Open-closed:** you should be
able to add new behaviour without editing code that already works, for example by adding a new class
that implements an interface.

### Why we need it

A class that does five jobs breaks in five ways, and a change to one job can break another. Code you
never edit cannot gain new bugs.

### Cricket comparison

A team has a batting coach, a bowling coach and a fielding coach. Changing how the team fields does
not touch the batting plans. And a new coach, say for fitness, joins without anyone else's job
changing. That is open-closed.

### In this repository

[`SingleResponsibilityExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson30_solid/SingleResponsibilityExample.java)
and [`OpenClosedExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson30_solid/OpenClosedExample.java),
where new discounts are added without changing the checkout. Each lesson shows the version that
breaks the principle and the version that keeps it.

### Common mistake

Splitting a class into so many tiny pieces that nobody can follow it. One reason to change is the
test, not one method per class.

## Idea: Liskov, interface segregation and dependency inversion (lesson 30)

### What it is

- **Liskov substitution:** a subclass must keep every promise of its parent class.
- **Interface segregation:** many small interfaces are better than one big one.
- **Dependency inversion:** depend on an interface, and let the caller pass in the real object. A
  test can then pass in a fake.

### Why we need it

If a subclass breaks a promise, code that worked with the parent fails with the child. A big
interface forces classes to write methods they cannot do. Passing in the parts makes a class easy
to test.

### Cricket comparison

A substitute fielder must be able to field wherever the player they replace fielded. A substitute
who cannot catch breaks the team's promise, which is Liskov in one sentence.

### In this repository

[`LiskovSubstitutionExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson30_solid/LiskovSubstitutionExample.java)
shows a square breaking a rectangle's promise,
[`InterfaceSegregationExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson30_solid/InterfaceSegregationExample.java)
and [`DependencyInversionExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson30_solid/DependencyInversionExample.java),
where a fake notifier is passed in. `DesignLessonsTest` checks each one.

### Common mistake

Creating the real database or e-mail sender with `new` inside the class. The class can then never be
tested without a real database. Pass it in through the constructor.

## Idea: Factory and Builder (lesson 31)

### What it is

A **Factory** creates the right object from a name or a setting, so callers do not need to know the
class. A **Builder** builds an object step by step, fills in sensible defaults, and checks the
result before handing it over.

### Why we need it

A test framework starts Chrome, Firefox or Edge from one setting: that is a factory. Test data with
twenty fields, of which each test changes two, is much easier with a builder.

### Cricket comparison

The team selector (factory): "we need a spinner for this pitch" gets you the right player, and the
captain does not pick by name. Setting the field (builder): start from the standard field, move
two fielders, and check it is legal before the ball is bowled.

### In this repository

[`FactoryPatternExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson31_designpatterns/FactoryPatternExample.java)
and [`BuilderPatternExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson31_designpatterns/BuilderPatternExample.java).
`DesignLessonsTest.factoryCreatesByNameAndRefusesUnknownNames` and
`builderFillsDefaultsAndChecksTheResult` check them.

### Common mistake

A factory that returns `null` for an unknown name. The error then appears much later, far from the
cause. Throw an exception that names the unknown value.

## Idea: Strategy and Template Method (lesson 31)

### What it is

**Strategy:** several ways to do one job, each in its own class behind one interface, and one chosen
when the program runs. **Template Method:** a parent class fixes the order of the steps, and
subclasses fill in some of them.

### Why we need it

Strategy replaces a long `if` on "which kind?" with one class per kind. Template Method makes sure
the fixed steps, such as tidying up after a test, always happen.

### Cricket comparison

Strategy: the captain picks a bowling plan (short balls, spin from both ends, yorkers at the
death) for the batter they face, and can switch plans between overs. Template Method: every
innings follows the same order (openers, middle order, tail), and only who fills each slot changes.

### In this repository

[`StrategyPatternExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson31_designpatterns/StrategyPatternExample.java)
and [`TemplateMethodExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson31_designpatterns/TemplateMethodExample.java),
a base test that always tears down (`DesignLessonsTest.templateAlwaysTearsDown`).

### Common mistake

Using inheritance when only one step differs. Often a strategy passed in is simpler than a whole
subclass.

## Idea: Decorator, Adapter and Observer (lesson 31)

### What it is

- **Decorator:** wraps an object to add something (logging, retries) without changing it.
- **Adapter:** makes an old class fit a new interface.
- **Observer:** many listeners react to one event, and the event's source does not need to know them.

### Why we need it

They let you add features around code you cannot or should not change: a library, an old report
format, a test runner that announces "test finished".

### Cricket comparison

- Decorator: the TV coverage of a match adds ball-tracking and a speed gun on top of the same ball.
- Adapter: a commentator who translates the local-language call into English for the world feed.
- Observer: when a wicket falls, the scoreboard, the commentary and the fans' apps all update,
  without the bowler telling each one.

### In this repository

[`DecoratorPatternExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson31_designpatterns/DecoratorPatternExample.java),
[`AdapterPatternExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson31_designpatterns/AdapterPatternExample.java)
and [`ObserverPatternExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson31_designpatterns/ObserverPatternExample.java).
Run `./mvnw test -Dtest=DesignLessonsTest`.

### Common mistake

Stacking so many decorators that nobody knows what one call really does. Keep each wrapper small and
name it for the one thing it adds.

## Idea: low-level design (lesson 32)

### What it is

**Low-level design** is the interview round where you design the classes for a small system in
about 30 minutes: what the classes are, what each one knows and does, and how you would test it.

### Why we need it

It shows you can turn a description into classes, pick the right collection, and think about the
edge cases before the code exists.

### Cricket comparison

Designing a scoring app on a whiteboard: a `Ball`, an `Innings` that keeps the rules, a `Scorecard`
worked out from the balls. That is exactly the worked example of this repository, so you have
already done one.

### In this repository

[`ParkingLotExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson32_lowleveldesign/ParkingLotExample.java),
[`VendingMachineExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson32_lowleveldesign/VendingMachineExample.java)
(the State pattern),
[`LruCacheExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson32_lowleveldesign/LruCacheExample.java)
and [`RateLimiterExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson32_lowleveldesign/RateLimiterExample.java),
with a fake clock so the test never waits.
[`LowLevelDesignTest`](../../src/test/java/io/github/logeshlodi/javacore/lesson32_lowleveldesign/LowLevelDesignTest.java)
holds their use cases as tests. The [system design notes](../system-design-notes.md) give the
bigger picture.

### Common mistake

Jumping into code. First list the use cases and the edge cases (a full car park, a machine with no
change), then the classes, then the code.

## Try it yourself

1. Run `./mvnw test -Dtest='DesignLessonsTest,LowLevelDesignTest'`.
2. In `OpenClosedExample`, add one more discount as a new class, without changing the checkout.
3. Design the worked example again on paper as if it were an interview: list the classes, the rules
   each one keeps, and five tests. Then compare with `lesson00_cricket`.

## Quiz

1. What does "open for extension, closed for modification" mean?
   <details><summary>Answer</summary>Add new behaviour with new code, such as a new class behind an interface, without editing code that already works.</details>
2. Why does a square break Liskov when it extends a rectangle?
   <details><summary>Answer</summary>A rectangle promises that setting the width leaves the height alone. A square cannot keep that promise.</details>
3. Which pattern starts the right browser from a setting?
   <details><summary>Answer</summary>A factory.</details>
4. Which pattern adds retries around a step without changing the step?
   <details><summary>Answer</summary>A decorator.</details>
5. What do you do first in a low-level design interview?
   <details><summary>Answer</summary>List the use cases and edge cases, and agree them, before drawing classes or writing code.</details>

## Summary

- One reason to change per class; add behaviour without editing working code.
- Keep the parent's promises; keep interfaces small; pass dependencies in.
- Factory and Builder create; Strategy and Template Method choose behaviour.
- Decorator, Adapter and Observer wrap and react.
- In low-level design, use cases and tests come before code.

## Next

Back to the [learning order](README.md) for what comes after the chapters. Interview questions for
these lessons are in [interview-prep.md](../interview-prep.md), topic 13.
