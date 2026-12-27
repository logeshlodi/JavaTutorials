# Index of the old `All Programs.zip`

The repository used to hold a zip of 161 small programs written in 2019. They are now kept, as written, in
their own package, `src/main/java/io/github/logeshlodi/javacore/practice`, grouped by topic (`arrays`, `basics`,
`collections`, `exceptions`, `fileio`, `numbers`, `patterns`, `regex`, `strings`, `threads`), and
`PracticeProgramsRunTest` runs every one of them in CI. In 2026 the classes were renamed to the shared naming
convention (PascalCase, ending in `Example`, spelling fixed); the tables keep the 2019 file name next to the new
class so old notes still lead somewhere. Each problem also has a tested, modern version in `lesson27_programs` or is covered by a lesson;
the table shows where. `InterviewProgramsTest` checks those versions, including edge cases.

Run one of the originals with
`./mvnw -q compile exec:java -Dexec.mainClass=io.github.logeshlodi.javacore.practice.numbers.CheckPrimeOrNotExample`.

## Fixes made to the originals

Getting all 161 to build and run needed small fixes, each marked `Fixed in 2026` in the file:

| 2019 file | Class now (in `practice`) | Problem |
|---|---|---|
| `Details.java` | `collections.HashMapOperationsExample` | the file stopped in the middle of a loop (did not compile) |
| `KeysSetExample.java` | `collections.KeySetExample` | a stray character before a line (did not compile) |
| `LinkedHashSetExample.java` | `collections.LinkedHashSetExample` | `iterator<>()` (did not compile) |
| `PrintPrimeNumbers.java` | `numbers.PrintPrimeNumbersExample` | a stray `/` after `break` (did not compile) |
| `StarPattern3.java` | `patterns.StarPattern3Example` | three extra closing braces (did not compile) |
| `SumOfEvenAndOddNUmbersInString.java` | `strings.SumOfEvenAndOddNumbersInStringExample` | `== 1V` (did not compile); odd check now also counts negative numbers |
| `ArraysOfArrays.java` | `arrays.ArraysOfArraysExample` | `int[][][] d = { b, c }` mixes an `int[]` with an `int[][]` (did not compile) |
| `FindNonDuplicatesInString.java` | `strings.FindNonDuplicatesInStringExample` | its helper class had the same name as one in `FindDuplicatesCharInString.java`; renamed to `FindNonDuplicats`, the name chosen on the laptop (now `NonDuplicateCharacterFinder`) |
| `FindDuplicatesInArray.java` | `arrays.FindDuplicatesInArrayExample` | the duplicate check sat outside the loop (did not compile) |
| `CountCharOfWordsIndividual.java` | `strings.CountCharactersOfEachWordExample` | unfinished method and a misplaced brace; the class could not be started |
| `CheckItIsPangramOrNot.java` | `strings.CheckPangramOrNotExample` | endless loop, and crashed on small letters |
| `CountNoOfVowelsInString.java`, `ReversEachWordInString.java` | `strings.CountVowelsInStringExample`, `strings.ReverseEachWordInStringExample` | the loop counter never changed (endless loop) |
| `ConvertLowercaseToUpperWithoutMethods.java` | `strings.ConvertLowerCaseToUpperWithoutMethodsExample` | looked for a C-style `'\0'` and ran past the end of the array; converted the wrong way |
| `FindLargestNumberFormGivenArrray.java` | `arrays.FindLargestNumberFromGivenArrayExample` | ran one past the end of the array; wrong second-largest logic |

Several of these were also fixed on the laptop (`laptop-files` branch); where that fix took another route, the file
shows it as a second way. See [laptop-files.md](laptop-files.md).

