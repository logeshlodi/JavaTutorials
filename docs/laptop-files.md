# Your laptop files (`laptop-files` branch)

On 23 December 2026 the uncommitted work from the old Eclipse clone on your laptop was pushed to the
`laptop-files` branch (commit `86bfebe`, 362 changed paths). This page says where every part of it lives in the
Maven layout today. The `laptop-files` branch itself is kept unchanged.

## What the laptop commit held

| Laptop path | Files | Where it is now |
|---|---|---|
| `src/allCompletePrograms/*.java` | 161 added | Already in `src/main/java/io/github/logeshlodi/javacore/practice` (see below) |
| `src/constructorConcepts/ConstructorDemo.java` | 1 changed | Kept as a second way: `lesson04_constructors.ConstructorClassicExample` |
| `src/abstractConcepts/AbstractionExample.java` | 1 changed | Kept as a second way: `lesson14_abstraction.AbstractionClassicExample` |
| `.classpath`, `.project`, `.settings/org.eclipse.jdt.core.prefs` | 3 | Not committed: Eclipse settings for your own IDE (already in `.gitignore`) |
| `bin/**/*.class` | 199 removed | Nothing to do: compiled output, no longer in the repository (`bin/` is in `.gitignore`) |

## The 161 programs in `src/allCompletePrograms`

These are the programs from the old `All Programs.zip`, unzipped on your laptop. The same 161 files have been in
the `practice` package since the modernization, so none of them is lost and none is copied twice:

- 149 you did not change apart from adding `package allCompletePrograms;`: they are the zip originals, and the
  `practice` file is the same program. In 6 of them `practice` also has the 2026 fixes that let
  them finish (`CheckPangramOrNotExample`, `ConvertLowerCaseToUpperWithoutMethodsExample`, `CountCharactersOfEachWordExample`,
  `CountVowelsInStringExample`, `FindLargestNumberFromGivenArrayExample`, `ReverseEachWordInStringExample`: endless loops or
  reading past the end of an array), and 5 have a "what does this print?" comment.
- 12 you had edited on the laptop so they would build. For 7 of them your fix and the 2026 fix are the same.
  Where your fix took another route, the `practice` file now shows yours too:

| File | Your laptop fix | In `practice` now |
|---|---|---|
| `ArraysOfArrays.java` | `int[][][] d = { c }` (leave `b` out) | Both: `{ {b}, c }` and your `{ c }`, printed one after the other |
| `FindNonDuplicatesInString.java` | renamed the clashing helper class to `FindNonDuplicats` | Your name is used (the 2026 name `NonDuplicateFinder` is gone) |
| `SumOfEvenAndOddNUmbersInString.java` | `% 2 == 1` | `% 2 != 0`, with a note on why yours misses negative odd numbers |
| `FindDuplicatesInArray.java` | `int count = 0`, check left after the loop | Check inside the loop, with a note on why yours reads past the end |
| `Details.java` | closed the unfinished loop | Same, and it also prints each entry; note added |
| `KeysSetExample.java`, `LinkedHashSetExample.java`, `PrintPrimeNumbers.java`, `StarPattern.java` to `StarPattern3.java` | stray characters, braces and `package patterns;` removed | Same fixes |

`PracticeProgramsRunTest` runs all 161 in CI, so your versions of these fixes are checked too.

### All 161, one by one

Each laptop file is now a class in `io.github.logeshlodi.javacore.practice`, in a subpackage for its topic and
renamed in 2026 to the shared naming convention (the table gives the new name). In CI,
`PracticeProgramsRunTest.everyPracticeProgramRuns` runs each one in its own JVM and prints
`Practice program OK: <name>` when it passes, and `everyLaptopProgramRunsHere` fails if any name in
`src/test/resources/laptop-all-complete-programs.txt` (each laptop file name and its class now) stops being run.

