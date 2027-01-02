# Chapter 2: objects and classes (lessons 03 to 17)

## About this chapter

- **Read time:** 35 minutes
- **Level:** Beginner
- **You need first:** [Chapter 1](01-language-basics.md)
- **By the end you can:** write a class with private fields and a constructor, and explain
  inheritance, interfaces and composition with an example

## The big picture

```mermaid
flowchart TB
  C[Class: the blueprint<br/>lesson 03] -->|new| O1[Object: Arjun Mehta]
  C -->|new| O2[Object: Dev Sharma]
  K[Constructor and this<br/>lessons 04, 05] --> C
  E[Private fields, public methods<br/>lessons 08, 11] --> C
  C -->|extends| SUB[Subclass<br/>lessons 12, 13]
  I[Interface: what it can do<br/>lessons 14, 15] -.->|implements| C
  C -->|has a| PART[Another object<br/>lesson 16: composition]
```

## Idea: class and object (lesson 03)

### What it is

A **class** is a blueprint: it says what something knows (its **fields**) and what it can do (its
**methods**). An **object** is one thing built from the blueprint with `new`. Each object has its
own copy of the fields.

### Why we need it

Real programs deal with many things of the same kind: players, balls, accounts. A class describes
the kind once, and you make as many objects as you need.

### Cricket comparison

The team sheet has the same boxes for every player: name, role, batting position. The blank sheet
is the class. Each filled-in line, "Arjun Mehta, opener, 1", is an object.

### In this repository

[`ObjectExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson03_classes/ObjectExample.java)
makes two objects from one class and changes one of them.
[`InnerClassExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson03_classes/InnerClassExample.java)
and [`AnonymousClassExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson03_classes/AnonymousClassExample.java)
show classes inside classes.

### Common mistake

Thinking that `Player b = a;` makes a copy. It makes a second name for the same object, so a change
through `b` is seen through `a` too.

## Idea: constructors and this (lessons 04, 05)

### What it is

A **constructor** runs when you write `new`. It has the class's name and no return type, and it
sets the object up. `this.name` means "the field of this object", which tells it apart from a
parameter with the same name.

### Why we need it

An object should be ready and correct the moment it exists. A constructor can refuse bad values, so
a broken object is never made.

### Cricket comparison

A batter cannot walk out without pads, gloves and a helmet. The dressing-room attendant checks the
kit before the batter goes on. A constructor is that check: nothing enters the field half ready.

### In this repository

[`ConstructorExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson04_constructors/ConstructorExample.java)
has several constructors (overloading), and
[`CallingVariablesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson05_thiskeyword/CallingVariablesExample.java)
shows why `this.` matters. The worked example's record `Player` refuses a player with no name in
its constructor.

### Common mistake

Writing `length = length;` in a constructor. Both names mean the parameter, so the field stays 0.
Write `this.length = length;`.

## Idea: static (lesson 06)

### What it is

A `static` field or method belongs to the class, not to any one object. There is one copy, shared by
all. `Math.round(...)` and `Integer.parseInt(...)` are static methods: you call them on the class.

### Why we need it

Some things are the same for every object, such as "six balls in an over". Storing that in every
object would waste memory and let the copies disagree.

### Cricket comparison

The name of the tournament is printed once at the top of the scorecard, not next to every player.
Every player shares it. That is a `static` field.

### In this repository

[`StaticExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson06_statickeyword/StaticExample.java)
and [`StaticVariableExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson06_statickeyword/StaticVariableExample.java).
`Innings.BALLS_PER_OVER` is a `static final` constant, one value for every innings.

### Common mistake

Keeping changing data in a `static` field, such as the current score. Every object then shares one
score, and tests running one after another disturb each other.

## Idea: access modifiers and encapsulation (lessons 08, 11)

### What it is

**Access modifiers** say who may use a field or method: `private` (only this class),
package-private (no word: this package), `protected` (this package and subclasses) and `public`
(everyone). **Encapsulation** means keeping fields `private` and changing them only through methods
that check the rules.

### Why we need it

If `stock` were public, any code could set it to minus 50. With a private field and a `sell`
method, the class keeps its own rules in one place.

### Cricket comparison

Only the official scorer writes in the scorebook. Players and fans can read the score, but they
cannot change it. The scorebook is `private`; the scoreboard that shows it is `public`.

### In this repository

[`AccessModifiersExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson08_accessmodifiers/AccessModifiersExample.java)
and [`ProductEncapsulationExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson11_encapsulation/ProductEncapsulationExample.java).
The worked example's `Innings` is the biggest example here: every field is private, and only
`bowl(Ball)` changes them, after checking the ball.

### Common mistake

Adding a getter and a setter for every field and calling it encapsulation. A `setRuns(int)` that
anyone can call is hardly better than a public field. Give the class methods with meaning, like
`bowl(Ball)`.

## Idea: inheritance and polymorphism (lessons 12, 13)

### What it is

**Inheritance** (`class Dog extends Animal`) makes a new class that gets the fields and methods of
another, and adds its own. **Overriding** lets the new class replace a method.
**Polymorphism** means a variable of the parent type can hold any child object, and the child's
own version of the method runs.

### Why we need it

One loop can handle many kinds of object without an `if` for each kind, and a new kind can be added
without changing the loop.

### Cricket comparison

Every bowler bowls, but a fast bowler and a spinner do it differently. The captain says "bowl" to
whoever has the ball and gets that bowler's own way of bowling. "Bowl" is the overridden method.

### In this repository

[`InheritanceExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson12_inheritance/InheritanceExample.java),
[`SuperKeywordExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson12_inheritance/SuperKeywordExample.java),
[`MethodOverloadingExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson13_polymorphism/MethodOverloadingExample.java)
and [`OverridingExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson13_polymorphism/OverridingExample.java),
where one loop sends every kind of notification.

### Common mistake

Using inheritance for "has a". A team has players; a team is not a kind of player. Use a field for
"has a" (composition, below), and `extends` only for a true "is a".

## Idea: abstract classes and interfaces (lessons 14, 15)

### What it is

An **abstract class** is a half-finished blueprint: you cannot use `new` on it, and its abstract
methods must be written by each subclass. An **interface** is a promise of what a class can do,
with no fields of its own. A class can extend one class but implement many interfaces. A
**lambda** (`ball -> ball.runs() == 4`) is a short way to write a class with one method.

### Why we need it

Code that depends on "something that can send a report" works with email, chat or a fake sender in
a test. It does not care which.

### Cricket comparison

"Wicketkeeper" is a job, not a person. Any player who can catch behind the stumps and stump a batter
can do it. An interface names the job; each class that implements it is a player who can do it.

### In this repository

[`AbstractClassExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson14_abstraction/AbstractClassExample.java),
[`WhyInterfaceExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson15_interfaces/WhyInterfaceExample.java),
[`DefaultMethodExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson15_interfaces/DefaultMethodExample.java)
and [`LambdaExpressionExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson15_interfaces/LambdaExpressionExample.java).
The worked example passes lambdas to streams: `filter(ball -> ball.runs() == 4)`.

### Common mistake

Declaring a variable with the concrete class, `ArrayList<Ball> balls`, when the interface
`List<Ball> balls` is enough. Code to the interface, and the class behind it can change later.

## Idea: composition, singleton and wrappers (lessons 16, 17)

### What it is

**Composition** means building an object out of other objects it holds in fields: an innings has a
batting order and a list of balls. A **singleton** is a class with exactly one object. A **wrapper
class** (`Integer`, `Double`, `Boolean`) is the object form of a primitive, which lists and maps need.

### Why we need it

Composed parts are easy to swap and test. Wrappers let a `List<Integer>` hold numbers, because
collections hold objects, not primitives.

### Cricket comparison

A team is made of players, a coach and a kit. You can change one player without changing what a
team is. That is composition. There is only one umpire's decision review system per match: that is
a singleton, and it is just as hard to swap out when you want to test without it.

### In this repository

[`CompositionExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson16_oopdesign/CompositionExample.java),
[`AggregationExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson16_oopdesign/AggregationExample.java),
[`SingletonExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson16_oopdesign/SingletonExample.java)
and [`WrapperClassesExample`](../../src/main/java/io/github/logeshlodi/javacore/lesson17_wrappers/WrapperClassesExample.java).
The worked example's `Innings` holds a `List<Player>` and a `List<Ball>`: composition.

