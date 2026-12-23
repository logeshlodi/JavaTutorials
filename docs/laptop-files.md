# Your laptop files (`laptop-files` branch)

On 23 December 2026 the uncommitted work from the old Eclipse clone on your laptop was pushed to the
`laptop-files` branch (commit `86bfebe`, 362 changed paths). This page says where every part of it lives in the
Maven layout today. The `laptop-files` branch itself is kept unchanged.

## What the laptop commit held

| Laptop path | Files | Where it is now |
|---|---|---|
| `src/allCompletePrograms/*.java` | 161 added | Already in `src/main/java/javatutorials/practiceprograms` (see below) |
| `src/constructorConcepts/ConstructorDemo.java` | 1 changed | Kept as a second way: `lesson04_constructors.ConstructorDemoClassic` |
| `src/abstractConcepts/AbstractionExample.java` | 1 changed | Kept as a second way: `lesson14_abstraction.AbstractionExampleClassic` |
| `.classpath`, `.project`, `.settings/org.eclipse.jdt.core.prefs` | 3 | Not committed: Eclipse settings for your own IDE (already in `.gitignore`) |
| `bin/**/*.class` | 199 removed | Nothing to do: compiled output, no longer in the repository (`bin/` is in `.gitignore`) |

## The 161 programs in `src/allCompletePrograms`

These are the programs from the old `All Programs.zip`, unzipped on your laptop. The same 161 files have been in
the `practiceprograms` package since the modernization, so none of them is lost and none is copied twice:

- 149 you did not change apart from adding `package allCompletePrograms;`: they are the zip originals, and the
  `practiceprograms` file is the same program. In 6 of them `practiceprograms` also has the 2026 fixes that let
  them finish (`CheckItIsPangramOrNot`, `ConvertLowercaseToUpperWithoutMethods`, `CountCharOfWordsIndividual`,
  `CountNoOfVowelsInString`, `FindLargestNumberFormGivenArrray`, `ReversEachWordInString`: endless loops or
  reading past the end of an array), and 5 have a "what does this print?" comment.
- 12 you had edited on the laptop so they would build. For 7 of them your fix and the 2026 fix are the same.
  Where your fix took another route, the `practiceprograms` file now shows yours too:

| File | Your laptop fix | In `practiceprograms` now |
|---|---|---|
| `ArraysOfArrays.java` | `int[][][] d = { c }` (leave `b` out) | Both: `{ {b}, c }` and your `{ c }`, printed one after the other |
| `FindNonDuplicatesInString.java` | renamed the clashing helper class to `FindNonDuplicats` | Your name is used (the 2026 name `NonDuplicateFinder` is gone) |
| `SumOfEvenAndOddNUmbersInString.java` | `% 2 == 1` | `% 2 != 0`, with a note on why yours misses negative odd numbers |
| `FindDuplicatesInArray.java` | `int count = 0`, check left after the loop | Check inside the loop, with a note on why yours reads past the end |
| `Details.java` | closed the unfinished loop | Same, and it also prints each entry; note added |
| `KeysSetExample.java`, `LinkedHashSetExample.java`, `PrintPrimeNumbers.java`, `StarPattern.java` to `StarPattern3.java` | stray characters, braces and `package patterns;` removed | Same fixes |

`PracticeProgramsRunTest` runs all 161 in CI, so your versions of these fixes are checked too.

## More ways: one topic, several programs

Many of the 161 solve the same problem in a different way. Read them side by side, then compare with the tested
modern method in `lesson27_programs` (or the lesson named). The full file-by-file map is in
[programs-index.md](programs-index.md).