| # | Laptop file (`src/allCompletePrograms/`) | Class run in CI (`io.github.logeshlodi.javacore.practice.`) | Laptop copy vs. this class |
|---|---|---|---|
| 1 | `AddAllArrayElements.java` | `arrays.AddAllArrayElementsExample` | Same code (only the package line differs) |
| 2 | `AddDigitSum.java` | `numbers.AddDigitSumExample` | Same code (only the package line differs) |
| 3 | `AddElementsInArray.java` | `arrays.AddElementsInArrayExample` | Same code (only the package line differs) |
| 4 | `AddNNumbers.java` | `numbers.AddNNumbersExample` | Same code (only the package line differs) |
| 5 | `AddingTwoBinaryNumbers.java` | `numbers.AddTwoBinaryNumbersExample` | Same code (only the package line differs) |
| 6 | `AllCharactersToLowerCasr.java` | `strings.AllCharactersToLowerCaseExample` | Same code (only the package line differs) |
| 7 | `ArrayElementPositionUsingBinarySearch.java` | `arrays.ArrayElementPositionUsingBinarySearchExample` | Same code (only the package line differs) |
| 8 | `ArrayListExample.java` | `collections.ArrayListExample` | Same code (only the package line differs) |
| 9 | `ArrayOperationsUsingBubbleSort.java` | `arrays.ArrayOperationsUsingBubbleSortExample` | Same code (only the package line differs) |
| 10 | `ArraysExample.java` | `arrays.ArraysExample` | Same code (only the package line differs) |
| 11 | `ArraysOfArrays.java` | `arrays.ArraysOfArraysExample` | Your laptop fix is shown in the file (see the table above) |
| 12 | `BankWithDrawExample.java` | `threads.BankWithdrawExample` | Same code (only the package line differs) |
| 13 | `ByteToString.java` | `strings.ByteToStringExample` | Same code (only the package line differs) |
| 14 | `CalculateAverageAndPercentage.java` | `numbers.CalculateAverageAndPercentageExample` | Same code (only the package line differs) |
| 15 | `CharacterClasses.java` | `regex.CharacterClassesExample` | Same code (only the package line differs) |
| 16 | `CheckAlphabetOrNot.java` | `strings.CheckAlphabetOrNotExample` | Same code (only the package line differs) |
| 17 | `CheckAnagaramsOrNot.java` | `strings.CheckAnagramsIgnoringCaseExample` | Same code (only the package line differs) |
| 18 | `CheckAnagramOrNot.java` | `strings.CheckAnagramOrNotExample` | Same code (only the package line differs) |
| 19 | `CheckEvenOrNot.java` | `numbers.CheckEvenOrNotExample` | Same code (only the package line differs) |
| 20 | `CheckEvenOrOdd.java` | `numbers.CheckEvenOrOddExample` | Same code (only the package line differs) |
| 21 | `CheckEvenOrOddNumber.java` | `numbers.CheckEvenOrOddNumberExample` | Same code (only the package line differs) |
| 22 | `CheckIfaStringHasAllUniqueCharacters.java` | `strings.CheckStringHasAllUniqueCharactersExample` | Same code (only the package line differs) |
| 23 | `CheckItIsPangramOrNot.java` | `strings.CheckPangramOrNotExample` | Same program, plus the 2026 fix that lets it finish |
| 24 | `CheckLeapYearOrNot.java` | `numbers.CheckLeapYearOrNotExample` | Same code (only the package line differs) |
| 25 | `CheckNumberPrimeOrNot.java` | `numbers.CheckPrimeWithFlagExample` | Same code (only the package line differs) |
| 26 | `CheckPalindromeOrNot.java` | `numbers.CheckPalindromeOrNotExample` | Same code (only the package line differs) |
| 27 | `CheckPimeOrNot.java` | `numbers.CheckPrimeWithCountExample` | Same code (only the package line differs) |
| 28 | `CheckPrimeOrNot.java` | `numbers.CheckPrimeOrNotExample` | Same code (only the package line differs) |
| 29 | `CheckReversalEqual.java` | `numbers.CheckReversalEqualExample` | Same code (only the package line differs) |
| 30 | `CheckStringIsPalindromeOrNot.java` | `strings.CheckStringIsPalindromeOrNotExample` | Same code (only the package line differs) |
| 31 | `CheckeWetheAmArrayContainsDuplicatsOrNot.java` | `arrays.CheckArrayContainsDuplicatesExample` | Same code (only the package line differs) |
| 32 | `CommonElementsInArray.java` | `arrays.CommonElementsInArrayExample` | Same code (only the package line differs) |
| 33 | `CommonStringsInArray.java` | `arrays.CommonStringsInArrayExample` | Same code (only the package line differs) |
| 34 | `ComputingLengthOfString.java` | `strings.ComputeLengthOfStringExample` | Same code (only the package line differs) |
| 35 | `ConvertDecimalToBInary.java` | `numbers.ConvertDecimalToBinaryExample` | Same code (only the package line differs) |
| 36 | `ConvertEveryFirstLetterWordCaptial.java` | `strings.CapitalizeFirstLetterOfEachWordExample` | Same code (only the package line differs) |
| 37 | `ConvertLowerCaseToUpperWithOutApi.java` | `strings.ConvertLowerCaseToUpperWithoutApiExample` | Same code (only the package line differs) |
| 38 | `ConvertLowercaseToUpperWithoutMethods.java` | `strings.ConvertLowerCaseToUpperWithoutMethodsExample` | Same program, plus the 2026 fix that lets it finish |
| 39 | `ConvertUpperCaseToLowerCaseWithOutApi.java` | `strings.ConvertUpperCaseToLowerCaseWithoutApiExample` | Same code (only the package line differs) |
| 40 | `CopyOfArrays.java` | `arrays.CopyOfArraysExample` | Same code (only the package line differs) |
| 41 | `CopyOneStringToAnother.java` | `strings.CopyOneStringToAnotherExample` | Same code (only the package line differs) |
| 42 | `CountCharOfWordsIndividual.java` | `strings.CountCharactersOfEachWordExample` | Same program, plus the 2026 fix that lets it finish |
| 43 | `CountNoOfVowelsAndConsonentsInString.java` | `strings.CountVowelsAndConsonantsInStringExample` | Same code (only the package line differs) |
| 44 | `CountNoOfVowelsInString.java` | `strings.CountVowelsInStringExample` | Same program, plus the 2026 fix that lets it finish |
| 45 | `CountNumberOfVowles.java` | `strings.CountNumberOfVowelsExample` | Same code (only the package line differs) |
| 46 | `CountNumberOfWordsInString.java` | `strings.CountNumberOfWordsInStringExample` | Same code (only the package line differs) |
| 47 | `CountVowConstSymbolsInString.java` | `strings.CountVowelsConsonantsSymbolsInStringExample` | Same code (only the package line differs) |
| 48 | `CountWordsWithoutUsingMethods.java` | `strings.CountWordsWithoutMethodsExample` | Same code (only the package line differs) |
| 49 | `CountWordsWithoutUsingMethods1.java` | `strings.CountWordsUsingSplitExample` | Same code (only the package line differs) |
| 50 | `CreateFile.java` | `fileio.CreateFileExample` | Same code (only the package line differs) |
| 51 | `CreateFileWriteContents.java` | `fileio.CreateFileWriteContentsExample` | Same code (only the package line differs) |
| 52 | `DeleteAllOccurenceOfGivenCharacter.java` | `strings.DeleteAllOccurrencesOfCharacterExample` | Same code (only the package line differs) |
| 53 | `Details.java` | `collections.HashMapOperationsExample` | Your laptop fix is shown in the file (see the table above) |
| 54 | `DigitSum.java` | `numbers.DigitSumSecondWayExample` | Same code (only the package line differs) |
| 55 | `Digit_sum.java` | `numbers.DigitSumExample` | Same code (only the package line differs) |
| 56 | `DuplicateCharFinder.java` | `strings.DuplicateCharFinderExample` | Same code (only the package line differs) |
| 57 | `Example.java` | `strings.ReverseEachWordOfSentenceExample` | Same code (only the package line differs) |
| 58 | `ExceptionExample2.java` | `exceptions.ExceptionQuestion2Example` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 59 | `ExceptionExample3.java` | `exceptions.ExceptionQuestion3Example` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 60 | `ExceptionExample4.java` | `exceptions.ExceptionQuestion4Example` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 61 | `ExceptionExample5.java` | `exceptions.ExceptionQuestion5Example` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 62 | `ExceptionHanfling.java` | `exceptions.ExceptionHandlingQuestionExample` | Same code, plus a "what does this print?" note (ends with its ArithmeticException on purpose; the test checks that) |
| 63 | `ExceptionsExample.java` | `exceptions.TryCatchFinallyExample` | Same code (only the package line differs) |
| 64 | `ExceptionsExample1.java` | `exceptions.TryCatchFinallyWithExceptionExample` | Same code (only the package line differs) |
| 65 | `Factorail.java` | `numbers.FactorialExample` | Same code (only the package line differs) |
| 66 | `FibanocciSeries.java` | `numbers.FibonacciSeriesExample` | Same code (only the package line differs) |
| 67 | `FibonaciiSeries.java` | `numbers.FibonacciSeriesWithArrayExample` | Same code (only the package line differs) |
| 68 | `FibonaciiSeriesWithRecursion.java` | `numbers.FibonacciSeriesWithRecursionExample` | Same code (only the package line differs) |
| 69 | `FindDuplicateWordsInString.java` | `strings.FindDuplicateWordsInStringExample` | Same code (only the package line differs) |
| 70 | `FindDuplicatesCharInString.java` | `strings.FindDuplicateCharactersInStringExample` | Same code (only the package line differs) |
| 71 | `FindDuplicatesElementsFromAnArray.java` | `arrays.FindDuplicateElementsInArrayExample` | Same code (only the package line differs) |
| 72 | `FindDuplicatesInArray.java` | `arrays.FindDuplicatesInArrayExample` | Your laptop fix is shown in the file (see the table above) |
| 73 | `FindFactorial.java` | `numbers.FindFactorialExample` | Same code (only the package line differs) |
| 74 | `FindLargestAndSmallestNumberInArray.java` | `arrays.FindLargestAndSmallestNumberInArrayExample` | Same code (only the package line differs) |
| 75 | `FindLargestNumberFormGivenArrray.java` | `arrays.FindLargestNumberFromGivenArrayExample` | Same program, plus the 2026 fix that lets it finish |
| 76 | `FindLargestSmallestNumber.java` | `arrays.FindLargestSmallestNumberExample` | Same code (only the package line differs) |
| 77 | `FindMaximumOccuringCharacter.java` | `strings.FindMaximumOccurringCharacterExample` | Same code (only the package line differs) |
| 78 | `FindMissingNumberInArray.java` | `arrays.FindMissingNumberInArrayExample` | Same code (only the package line differs) |
| 79 | `FindNonDuplicatesInString.java` | `strings.FindNonDuplicatesInStringExample` | Your laptop fix is shown in the file (see the table above) |
| 80 | `FindSqaureCubeSqrt.java` | `numbers.FindSquareCubeSqrtExample` | Same code (only the package line differs) |
| 81 | `FindSumAndInteger.java` | `numbers.FindSumAndAverageExample` | Same code (only the package line differs) |
| 82 | `GenerateNumbersUpto100WithoutUsingLoop.java` | `numbers.GenerateNumbersUpTo100WithoutLoopExample` | Same code (only the package line differs) |
| 83 | `GeneratePrimeNumbers.java` | `numbers.GeneratePrimeNumbersExample` | Same code (only the package line differs) |
| 84 | `HashMapExample.java` | `collections.HashMapExample` | Same code (only the package line differs) |
| 85 | `HashMapExampleNine.java` | `collections.HashMapValuesExample` | Same code (only the package line differs) |
| 86 | `HashSetExample.java` | `collections.HashSetExample` | Same code (only the package line differs) |
| 87 | `HelloWorld.java` | `basics.HelloWorldExample` | Same code (only the package line differs) |
| 88 | `IncrementDecrementExample1.java` | `basics.PreAndPostIncrementExample` | Same code (only the package line differs) |
| 89 | `IncrementDecrementExample2.java` | `basics.IncrementDecrementPuzzleExample` | Same code (only the package line differs) |
| 90 | `KeysSetExample.java` | `collections.KeySetExample` | Same build fix as yours, with a 2026 note |
| 91 | `LinkedHashSetExample.java` | `collections.LinkedHashSetExample` | Same build fix as yours, with a 2026 note |
| 92 | `LinkedListExample.java` | `collections.LinkedListExample` | Same code (only the package line differs) |
| 93 | `LowerToUpperWithoutLibrary.java` | `strings.LowerToUpperWithoutLibraryExample` | Same code (only the package line differs) |
| 94 | `MapExample.java` | `collections.MapExample` | Same code (only the package line differs) |
| 95 | `MultiThreadinAllMethods.java` | `threads.MultithreadingAllMethodsExample` | Same code (only the package line differs) |
| 96 | `MultitThreadingSimpleExample.java` | `threads.MultithreadingSimpleExample` | Same code (only the package line differs) |
| 97 | `NumberToWordConverter.java` | `numbers.NumberToWordConverterExample` | Same code (only the package line differs) |
| 98 | `PerfectNumberOrNot.java` | `numbers.PerfectNumberOrNotExample` | Same code (only the package line differs) |
| 99 | `PreDefinedCharacterClasses.java` | `regex.PredefinedCharacterClassesExample` | Same code (only the package line differs) |
| 100 | `PrintAllNonRepeatedCharatersSting.java` | `strings.PrintAllNonRepeatedCharactersExample` | Same code (only the package line differs) |
| 101 | `PrintAlphabets.java` | `patterns.PrintAlphabetsExample` | Same code (only the package line differs) |
| 102 | `PrintArrays.java` | `arrays.PrintArraysExample` | Same code (only the package line differs) |
| 103 | `PrintContentOfArray.java` | `arrays.PrintContentOfArrayExample` | Same code (only the package line differs) |
| 104 | `PrintCountOfPositiveNegetiveZero.java` | `arrays.CountPositiveNegativeZeroExample` | Same code (only the package line differs) |
| 105 | `PrintDiamondShapOfStars.java` | `patterns.DiamondOfStarsExample` | Same code (only the package line differs) |
| 106 | `PrintDifferntTypesOfValues.java` | `basics.PrintDifferentTypesOfValuesExample` | Same code (only the package line differs) |
| 107 | `PrintMultiplicationTable.java` | `patterns.MultiplicationTableExample` | Same code (only the package line differs) |
| 108 | `PrintPatternAlphabet.java` | `patterns.AlphabetPatternExample` | Same code (only the package line differs) |
| 109 | `PrintPrimeNumbers.java` | `numbers.PrintPrimeNumbersExample` | Same build fix as yours, with a 2026 note |
| 110 | `Prrint2DArray.java` | `arrays.Print2DArrayExample` | Same code (only the package line differs) |
| 111 | `ReadAndPrintIntegerString.java` | `basics.ReadAndPrintIntegerAndStringExample` | Same code (only the package line differs) |
| 112 | `RegExDemo.java` | `regex.RegexExample` | Same code (only the package line differs) |
| 113 | `RemoveDuplicateElementFromArray.java` | `arrays.RemoveDuplicateElementsFromArrayExample` | Same code (only the package line differs) |
| 114 | `ReversEachWordInString.java` | `strings.ReverseEachWordInStringExample` | Same program, plus the 2026 fix that lets it finish |
| 115 | `ReverseAnArray.java` | `arrays.ReverseAnArrayExample` | Same code (only the package line differs) |
| 116 | `ReverseAnumber.java` | `numbers.ReverseANumberExample` | Same code (only the package line differs) |
| 117 | `ReverseArray.java` | `arrays.ReverseArrayExample` | Same code (only the package line differs) |
| 118 | `ReverseArrayElements.java` | `arrays.ReverseArrayElementsExample` | Same code (only the package line differs) |
| 119 | `ReverseString.java` | `strings.ReverseStringExample` | Same code (only the package line differs) |
| 120 | `ReverseStringUsingApi.java` | `strings.ReverseStringUsingApiExample` | Same code (only the package line differs) |
| 121 | `ReverseStringUsingSet.java` | `strings.ReverseStringUsingSetExample` | Same code (only the package line differs) |
| 122 | `ReverseStringWithOutApi.java` | `strings.ReverseStringWithoutApiExample` | Same code (only the package line differs) |
| 123 | `SetEntryExample.java` | `collections.EntrySetExample` | Same code (only the package line differs) |
| 124 | `SortArrayDesendingOrder.java` | `arrays.SortArrayDescendingOrderExample` | Same code (only the package line differs) |
| 125 | `SortArrayInAscendingOrder.java` | `arrays.SortArrayAscendingOrderExample` | Same code (only the package line differs) |
| 126 | `SortMapByValue.java` | `collections.SortMapByValueExample` | Same code (only the package line differs) |
| 127 | `StarPattern.java` | `patterns.StarPatternExample` | Same code (only the package line differs) |
| 128 | `StarPattern1.java` | `patterns.StarPattern1Example` | Same code (only the package line differs) |
| 129 | `StarPattern2.java` | `patterns.StarPattern2Example` | Same code (only the package line differs) |
| 130 | `StarPattern3.java` | `patterns.StarPattern3Example` | Same build fix as yours, with a 2026 note |
| 131 | `StarPatternPyramid1.java` | `patterns.StarPyramid1Example` | Same code (only the package line differs) |
| 132 | `StarPatternPyramid2.java` | `patterns.StarPyramid2Example` | Same code (only the package line differs) |
| 133 | `StarPatternRambus.java` | `patterns.StarRhombusExample` | Same code (only the package line differs) |
| 134 | `StingIntoStringArray.java` | `strings.StringIntoStringArrayExample` | Same code (only the package line differs) |
| 135 | `StringArrayToString.java` | `strings.StringArrayToStringExample` | Same code (only the package line differs) |
| 136 | `StringEachLetterCount.java` | `strings.StringEachLetterCountExample` | Same code (only the package line differs) |
| 137 | `StringEachWordCount.java` | `strings.StringEachWordCountExample` | Same code (only the package line differs) |
| 138 | `StringEachWordReverse.java` | `strings.StringEachWordReverseExample` | Same code (only the package line differs) |
| 139 | `StringRemoveDuplicates.java` | `strings.StringRemoveDuplicatesExample` | Same code (only the package line differs) |
| 140 | `StringToByte.java` | `strings.StringToByteExample` | Same code (only the package line differs) |
| 141 | `SumOfAllDigits.java` | `numbers.SumOfAllDigitsExample` | Same code (only the package line differs) |
| 142 | `SumOfEvenAndOddNUmbersInString.java` | `strings.SumOfEvenAndOddNumbersInStringExample` | Your laptop fix is shown in the file (see the table above) |
| 143 | `SumOfFactorsGivenNumber.java` | `numbers.SumOfFactorsOfNumberExample` | Same code (only the package line differs) |
| 144 | `SwapTwoNumber.java` | `numbers.SwapTwoNumbersWithTempExample` | Same code (only the package line differs) |
| 145 | `SwapTwoNumberWithOutTemp.java` | `numbers.SwapTwoNumbersWithoutTempExample` | Same code (only the package line differs) |
| 146 | `SwapTwoNumbers.java` | `numbers.SwapTwoNumbersExample` | Same code (only the package line differs) |
| 147 | `SwapTwoNumbersWithOutAddSub.java` | `numbers.SwapTwoNumbersWithMultiplyDivideExample` | Same code (only the package line differs) |
| 148 | `SwapTwoNumbersWithOutThirdVariable.java` | `numbers.SwapTwoNumbersWithoutThirdVariableExample` | Same code (only the package line differs) |
| 149 | `SwapTwoStrings.java` | `strings.SwapTwoStringsExample` | Same code (only the package line differs) |
| 150 | `Testing.java` | `basics.UnicodeEscapeInCommentExample` | Same code (only the package line differs) |
| 151 | `Testing1.java` | `basics.LabelledBreakExample` | Same code (only the package line differs) |
| 152 | `TraditionLoopInJava.java` | `basics.TraditionalLoopsExample` | Same code (only the package line differs) |
| 153 | `TreeSetExample.java` | `collections.TreeSetExample` | Same code (only the package line differs) |
| 154 | `Treeset.java` | `collections.TreeSetOfStringsExample` | Same code (only the package line differs) |
| 155 | `UsingHashMapStringCount.java` | `strings.CharacterCountUsingHashMapExample` | Same code (only the package line differs) |
| 156 | `VectoExample.java` | `collections.VectorExample` | Same code (only the package line differs) |
| 157 | `VerifyIfaStringHaveInteger.java` | `strings.CheckStringHasDigitExample` | Same code (only the package line differs) |
| 158 | `VerifyIfaStringHaveIntegerUsingCharAt.java` | `strings.CheckStringHasDigitUsingCharAtExample` | Same code (only the package line differs) |
| 159 | `WriteFileDemo.java` | `fileio.WriteFileExample` | Same code (only the package line differs) |
| 160 | `iteratorfor.java` | `collections.IteratorForLoopExample` | Same code (only the package line differs) |
| 161 | `priorityQueue.java` | `collections.PriorityQueueExample` | Same code (only the package line differs) |

