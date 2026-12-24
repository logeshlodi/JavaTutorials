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

### All 161, one by one

Each laptop file is the class of the same name in `javatutorials.practiceprograms`. In CI,
`PracticeProgramsRunTest.everyPracticeProgramRuns` runs each one in its own JVM and prints
`Practice program OK: <name>` when it passes, and `everyLaptopProgramRunsHere` fails if any name in
`src/test/resources/laptop-allCompletePrograms.txt` (the 161 laptop file names) stops being run.

| # | Laptop file (`src/allCompletePrograms/`) | Class run in CI (`javatutorials.practiceprograms.`) | Laptop copy vs. this class |
|---|---|---|---|
| 1 | `AddAllArrayElements.java` | `AddAllArrayElements` | Same code (only the package line differs) |
| 2 | `AddDigitSum.java` | `AddDigitSum` | Same code (only the package line differs) |
| 3 | `AddElementsInArray.java` | `AddElementsInArray` | Same code (only the package line differs) |
| 4 | `AddNNumbers.java` | `AddNNumbers` | Same code (only the package line differs) |
| 5 | `AddingTwoBinaryNumbers.java` | `AddingTwoBinaryNumbers` | Same code (only the package line differs) |
| 6 | `AllCharactersToLowerCasr.java` | `AllCharactersToLowerCasr` | Same code (only the package line differs) |
| 7 | `ArrayElementPositionUsingBinarySearch.java` | `ArrayElementPositionUsingBinarySearch` | Same code (only the package line differs) |
| 8 | `ArrayListExample.java` | `ArrayListExample` | Same code (only the package line differs) |
| 9 | `ArrayOperationsUsingBubbleSort.java` | `ArrayOperationsUsingBubbleSort` | Same code (only the package line differs) |
| 10 | `ArraysExample.java` | `ArraysExample` | Same code (only the package line differs) |
| 11 | `ArraysOfArrays.java` | `ArraysOfArrays` | Your laptop fix is shown in the file (see the table above) |
| 12 | `BankWithDrawExample.java` | `BankWithDrawExample` | Same code (only the package line differs) |
| 13 | `ByteToString.java` | `ByteToString` | Same code (only the package line differs) |
| 14 | `CalculateAverageAndPercentage.java` | `CalculateAverageAndPercentage` | Same code (only the package line differs) |
| 15 | `CharacterClasses.java` | `CharacterClasses` | Same code (only the package line differs) |
| 16 | `CheckAlphabetOrNot.java` | `CheckAlphabetOrNot` | Same code (only the package line differs) |
| 17 | `CheckAnagaramsOrNot.java` | `CheckAnagaramsOrNot` | Same code (only the package line differs) |
| 18 | `CheckAnagramOrNot.java` | `CheckAnagramOrNot` | Same code (only the package line differs) |
| 19 | `CheckEvenOrNot.java` | `CheckEvenOrNot` | Same code (only the package line differs) |
| 20 | `CheckEvenOrOdd.java` | `CheckEvenOrOdd` | Same code (only the package line differs) |
| 21 | `CheckEvenOrOddNumber.java` | `CheckEvenOrOddNumber` | Same code (only the package line differs) |
| 22 | `CheckIfaStringHasAllUniqueCharacters.java` | `CheckIfaStringHasAllUniqueCharacters` | Same code (only the package line differs) |
| 23 | `CheckItIsPangramOrNot.java` | `CheckItIsPangramOrNot` | Same program, plus the 2026 fix that lets it finish |
| 24 | `CheckLeapYearOrNot.java` | `CheckLeapYearOrNot` | Same code (only the package line differs) |
| 25 | `CheckNumberPrimeOrNot.java` | `CheckNumberPrimeOrNot` | Same code (only the package line differs) |
| 26 | `CheckPalindromeOrNot.java` | `CheckPalindromeOrNot` | Same code (only the package line differs) |
| 27 | `CheckPimeOrNot.java` | `CheckPimeOrNot` | Same code (only the package line differs) |
| 28 | `CheckPrimeOrNot.java` | `CheckPrimeOrNot` | Same code (only the package line differs) |
| 29 | `CheckReversalEqual.java` | `CheckReversalEqual` | Same code (only the package line differs) |
| 30 | `CheckStringIsPalindromeOrNot.java` | `CheckStringIsPalindromeOrNot` | Same code (only the package line differs) |
| 31 | `CheckeWetheAmArrayContainsDuplicatsOrNot.java` | `CheckeWetheAmArrayContainsDuplicatsOrNot` | Same code (only the package line differs) |
| 32 | `CommonElementsInArray.java` | `CommonElementsInArray` | Same code (only the package line differs) |
| 33 | `CommonStringsInArray.java` | `CommonStringsInArray` | Same code (only the package line differs) |
| 34 | `ComputingLengthOfString.java` | `ComputingLengthOfString` | Same code (only the package line differs) |
| 35 | `ConvertDecimalToBInary.java` | `ConvertDecimalToBInary` | Same code (only the package line differs) |
| 36 | `ConvertEveryFirstLetterWordCaptial.java` | `ConvertEveryFirstLetterWordCaptial` | Same code (only the package line differs) |
| 37 | `ConvertLowerCaseToUpperWithOutApi.java` | `ConvertLowerCaseToUpperWithOutApi` | Same code (only the package line differs) |
| 38 | `ConvertLowercaseToUpperWithoutMethods.java` | `ConvertLowercaseToUpperWithoutMethods` | Same program, plus the 2026 fix that lets it finish |
| 39 | `ConvertUpperCaseToLowerCaseWithOutApi.java` | `ConvertUpperCaseToLowerCaseWithOutApi` | Same code (only the package line differs) |
| 40 | `CopyOfArrays.java` | `CopyOfArrays` | Same code (only the package line differs) |
| 41 | `CopyOneStringToAnother.java` | `CopyOneStringToAnother` | Same code (only the package line differs) |
| 42 | `CountCharOfWordsIndividual.java` | `CountCharOfWordsIndividual` | Same program, plus the 2026 fix that lets it finish |
| 43 | `CountNoOfVowelsAndConsonentsInString.java` | `CountNoOfVowelsAndConsonentsInString` | Same code (only the package line differs) |
| 44 | `CountNoOfVowelsInString.java` | `CountNoOfVowelsInString` | Same program, plus the 2026 fix that lets it finish |
| 45 | `CountNumberOfVowles.java` | `CountNumberOfVowles` | Same code (only the package line differs) |
| 46 | `CountNumberOfWordsInString.java` | `CountNumberOfWordsInString` | Same code (only the package line differs) |
| 47 | `CountVowConstSymbolsInString.java` | `CountVowConstSymbolsInString` | Same code (only the package line differs) |
| 48 | `CountWordsWithoutUsingMethods.java` | `CountWordsWithoutUsingMethods` | Same code (only the package line differs) |
| 49 | `CountWordsWithoutUsingMethods1.java` | `CountWordsWithoutUsingMethods1` | Same code (only the package line differs) |
| 50 | `CreateFile.java` | `CreateFile` | Same code (only the package line differs) |
| 51 | `CreateFileWriteContents.java` | `CreateFileWriteContents` | Same code (only the package line differs) |
| 52 | `DeleteAllOccurenceOfGivenCharacter.java` | `DeleteAllOccurenceOfGivenCharacter` | Same code (only the package line differs) |
| 53 | `Details.java` | `Details` | Your laptop fix is shown in the file (see the table above) |
| 54 | `DigitSum.java` | `DigitSum` | Same code (only the package line differs) |
| 55 | `Digit_sum.java` | `Digit_sum` | Same code (only the package line differs) |
| 56 | `DuplicateCharFinder.java` | `DuplicateCharFinder` | Same code (only the package line differs) |
| 57 | `Example.java` | `Example` | Same code (only the package line differs) |
| 58 | `ExceptionExample2.java` | `ExceptionExample2` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 59 | `ExceptionExample3.java` | `ExceptionExample3` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 60 | `ExceptionExample4.java` | `ExceptionExample4` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 61 | `ExceptionExample5.java` | `ExceptionExample5` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 62 | `ExceptionHanfling.java` | `ExceptionHanfling` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 63 | `ExceptionsExample.java` | `ExceptionsExample` | Same code (only the package line differs) |
| 64 | `ExceptionsExample1.java` | `ExceptionsExample1` | Same code (only the package line differs) |
| 65 | `Factorail.java` | `Factorail` | Same code (only the package line differs) |
| 66 | `FibanocciSeries.java` | `FibanocciSeries` | Same code (only the package line differs) |
| 67 | `FibonaciiSeries.java` | `FibonaciiSeries` | Same code (only the package line differs) |
| 68 | `FibonaciiSeriesWithRecursion.java` | `FibonaciiSeriesWithRecursion` | Same code (only the package line differs) |
| 69 | `FindDuplicateWordsInString.java` | `FindDuplicateWordsInString` | Same code (only the package line differs) |
| 70 | `FindDuplicatesCharInString.java` | `FindDuplicatesCharInString` | Same code (only the package line differs) |
| 71 | `FindDuplicatesElementsFromAnArray.java` | `FindDuplicatesElementsFromAnArray` | Same code (only the package line differs) |
| 72 | `FindDuplicatesInArray.java` | `FindDuplicatesInArray` | Your laptop fix is shown in the file (see the table above) |
| 73 | `FindFactorial.java` | `FindFactorial` | Same code (only the package line differs) |
| 74 | `FindLargestAndSmallestNumberInArray.java` | `FindLargestAndSmallestNumberInArray` | Same code (only the package line differs) |
| 75 | `FindLargestNumberFormGivenArrray.java` | `FindLargestNumberFormGivenArrray` | Same program, plus the 2026 fix that lets it finish |
| 76 | `FindLargestSmallestNumber.java` | `FindLargestSmallestNumber` | Same code (only the package line differs) |
| 77 | `FindMaximumOccuringCharacter.java` | `FindMaximumOccuringCharacter` | Same code (only the package line differs) |
| 78 | `FindMissingNumberInArray.java` | `FindMissingNumberInArray` | Same code (only the package line differs) |
| 79 | `FindNonDuplicatesInString.java` | `FindNonDuplicatesInString` | Your laptop fix is shown in the file (see the table above) |
| 80 | `FindSqaureCubeSqrt.java` | `FindSqaureCubeSqrt` | Same code (only the package line differs) |
| 81 | `FindSumAndInteger.java` | `FindSumAndInteger` | Same code (only the package line differs) |
| 82 | `GenerateNumbersUpto100WithoutUsingLoop.java` | `GenerateNumbersUpto100WithoutUsingLoop` | Same code (only the package line differs) |
| 83 | `GeneratePrimeNumbers.java` | `GeneratePrimeNumbers` | Same code (only the package line differs) |
| 84 | `HashMapExample.java` | `HashMapExample` | Same code (only the package line differs) |
| 85 | `HashMapExampleNine.java` | `HashMapExampleNine` | Same code (only the package line differs) |
| 86 | `HashSetExample.java` | `HashSetExample` | Same code (only the package line differs) |
| 87 | `HelloWorld.java` | `HelloWorld` | Same code (only the package line differs) |
| 88 | `IncrementDecrementExample1.java` | `IncrementDecrementExample1` | Same code (only the package line differs) |
| 89 | `IncrementDecrementExample2.java` | `IncrementDecrementExample2` | Same code (only the package line differs) |
| 90 | `KeysSetExample.java` | `KeysSetExample` | Same build fix as yours, with a 2026 note |
| 91 | `LinkedHashSetExample.java` | `LinkedHashSetExample` | Same build fix as yours, with a 2026 note |
| 92 | `LinkedListExample.java` | `LinkedListExample` | Same code (only the package line differs) |
| 93 | `LowerToUpperWithoutLibrary.java` | `LowerToUpperWithoutLibrary` | Same code (only the package line differs) |
| 94 | `MapExample.java` | `MapExample` | Same code (only the package line differs) |
| 95 | `MultiThreadinAllMethods.java` | `MultiThreadinAllMethods` | Same code (only the package line differs) |
| 96 | `MultitThreadingSimpleExample.java` | `MultitThreadingSimpleExample` | Same code (only the package line differs) |
| 97 | `NumberToWordConverter.java` | `NumberToWordConverter` | Same code (only the package line differs) |
| 98 | `PerfectNumberOrNot.java` | `PerfectNumberOrNot` | Same code (only the package line differs) |
| 99 | `PreDefinedCharacterClasses.java` | `PreDefinedCharacterClasses` | Same code (only the package line differs) |
| 100 | `PrintAllNonRepeatedCharatersSting.java` | `PrintAllNonRepeatedCharatersSting` | Same code (only the package line differs) |
| 101 | `PrintAlphabets.java` | `PrintAlphabets` | Same code (only the package line differs) |
| 102 | `PrintArrays.java` | `PrintArrays` | Same code (only the package line differs) |
| 103 | `PrintContentOfArray.java` | `PrintContentOfArray` | Same code (only the package line differs) |
| 104 | `PrintCountOfPositiveNegetiveZero.java` | `PrintCountOfPositiveNegetiveZero` | Same code (only the package line differs) |
| 105 | `PrintDiamondShapOfStars.java` | `PrintDiamondShapOfStars` | Same code (only the package line differs) |
| 106 | `PrintDifferntTypesOfValues.java` | `PrintDifferntTypesOfValues` | Same code (only the package line differs) |
| 107 | `PrintMultiplicationTable.java` | `PrintMultiplicationTable` | Same code (only the package line differs) |
| 108 | `PrintPatternAlphabet.java` | `PrintPatternAlphabet` | Same code (only the package line differs) |
| 109 | `PrintPrimeNumbers.java` | `PrintPrimeNumbers` | Same build fix as yours, with a 2026 note |
| 110 | `Prrint2DArray.java` | `Prrint2DArray` | Same code (only the package line differs) |
| 111 | `ReadAndPrintIntegerString.java` | `ReadAndPrintIntegerString` | Same code (only the package line differs) |
| 112 | `RegExDemo.java` | `RegExDemo` | Same code (only the package line differs) |
| 113 | `RemoveDuplicateElementFromArray.java` | `RemoveDuplicateElementFromArray` | Same code (only the package line differs) |
| 114 | `ReversEachWordInString.java` | `ReversEachWordInString` | Same program, plus the 2026 fix that lets it finish |
| 115 | `ReverseAnArray.java` | `ReverseAnArray` | Same code (only the package line differs) |
| 116 | `ReverseAnumber.java` | `ReverseAnumber` | Same code (only the package line differs) |
| 117 | `ReverseArray.java` | `ReverseArray` | Same code (only the package line differs) |
| 118 | `ReverseArrayElements.java` | `ReverseArrayElements` | Same code (only the package line differs) |
| 119 | `ReverseString.java` | `ReverseString` | Same code (only the package line differs) |
| 120 | `ReverseStringUsingApi.java` | `ReverseStringUsingApi` | Same code (only the package line differs) |
| 121 | `ReverseStringUsingSet.java` | `ReverseStringUsingSet` | Same code (only the package line differs) |
| 122 | `ReverseStringWithOutApi.java` | `ReverseStringWithOutApi` | Same code (only the package line differs) |
| 123 | `SetEntryExample.java` | `SetEntryExample` | Same code (only the package line differs) |
| 124 | `SortArrayDesendingOrder.java` | `SortArrayDesendingOrder` | Same code (only the package line differs) |
| 125 | `SortArrayInAscendingOrder.java` | `SortArrayInAscendingOrder` | Same code (only the package line differs) |
| 126 | `SortMapByValue.java` | `SortMapByValue` | Same code (only the package line differs) |
| 127 | `StarPattern.java` | `StarPattern` | Same code (only the package line differs) |
| 128 | `StarPattern1.java` | `StarPattern1` | Same code (only the package line differs) |
| 129 | `StarPattern2.java` | `StarPattern2` | Same code (only the package line differs) |
| 130 | `StarPattern3.java` | `StarPattern3` | Same build fix as yours, with a 2026 note |
| 131 | `StarPatternPyramid1.java` | `StarPatternPyramid1` | Same code (only the package line differs) |
| 132 | `StarPatternPyramid2.java` | `StarPatternPyramid2` | Same code (only the package line differs) |
| 133 | `StarPatternRambus.java` | `StarPatternRambus` | Same code (only the package line differs) |
| 134 | `StingIntoStringArray.java` | `StingIntoStringArray` | Same code (only the package line differs) |
| 135 | `StringArrayToString.java` | `StringArrayToString` | Same code (only the package line differs) |
| 136 | `StringEachLetterCount.java` | `StringEachLetterCount` | Same code (only the package line differs) |
| 137 | `StringEachWordCount.java` | `StringEachWordCount` | Same code (only the package line differs) |
| 138 | `StringEachWordReverse.java` | `StringEachWordReverse` | Same code (only the package line differs) |
| 139 | `StringRemoveDuplicates.java` | `StringRemoveDuplicates` | Same code (only the package line differs) |
| 140 | `StringToByte.java` | `StringToByte` | Same code (only the package line differs) |
| 141 | `SumOfAllDigits.java` | `SumOfAllDigits` | Same code (only the package line differs) |
| 142 | `SumOfEvenAndOddNUmbersInString.java` | `SumOfEvenAndOddNUmbersInString` | Your laptop fix is shown in the file (see the table above) |
| 143 | `SumOfFactorsGivenNumber.java` | `SumOfFactorsGivenNumber` | Same code (only the package line differs) |
| 144 | `SwapTwoNumber.java` | `SwapTwoNumber` | Same code (only the package line differs) |
| 145 | `SwapTwoNumberWithOutTemp.java` | `SwapTwoNumberWithOutTemp` | Same code (only the package line differs) |
| 146 | `SwapTwoNumbers.java` | `SwapTwoNumbers` | Same code (only the package line differs) |
| 147 | `SwapTwoNumbersWithOutAddSub.java` | `SwapTwoNumbersWithOutAddSub` | Same code (only the package line differs) |
| 148 | `SwapTwoNumbersWithOutThirdVariable.java` | `SwapTwoNumbersWithOutThirdVariable` | Same code (only the package line differs) |
| 149 | `SwapTwoStrings.java` | `SwapTwoStrings` | Same code (only the package line differs) |
| 150 | `Testing.java` | `Testing` | Same code (only the package line differs) |
| 151 | `Testing1.java` | `Testing1` | Same code (only the package line differs) |
| 152 | `TraditionLoopInJava.java` | `TraditionLoopInJava` | Same code (only the package line differs) |
| 153 | `TreeSetExample.java` | `TreeSetExample` | Same code (only the package line differs) |
| 154 | `Treeset.java` | `Treeset` | Same code (only the package line differs) |
| 155 | `UsingHashMapStringCount.java` | `UsingHashMapStringCount` | Same code (only the package line differs) |
| 156 | `VectoExample.java` | `VectoExample` | Same code (only the package line differs) |
| 157 | `VerifyIfaStringHaveInteger.java` | `VerifyIfaStringHaveInteger` | Same code (only the package line differs) |
| 158 | `VerifyIfaStringHaveIntegerUsingCharAt.java` | `VerifyIfaStringHaveIntegerUsingCharAt` | Same code (only the package line differs) |
| 159 | `WriteFileDemo.java` | `WriteFileDemo` | Same code (only the package line differs) |
| 160 | `iteratorfor.java` | `iteratorfor` | Same code (only the package line differs) |
| 161 | `priorityQueue.java` | `priorityQueue` | Same code (only the package line differs) |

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