| Topic | Modern version | Your programs in `practiceprograms` |
|---|---|---|
| try/catch lessons | `lesson18_exceptions` | `ExceptionExample2.java`, `ExceptionExample3.java`, `ExceptionExample4.java`, `ExceptionExample5.java`, `ExceptionHanfling.java`, `ExceptionsExample.java`, `ExceptionsExample1.java` |
| countCharacterKinds | `StringPrograms` | `CheckAlphabetOrNot.java`, `CountNoOfVowelsAndConsonentsInString.java`, `CountNoOfVowelsInString.java`, `CountNumberOfVowles.java`, `CountVowConstSymbolsInString.java` |
| rightTriangle | `PatternPrograms` | `StarPattern.java`, `StarPattern1.java`, `StarPattern2.java`, `StarPattern3.java` |
| sumOfDigits | `NumberPrograms` | `AddDigitSum.java`, `DigitSum.java`, `Digit_sum.java`, `SumOfAllDigits.java` |
| characterFrequency | `StringPrograms` | `CountCharOfWordsIndividual.java`, `StringEachLetterCount.java`, `UsingHashMapStringCount.java` |
| countWords | `StringPrograms` | `CountNumberOfWordsInString.java`, `CountWordsWithoutUsingMethods.java`, `CountWordsWithoutUsingMethods1.java` |
| isEven | `NumberPrograms` | `CheckEvenOrNot.java`, `CheckEvenOrOdd.java`, `CheckEvenOrOddNumber.java` |
| isPrime | `NumberPrograms` | `CheckNumberPrimeOrNot.java`, `CheckPimeOrNot.java`, `CheckPrimeOrNot.java` |
| minAndMax | `ArrayPrograms` | `FindLargestAndSmallestNumberInArray.java`, `FindLargestNumberFormGivenArrray.java`, `FindLargestSmallestNumber.java` |
| reverseEachWord | `StringPrograms` | `Example.java`, `ReversEachWordInString.java`, `StringEachWordReverse.java` |
| reverseInPlace | `ArrayPrograms` | `ReverseAnArray.java`, `ReverseArray.java`, `ReverseArrayElements.java` |
| toUpperCaseWithoutApi | `StringPrograms` | `ConvertLowerCaseToUpperWithOutApi.java`, `ConvertLowercaseToUpperWithoutMethods.java`, `LowerToUpperWithoutLibrary.java` |
| alphabetTriangle | `PatternPrograms` | `PrintAlphabets.java`, `PrintPatternAlphabet.java` |
| containsDigit | `StringPrograms` | `VerifyIfaStringHaveInteger.java`, `VerifyIfaStringHaveIntegerUsingCharAt.java` |
| duplicateCharacters | `StringPrograms` | `DuplicateCharFinder.java`, `FindDuplicatesCharInString.java` |
| duplicates | `ArrayPrograms` | `FindDuplicatesElementsFromAnArray.java`, `FindDuplicatesInArray.java` |
| fibonacci | `NumberPrograms` | `FibanocciSeries.java`, `FibonaciiSeries.java` |
| HashMap | `lesson21_collections.MapInterfaceDemo` | `HashMapExample.java`, `HashMapExampleNine.java` |
| isAnagram | `StringPrograms` | `CheckAnagaramsOrNot.java`, `CheckAnagramOrNot.java` |
| isPalindrome(int) | `NumberPrograms` | `CheckPalindromeOrNot.java`, `CheckReversalEqual.java` |
| nonRepeatedCharacters | `StringPrograms` | `FindNonDuplicatesInString.java`, `PrintAllNonRepeatedCharatersSting.java` |
| prefix and postfix ++ | `lesson01_basics.ArithmeticOperators` | `IncrementDecrementExample1.java`, `IncrementDecrementExample2.java` |
| primesUpTo (sieve) | `NumberPrograms` | `GeneratePrimeNumbers.java`, `PrintPrimeNumbers.java` |
| printing arrays | `lesson09_arrays.EnhancedForLoopDemo` | `PrintArrays.java`, `PrintContentOfArray.java` |
| reverse | `StringPrograms` | `ReverseString.java`, `ReverseStringWithOutApi.java` |
| sum | `ArrayPrograms` | `AddAllArrayElements.java`, `AddElementsInArray.java` |
| swap without a temp | `lesson27_programs.Swap2Number` | `SwapTwoNumberWithOutTemp.java`, `SwapTwoNumbersWithOutThirdVariable.java` |
| toLowerCaseWithoutApi | `StringPrograms` | `AllCharactersToLowerCasr.java`, `ConvertUpperCaseToLowerCaseWithOutApi.java` |
| TreeSet | `lesson21_collections.TreeSetExample` | `TreeSetExample.java`, `Treeset.java` |

## Your two lesson edits

| Topic | Modern lesson | Your way, kept next to it | What yours shows |
|---|---|---|---|
| Constructor overloading | `lesson04_constructors.ConstructorDemo` (chains with `this(...)`, checks input) | `lesson04_constructors.ConstructorDemoClassic` | each constructor sets its own fields; the `(double, int)` one casts 9.5 to 9; your added `new Calc()` call |
| Abstract classes | `lesson14_abstraction.AbstractionExample` (one `toString()`, two decimals) | `lesson14_abstraction.AbstractionExampleClassic` | constructor messages show that `super(color)` runs first; abstract `toString()`; your space fix in "and area is" |

Both run in CI, and `LessonOutputTest` checks what they print. Run one with
`./mvnw -q compile exec:java -Dexec.mainClass=javatutorials.lesson14_abstraction.AbstractionExampleClassic`.

## Your laptop clone

Your old clone still uses the Eclipse layout (`src/<package>`), so Git there will keep listing files as changed.
To carry on with the Maven layout, clone again (or `git fetch` and `git switch main` in a clean copy) and open the
folder as a Maven project; your IDE then makes its own `.classpath`, `.project` and `.settings/`, which
`.gitignore` already leaves out.