## More ways: one topic, several programs

Many of the 161 solve the same problem in a different way. Read them side by side, then compare with the tested
modern method in `lesson27_programs` (or the lesson named). The full file-by-file map is in
[programs-index.md](programs-index.md).

| Topic | Modern version | Your programs, now in `practice` (class names) |
|---|---|---|
| try/catch lessons | `lesson18_exceptions` | `ExceptionQuestion2Example`, `ExceptionQuestion3Example`, `ExceptionQuestion4Example`, `ExceptionQuestion5Example`, `ExceptionHandlingQuestionExample`, `TryCatchFinallyExample`, `TryCatchFinallyWithExceptionExample` |
| countCharacterKinds | `StringPrograms` | `CheckAlphabetOrNotExample`, `CountVowelsAndConsonantsInStringExample`, `CountVowelsInStringExample`, `CountNumberOfVowelsExample`, `CountVowelsConsonantsSymbolsInStringExample` |
| rightTriangle | `PatternPrograms` | `StarPatternExample`, `StarPattern1Example`, `StarPattern2Example`, `StarPattern3Example` |
| sumOfDigits | `NumberPrograms` | `AddDigitSumExample`, `DigitSumSecondWayExample`, `DigitSumExample`, `SumOfAllDigitsExample` |
| characterFrequency | `StringPrograms` | `CountCharactersOfEachWordExample`, `StringEachLetterCountExample`, `CharacterCountUsingHashMapExample` |
| countWords | `StringPrograms` | `CountNumberOfWordsInStringExample`, `CountWordsWithoutMethodsExample`, `CountWordsUsingSplitExample` |
| isEven | `NumberPrograms` | `CheckEvenOrNotExample`, `CheckEvenOrOddExample`, `CheckEvenOrOddNumberExample` |
| isPrime | `NumberPrograms` | `CheckPrimeWithFlagExample`, `CheckPrimeWithCountExample`, `CheckPrimeOrNotExample` |
| minAndMax | `ArrayPrograms` | `FindLargestAndSmallestNumberInArrayExample`, `FindLargestNumberFromGivenArrayExample`, `FindLargestSmallestNumberExample` |
| reverseEachWord | `StringPrograms` | `ReverseEachWordOfSentenceExample`, `ReverseEachWordInStringExample`, `StringEachWordReverseExample` |
| reverseInPlace | `ArrayPrograms` | `ReverseAnArrayExample`, `ReverseArrayExample`, `ReverseArrayElementsExample` |
| toUpperCaseWithoutApi | `StringPrograms` | `ConvertLowerCaseToUpperWithoutApiExample`, `ConvertLowerCaseToUpperWithoutMethodsExample`, `LowerToUpperWithoutLibraryExample` |
| alphabetTriangle | `PatternPrograms` | `PrintAlphabetsExample`, `AlphabetPatternExample` |
| containsDigit | `StringPrograms` | `CheckStringHasDigitExample`, `CheckStringHasDigitUsingCharAtExample` |
| duplicateCharacters | `StringPrograms` | `DuplicateCharFinderExample`, `FindDuplicateCharactersInStringExample` |
| duplicates | `ArrayPrograms` | `FindDuplicateElementsInArrayExample`, `FindDuplicatesInArrayExample` |
| fibonacci | `NumberPrograms` | `FibonacciSeriesExample`, `FibonacciSeriesWithArrayExample` |
| HashMap | `lesson21_collections.MapInterfaceExample` | `HashMapExample`, `HashMapValuesExample` |
| isAnagram | `StringPrograms` | `CheckAnagramsIgnoringCaseExample`, `CheckAnagramOrNotExample` |
| isPalindrome(int) | `NumberPrograms` | `CheckPalindromeOrNotExample`, `CheckReversalEqualExample` |
| nonRepeatedCharacters | `StringPrograms` | `FindNonDuplicatesInStringExample`, `PrintAllNonRepeatedCharactersExample` |
| prefix and postfix ++ | `lesson01_basics.ArithmeticOperatorsExample` | `PreAndPostIncrementExample`, `IncrementDecrementPuzzleExample` |
| primesUpTo (sieve) | `NumberPrograms` | `GeneratePrimeNumbersExample`, `PrintPrimeNumbersExample` |
| printing arrays | `lesson09_arrays.EnhancedForLoopExample` | `PrintArraysExample`, `PrintContentOfArrayExample` |
| reverse | `StringPrograms` | `ReverseStringExample`, `ReverseStringWithoutApiExample` |
| sum | `ArrayPrograms` | `AddAllArrayElementsExample`, `AddElementsInArrayExample` |
| swap without a temp | `lesson27_programs.SwapTwoNumbersExample` | `SwapTwoNumbersWithoutTempExample`, `SwapTwoNumbersWithoutThirdVariableExample` |
| toLowerCaseWithoutApi | `StringPrograms` | `AllCharactersToLowerCaseExample`, `ConvertUpperCaseToLowerCaseWithoutApiExample` |
| TreeSet | `lesson21_collections.TreeSetExample` | `TreeSetExample`, `TreeSetOfStringsExample` |