`ExceptionQuestion2Example` to `5` and `ExceptionHandlingQuestionExample` end with an uncaught exception on purpose ("what does this
print?" questions); the test checks for that exception.

## Where each problem lives now

| 2019 file | Class now (in `practice`) | Modern version in | Method or topic |
|---|---|---|---|
| `AddAllArrayElements.java` | `arrays.AddAllArrayElementsExample` | `ArrayPrograms` | sum |
| `AddDigitSum.java` | `numbers.AddDigitSumExample` | `NumberPrograms` | sumOfDigits |
| `AddElementsInArray.java` | `arrays.AddElementsInArrayExample` | `ArrayPrograms` | sum |
| `AddNNumbers.java` | `numbers.AddNNumbersExample` | `lesson19_userinput.SumOfNumbersExample` | reads numbers and sums them |
| `AddingTwoBinaryNumbers.java` | `numbers.AddTwoBinaryNumbersExample` | `NumberPrograms` | addBinary |
| `AllCharactersToLowerCasr.java` | `strings.AllCharactersToLowerCaseExample` | `StringPrograms` | toLowerCaseWithoutApi |
| `ArrayElementPositionUsingBinarySearch.java` | `arrays.ArrayElementPositionUsingBinarySearchExample` | `ArrayPrograms` | binarySearch |
| `ArrayListExample.java` | `collections.ArrayListExample` | `lesson21_collections.ArrayListExample` | ArrayList methods |
| `ArrayOperationsUsingBubbleSort.java` | `arrays.ArrayOperationsUsingBubbleSortExample` | `ArrayPrograms` | bubbleSort |
| `ArraysExample.java` | `arrays.ArraysExample` | `lesson09_arrays.ArrayBasicsExample` | Arrays.toString and indexing |
| `ArraysOfArrays.java` | `arrays.ArraysOfArraysExample` | `lesson09_arrays.ForLoopAndJaggedArrayExample` | 2D and jagged arrays |
| `BankWithDrawExample.java` | `threads.BankWithdrawExample` | `lesson22_threads.WaitNotifyExample` | wait and notify, fixed to wait in a loop |
| `ByteToString.java` | `strings.ByteToStringExample` | `lesson10_strings.StringOperationsExample` | new String(bytes) |
| `CalculateAverageAndPercentage.java` | `numbers.CalculateAverageAndPercentageExample` | `lesson19_userinput.SumOfNumbersExample` | average of typed numbers |
| `CharacterClasses.java` | `regex.CharacterClassesExample` | `RegexPrograms` | findAll with character classes |
| `CheckAlphabetOrNot.java` | `strings.CheckAlphabetOrNotExample` | `StringPrograms` | countCharacterKinds |
| `CheckAnagaramsOrNot.java` | `strings.CheckAnagramsIgnoringCaseExample` | `StringPrograms` | isAnagram |
| `CheckAnagramOrNot.java` | `strings.CheckAnagramOrNotExample` | `StringPrograms` | isAnagram |
| `CheckEvenOrNot.java` | `numbers.CheckEvenOrNotExample` | `NumberPrograms` | isEven |
| `CheckEvenOrOdd.java` | `numbers.CheckEvenOrOddExample` | `NumberPrograms` | isEven |
| `CheckEvenOrOddNumber.java` | `numbers.CheckEvenOrOddNumberExample` | `NumberPrograms` | isEven |
| `CheckIfaStringHasAllUniqueCharacters.java` | `strings.CheckStringHasAllUniqueCharactersExample` | `StringPrograms` | hasAllUniqueCharacters |
| `CheckItIsPangramOrNot.java` | `strings.CheckPangramOrNotExample` | `StringPrograms` | isPangram |
| `CheckLeapYearOrNot.java` | `numbers.CheckLeapYearOrNotExample` | `NumberPrograms` | isLeapYear |
| `CheckNumberPrimeOrNot.java` | `numbers.CheckPrimeWithFlagExample` | `NumberPrograms` | isPrime |
| `CheckPalindromeOrNot.java` | `numbers.CheckPalindromeOrNotExample` | `NumberPrograms` | isPalindrome(int) |
| `CheckPimeOrNot.java` | `numbers.CheckPrimeWithCountExample` | `NumberPrograms` | isPrime |
| `CheckPrimeOrNot.java` | `numbers.CheckPrimeOrNotExample` | `NumberPrograms` | isPrime |
| `CheckReversalEqual.java` | `numbers.CheckReversalEqualExample` | `NumberPrograms` | isPalindrome(int) |
| `CheckStringIsPalindromeOrNot.java` | `strings.CheckStringIsPalindromeOrNotExample` | `StringPrograms` | isPalindrome |
| `CheckeWetheAmArrayContainsDuplicatsOrNot.java` | `arrays.CheckArrayContainsDuplicatesExample` | `ArrayPrograms` | containsDuplicates |
| `CommonElementsInArray.java` | `arrays.CommonElementsInArrayExample` | `ArrayPrograms` | commonElements |
| `CommonStringsInArray.java` | `arrays.CommonStringsInArrayExample` | `ArrayPrograms` | commonElements (same idea with strings) |
| `ComputingLengthOfString.java` | `strings.ComputeLengthOfStringExample` | `lesson10_strings.StringOperationsExample` | length and charAt |
| `ConvertDecimalToBInary.java` | `numbers.ConvertDecimalToBinaryExample` | `NumberPrograms` | toBinary |
| `ConvertEveryFirstLetterWordCaptial.java` | `strings.CapitalizeFirstLetterOfEachWordExample` | `StringPrograms` | capitalizeWords |
| `ConvertLowerCaseToUpperWithOutApi.java` | `strings.ConvertLowerCaseToUpperWithoutApiExample` | `StringPrograms` | toUpperCaseWithoutApi |
| `ConvertLowercaseToUpperWithoutMethods.java` | `strings.ConvertLowerCaseToUpperWithoutMethodsExample` | `StringPrograms` | toUpperCaseWithoutApi |
| `ConvertUpperCaseToLowerCaseWithOutApi.java` | `strings.ConvertUpperCaseToLowerCaseWithoutApiExample` | `StringPrograms` | toLowerCaseWithoutApi |
| `CopyOfArrays.java` | `arrays.CopyOfArraysExample` | `lesson09_arrays.ArrayBasicsExample` | Arrays.copyOf and copyOfRange |
| `CopyOneStringToAnother.java` | `strings.CopyOneStringToAnotherExample` | `lesson10_strings.StringOperationsExample` | strings are immutable, so assignment is enough |
| `CountCharOfWordsIndividual.java` | `strings.CountCharactersOfEachWordExample` | `StringPrograms` | characterFrequency |
| `CountNoOfVowelsAndConsonentsInString.java` | `strings.CountVowelsAndConsonantsInStringExample` | `StringPrograms` | countCharacterKinds |
| `CountNoOfVowelsInString.java` | `strings.CountVowelsInStringExample` | `StringPrograms` | countCharacterKinds |
| `CountNumberOfVowles.java` | `strings.CountNumberOfVowelsExample` | `StringPrograms` | countCharacterKinds |
| `CountNumberOfWordsInString.java` | `strings.CountNumberOfWordsInStringExample` | `StringPrograms` | countWords |
| `CountVowConstSymbolsInString.java` | `strings.CountVowelsConsonantsSymbolsInStringExample` | `StringPrograms` | countCharacterKinds |
| `CountWordsWithoutUsingMethods.java` | `strings.CountWordsWithoutMethodsExample` | `StringPrograms` | countWords |
| `CountWordsWithoutUsingMethods1.java` | `strings.CountWordsUsingSplitExample` | `StringPrograms` | countWords |
| `CreateFile.java` | `fileio.CreateFileExample` | `lesson20_fileio.WriteFileWithFilesApiExample` | Files API |
| `CreateFileWriteContents.java` | `fileio.CreateFileWriteContentsExample` | `lesson20_fileio.WriteFileWithFileWriterExample` | writing a file |
| `DeleteAllOccurenceOfGivenCharacter.java` | `strings.DeleteAllOccurrencesOfCharacterExample` | `StringPrograms` | removeAll |
| `Details.java` | `collections.HashMapOperationsExample` | `lesson21_collections.MapInterfaceExample` | HashMap put, get, remove, iterate |
| `DigitSum.java` | `numbers.DigitSumSecondWayExample` | `NumberPrograms` | sumOfDigits |
| `Digit_sum.java` | `numbers.DigitSumExample` | `NumberPrograms` | sumOfDigits |
| `DuplicateCharFinder.java` | `strings.DuplicateCharFinderExample` | `StringPrograms` | duplicateCharacters |
| `Example.java` | `strings.ReverseEachWordOfSentenceExample` | `StringPrograms` | reverseEachWord |
| `ExceptionExample2.java` | `exceptions.ExceptionQuestion2Example` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionExample3.java` | `exceptions.ExceptionQuestion3Example` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionExample4.java` | `exceptions.ExceptionQuestion4Example` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionExample5.java` | `exceptions.ExceptionQuestion5Example` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionHanfling.java` | `exceptions.ExceptionHandlingQuestionExample` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionsExample.java` | `exceptions.TryCatchFinallyExample` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionsExample1.java` | `exceptions.TryCatchFinallyWithExceptionExample` | `lesson18_exceptions` | try/catch lessons |
| `Factorail.java` | `numbers.FactorialExample` | `NumberPrograms` | factorial |
| `FibanocciSeries.java` | `numbers.FibonacciSeriesExample` | `NumberPrograms` | fibonacci |
| `FibonaciiSeries.java` | `numbers.FibonacciSeriesWithArrayExample` | `NumberPrograms` | fibonacci |
| `FibonaciiSeriesWithRecursion.java` | `numbers.FibonacciSeriesWithRecursionExample` | `NumberPrograms` | fibonacciRecursive |
| `FindDuplicateWordsInString.java` | `strings.FindDuplicateWordsInStringExample` | `StringPrograms` | duplicateWords |
| `FindDuplicatesCharInString.java` | `strings.FindDuplicateCharactersInStringExample` | `StringPrograms` | duplicateCharacters |
| `FindDuplicatesElementsFromAnArray.java` | `arrays.FindDuplicateElementsInArrayExample` | `ArrayPrograms` | duplicates |
| `FindDuplicatesInArray.java` | `arrays.FindDuplicatesInArrayExample` | `ArrayPrograms` | duplicates |
| `FindFactorial.java` | `numbers.FindFactorialExample` | `NumberPrograms` | factorial, factorialRecursive |
| `FindLargestAndSmallestNumberInArray.java` | `arrays.FindLargestAndSmallestNumberInArrayExample` | `ArrayPrograms` | minAndMax |
| `FindLargestNumberFormGivenArrray.java` | `arrays.FindLargestNumberFromGivenArrayExample` | `ArrayPrograms` | minAndMax |
| `FindLargestSmallestNumber.java` | `arrays.FindLargestSmallestNumberExample` | `ArrayPrograms` | minAndMax |
| `FindMaximumOccuringCharacter.java` | `strings.FindMaximumOccurringCharacterExample` | `StringPrograms` | mostFrequentCharacter |
| `FindMissingNumberInArray.java` | `arrays.FindMissingNumberInArrayExample` | `ArrayPrograms` | missingNumber |
| `FindNonDuplicatesInString.java` | `strings.FindNonDuplicatesInStringExample` | `StringPrograms` | nonRepeatedCharacters |
| `FindSqaureCubeSqrt.java` | `numbers.FindSquareCubeSqrtExample` | `lesson01_basics.ArithmeticOperatorsExample` | Math.pow and Math.sqrt |
| `FindSumAndInteger.java` | `numbers.FindSumAndAverageExample` | `lesson19_userinput.SumOfNumbersExample` | sum and average |
| `GenerateNumbersUpto100WithoutUsingLoop.java` | `numbers.GenerateNumbersUpTo100WithoutLoopExample` | `lesson28_interview.TrickQuestionsExample` | equalsIgnoreCase and counting without a loop |
| `GeneratePrimeNumbers.java` | `numbers.GeneratePrimeNumbersExample` | `NumberPrograms` | primesUpTo (sieve) |
| `HashMapExample.java` | `collections.HashMapExample` | `lesson21_collections.MapInterfaceExample` | HashMap |
| `HashMapExampleNine.java` | `collections.HashMapValuesExample` | `lesson21_collections.MapInterfaceExample` | HashMap |
| `HashSetExample.java` | `collections.HashSetExample` | `lesson21_collections.HashSetExample` | HashSet |
| `HelloWorld.java` | `basics.HelloWorldExample` | `lesson01_basics.HelloWorldExample` | first program |
| `IncrementDecrementExample1.java` | `basics.PreAndPostIncrementExample` | `lesson01_basics.ArithmeticOperatorsExample` | prefix and postfix ++ |
| `IncrementDecrementExample2.java` | `basics.IncrementDecrementPuzzleExample` | `lesson01_basics.ArithmeticOperatorsExample` | prefix and postfix ++ |
| `KeysSetExample.java` | `collections.KeySetExample` | `lesson21_collections.IteratorExample` | iterating a key set |
| `LinkedHashSetExample.java` | `collections.LinkedHashSetExample` | `lesson21_collections.LinkedHashSetExample` | LinkedHashSet |
| `LinkedListExample.java` | `collections.LinkedListExample` | `lesson21_collections.LinkedListExample` | LinkedList |
| `LowerToUpperWithoutLibrary.java` | `strings.LowerToUpperWithoutLibraryExample` | `StringPrograms` | toUpperCaseWithoutApi |
| `MapExample.java` | `collections.MapExample` | `lesson21_collections.MapInterfaceExample` | Map |
| `MultiThreadinAllMethods.java` | `threads.MultithreadingAllMethodsExample` | `lesson22_threads` | thread lessons |
| `MultitThreadingSimpleExample.java` | `threads.MultithreadingSimpleExample` | `lesson22_threads.ThreadClassExample` | starting threads |
| `NumberToWordConverter.java` | `numbers.NumberToWordConverterExample` | `NumberPrograms` | toWords |
| `PerfectNumberOrNot.java` | `numbers.PerfectNumberOrNotExample` | `NumberPrograms` | isPerfect |
| `PreDefinedCharacterClasses.java` | `regex.PredefinedCharacterClassesExample` | `RegexPrograms` | findAll with \\d, \\w, \\s |
| `PrintAllNonRepeatedCharatersSting.java` | `strings.PrintAllNonRepeatedCharactersExample` | `StringPrograms` | nonRepeatedCharacters |
| `PrintAlphabets.java` | `patterns.PrintAlphabetsExample` | `PatternPrograms` | alphabetTriangle |
| `PrintArrays.java` | `arrays.PrintArraysExample` | `lesson09_arrays.EnhancedForLoopExample` | printing arrays |
| `PrintContentOfArray.java` | `arrays.PrintContentOfArrayExample` | `lesson09_arrays.EnhancedForLoopExample` | printing arrays |
| `PrintCountOfPositiveNegetiveZero.java` | `arrays.CountPositiveNegativeZeroExample` | `ArrayPrograms` | countSigns |
| `PrintDiamondShapOfStars.java` | `patterns.DiamondOfStarsExample` | `PatternPrograms` | diamond |
| `PrintDifferntTypesOfValues.java` | `basics.PrintDifferentTypesOfValuesExample` | `lesson01_basics.PrimitiveTypesExample` | primitive types |
| `PrintMultiplicationTable.java` | `patterns.MultiplicationTableExample` | `PatternPrograms` | multiplicationTable |
| `PrintPatternAlphabet.java` | `patterns.AlphabetPatternExample` | `PatternPrograms` | alphabetTriangle |
| `PrintPrimeNumbers.java` | `numbers.PrintPrimeNumbersExample` | `NumberPrograms` | primesUpTo (sieve) |
| `Prrint2DArray.java` | `arrays.Print2DArrayExample` | `lesson09_arrays.ForLoopAndJaggedArrayExample` | 2D arrays |
| `ReadAndPrintIntegerString.java` | `basics.ReadAndPrintIntegerAndStringExample` | `lesson19_userinput.ScannerInputExample` | the nextInt/nextLine pitfall |
| `RegExDemo.java` | `regex.RegexExample` | `RegexPrograms` | findAll |
| `RemoveDuplicateElementFromArray.java` | `arrays.RemoveDuplicateElementsFromArrayExample` | `ArrayPrograms` | removeDuplicates |
| `ReversEachWordInString.java` | `strings.ReverseEachWordInStringExample` | `StringPrograms` | reverseEachWord |
| `ReverseAnArray.java` | `arrays.ReverseAnArrayExample` | `ArrayPrograms` | reverseInPlace |
| `ReverseAnumber.java` | `numbers.ReverseANumberExample` | `NumberPrograms` | reverse |
| `ReverseArray.java` | `arrays.ReverseArrayExample` | `ArrayPrograms` | reverseInPlace |
| `ReverseArrayElements.java` | `arrays.ReverseArrayElementsExample` | `ArrayPrograms` | reverseInPlace |
| `ReverseString.java` | `strings.ReverseStringExample` | `StringPrograms` | reverse |
| `ReverseStringUsingApi.java` | `strings.ReverseStringUsingApiExample` | `StringPrograms` | reverseWithApi |
| `ReverseStringUsingSet.java` | `strings.ReverseStringUsingSetExample` | `StringPrograms` | removeDuplicateCharacters (a set drops repeats, it does not reverse) |
| `ReverseStringWithOutApi.java` | `strings.ReverseStringWithoutApiExample` | `StringPrograms` | reverse |
| `SetEntryExample.java` | `collections.EntrySetExample` | `lesson21_collections.MapInterfaceExample` | entrySet |
| `SortArrayDesendingOrder.java` | `arrays.SortArrayDescendingOrderExample` | `ArrayPrograms` | bubbleSort(..., true) |
| `SortArrayInAscendingOrder.java` | `arrays.SortArrayAscendingOrderExample` | `ArrayPrograms` | bubbleSort(..., false) |
| `SortMapByValue.java` | `collections.SortMapByValueExample` | `lesson23_modernjava.StreamsExample` | sorting and grouping with streams |
| `StarPattern.java` | `patterns.StarPatternExample` | `PatternPrograms` | rightTriangle |
| `StarPattern1.java` | `patterns.StarPattern1Example` | `PatternPrograms` | rightTriangle |
| `StarPattern2.java` | `patterns.StarPattern2Example` | `PatternPrograms` | rightTriangle |
| `StarPattern3.java` | `patterns.StarPattern3Example` | `PatternPrograms` | rightTriangle |
| `StarPatternPyramid1.java` | `patterns.StarPyramid1Example` | `PatternPrograms` | pyramid |
| `StarPatternPyramid2.java` | `patterns.StarPyramid2Example` | `PatternPrograms` | invertedPyramid |
| `StarPatternRambus.java` | `patterns.StarRhombusExample` | `PatternPrograms` | rhombus |
| `StingIntoStringArray.java` | `strings.StringIntoStringArrayExample` | `lesson10_strings.StringOperationsExample` | split and toCharArray |
| `StringArrayToString.java` | `strings.StringArrayToStringExample` | `lesson10_strings.StringOperationsExample` | String.join |
| `StringEachLetterCount.java` | `strings.StringEachLetterCountExample` | `StringPrograms` | characterFrequency |
| `StringEachWordCount.java` | `strings.StringEachWordCountExample` | `StringPrograms` | wordFrequency |
| `StringEachWordReverse.java` | `strings.StringEachWordReverseExample` | `StringPrograms` | reverseEachWord |
| `StringRemoveDuplicates.java` | `strings.StringRemoveDuplicatesExample` | `StringPrograms` | removeDuplicateCharacters |
| `StringToByte.java` | `strings.StringToByteExample` | `lesson10_strings.StringOperationsExample` | getBytes |
| `SumOfAllDigits.java` | `numbers.SumOfAllDigitsExample` | `NumberPrograms` | sumOfDigits |
| `SumOfEvenAndOddNUmbersInString.java` | `strings.SumOfEvenAndOddNumbersInStringExample` | `StringPrograms` | sumEvenAndOddDigits |
| `SumOfFactorsGivenNumber.java` | `numbers.SumOfFactorsOfNumberExample` | `NumberPrograms` | sumOfProperFactors |
| `SwapTwoNumber.java` | `numbers.SwapTwoNumbersWithTempExample` | `lesson27_programs.SwapTwoNumbersExample` | swap with a temp |
| `SwapTwoNumberWithOutTemp.java` | `numbers.SwapTwoNumbersWithoutTempExample` | `lesson27_programs.SwapTwoNumbersExample` | swap without a temp |
| `SwapTwoNumbers.java` | `numbers.SwapTwoNumbersExample` | `lesson27_programs.SwapNumbersWithArithmeticExample` | swap |
| `SwapTwoNumbersWithOutAddSub.java` | `numbers.SwapTwoNumbersWithMultiplyDivideExample` | `lesson27_programs.SwapNumbersWithArithmeticExample` | swap with * and / |
| `SwapTwoNumbersWithOutThirdVariable.java` | `numbers.SwapTwoNumbersWithoutThirdVariableExample` | `lesson27_programs.SwapTwoNumbersExample` | swap without a temp |
| `SwapTwoStrings.java` | `strings.SwapTwoStringsExample` | `lesson10_strings.SwapStringExample` | swap strings |
| `Testing.java` | `basics.UnicodeEscapeInCommentExample` | `lesson28_interview.TrickQuestionsExample` | unicode escapes in comments (question 10) |
| `Testing1.java` | `basics.LabelledBreakExample` | `lesson28_interview.TrickQuestionsExample` | labelled break (question 7) |
| `TraditionLoopInJava.java` | `basics.TraditionalLoopsExample` | `lesson02_controlflow.LoopsExample` | for, while, do-while |
| `TreeSetExample.java` | `collections.TreeSetExample` | `lesson21_collections.TreeSetExample` | TreeSet |
| `Treeset.java` | `collections.TreeSetOfStringsExample` | `lesson21_collections.TreeSetExample` | TreeSet |
| `UsingHashMapStringCount.java` | `strings.CharacterCountUsingHashMapExample` | `StringPrograms` | characterFrequency |
| `VectoExample.java` | `collections.VectorExample` | `lesson21_collections.VectorExample` | Vector |
| `VerifyIfaStringHaveInteger.java` | `strings.CheckStringHasDigitExample` | `StringPrograms` | containsDigit |
| `VerifyIfaStringHaveIntegerUsingCharAt.java` | `strings.CheckStringHasDigitUsingCharAtExample` | `StringPrograms` | containsDigit |
| `WriteFileDemo.java` | `fileio.WriteFileExample` | `lesson20_fileio.WriteFileWithBufferedWriterExample` | writing a file |
| `iteratorfor.java` | `collections.IteratorForLoopExample` | `lesson21_collections.IteratorInterfaceExample` | Iterator |
| `priorityQueue.java` | `collections.PriorityQueueExample` | `lesson21_collections.PriorityQueueExample` | PriorityQueue |

161 files mapped.