### Common mistake

Comparing two `Integer` objects with `==`. It works for small numbers (-128 to 127 are cached) and
fails for 1000. Use `equals`, or turn them into `int` first.

## Try it yourself

1. Run `ProductEncapsulationExample`:
   `./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson11_encapsulation.ProductEncapsulationExample`.
   Then change it to sell more stock than there is, and read what happens.
2. In `CallingVariablesExample`, remove `this.` from one line of the constructor and compile. The
   fields are `final`, so the compiler stops you: read its message about the field that is never set.
3. Write a record `Bowler(String name, int wickets)` with a compact constructor that refuses
   negative wickets.

## Quiz

1. What is the difference between a class and an object?
   <details><summary>Answer</summary>A class is the blueprint. An object is one thing made from it with <code>new</code>, with its own copy of the fields.</details>
2. Why is `Innings.bowl(Ball)` better than a public `setStriker(String)`?
   <details><summary>Answer</summary><code>bowl</code> checks every rule before it changes anything. A setter would let any code put the wrong batter on strike.</details>
3. What does `static` mean on a field?
   <details><summary>Answer</summary>The field belongs to the class: one copy shared by every object.</details>
4. Overloading or overriding: which is decided when the program runs?
   <details><summary>Answer</summary>Overriding. The object's real type decides which version runs. Overloading is chosen by the compiler from the argument types.</details>
5. When do you use composition instead of inheritance?
   <details><summary>Answer</summary>For "has a": a team has players. Use inheritance only for a true "is a".</details>

## Summary

- A class is a blueprint; an object is one thing made from it.
- Constructors make objects ready and can refuse bad values.
- Keep fields private; change them through methods that check the rules.
- Override for "is a", compose for "has a", code to interfaces.
- Compare wrapper objects with `equals`.

## Next

[Chapter 3: the standard library](03-standard-library.md). Interview questions for these lessons are
in [interview-prep.md](../interview-prep.md), topics 4 and 5.