## Your two lesson edits

| Topic | Modern lesson | Your way, kept next to it | What yours shows |
|---|---|---|---|
| Constructor overloading | `lesson04_constructors.ConstructorExample` (chains with `this(...)`, checks input) | `lesson04_constructors.ConstructorClassicExample` | each constructor sets its own fields; the `(double, int)` one casts 9.5 to 9; your added `new Calc()` call |
| Abstract classes | `lesson14_abstraction.AbstractionExample` (one `toString()`, two decimals) | `lesson14_abstraction.AbstractionClassicExample` | constructor messages show that `super(color)` runs first; abstract `toString()`; your space fix in "and area is" |

Both run in CI, and `LessonOutputTest` checks what they print. Run one with
`./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.lesson14_abstraction.AbstractionClassicExample`.

## Your laptop clone

Your old clone still uses the Eclipse layout (`src/<package>`), so Git there will keep listing files as changed.
To carry on with the Maven layout, clone again (or `git fetch` and `git switch main` in a clean copy) and open the
folder as a Maven project; your IDE then makes its own `.classpath`, `.project` and `.settings/`, which
`.gitignore` already leaves out.

## Restored from the old version (28 December 2026)

A second check compared every old file (the last Eclipse-layout commit before the 2026 work, `laptop-files` and
`uncommited-changes`) with `main`, example by example:

- The 161 `allCompletePrograms` files: all 161 are in `practice` (same code apart from the package line, the
  2026 fixes and the naming convention; every string and method call of each file is still there).
- The 123 old `src/` files: every topic is on `main`. About 40 that were copied from course or article text were
  rewritten in 2026 with this repo's own examples; they still teach the same thing.
- `uncommited-changes`: the Telusko crash course notes are all covered by lessons 01 to 23, and its
  `javatutorials` lessons and practice programs are the ones on `main` before the renaming.

Three simple, classic ways of doing a job had been replaced by a different way and are back, next to the
modern one:

| Old file | Restored as (runs in CI) | Modern lesson next to it |
|---|---|---|
| `oopsConcepts/SingletonExample.java` (lazy `getInstance()`) | `lesson16_oopdesign.SingletonClassicExample` | `lesson16_oopdesign.SingletonExample` (enum, holder idiom) |
| `propertiesOperations/ReadProperties.java` (`FileInputStream` on a path) | `lesson20_fileio.ReadPropertiesFromFileExample` | `lesson20_fileio.ReadPropertiesExample` (classpath) |
| `excelDataReader/excelDataReader_UsingApachePOI.java` (`XSSFWorkbook` on a path) | `lesson25_exceldata.ExcelReaderFromFileExample` | `lesson25_exceldata.ExcelReaderExample` (`Workbook`, classpath) |

Not restored on purpose: `locators.properties` (it held an e-mail address and a password), `log4j.properties`
and `log4j.xml` (Log4j 1 is end-of-life; lesson 24 shows the same three set-ups with Log4j 2), the `Using*.txt`
files (output that the file lessons write under `target/lesson-output/`), `All Programs.zip` (its 161 programs
are real source files now) and the Telusko course files.
