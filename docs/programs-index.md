# Index of the old `All Programs.zip`

The repository used to hold a zip of 161 small programs written in 2019. They are now kept, as written, in
their own package, `src/main/java/javatutorials/practiceprograms`, and `PracticeProgramsRunTest` runs every one
of them in CI. Each problem also has a tested, modern version in `lesson27_programs` or is covered by a lesson;
the table shows where. `InterviewProgramsTest` checks those versions, including edge cases.

Run one of the originals with
`./mvnw -q compile exec:java -Dexec.mainClass=javatutorials.practiceprograms.CheckPrimeOrNot`.

## Fixes made to the originals

Getting all 161 to build and run needed small fixes, each marked `Fixed in 2026` in the file:

| File | Problem |
|---|---|
| `Details.java` | the file stopped in the middle of a loop (did not compile) |
| `KeysSetExample.java` | a stray character before a line (did not compile) |
| `LinkedHashSetExample.java` | `iterator<>()` (did not compile) |
| `PrintPrimeNumbers.java` | a stray `/` after `break` (did not compile) |
| `StarPattern3.java` | three extra closing braces (did not compile) |
| `SumOfEvenAndOddNUmbersInString.java` | `== 1V` (did not compile); odd check now also counts negative numbers |
| `ArraysOfArrays.java` | `int[][][] d = { b, c }` mixes an `int[]` with an `int[][]` (did not compile) |
| `FindNonDuplicatesInString.java` | its helper class had the same name as one in `FindDuplicatesCharInString.java`; renamed to `FindNonDuplicats`, the name chosen on the laptop |
| `FindDuplicatesInArray.java` | the duplicate check sat outside the loop (did not compile) |
| `CountCharOfWordsIndividual.java` | unfinished method and a misplaced brace; the class could not be started |
| `CheckItIsPangramOrNot.java` | endless loop, and crashed on small letters |
| `CountNoOfVowelsInString.java`, `ReversEachWordInString.java` | the loop counter never changed (endless loop) |
| `ConvertLowercaseToUpperWithoutMethods.java` | looked for a C-style `'\0'` and ran past the end of the array; converted the wrong way |
| `FindLargestNumberFormGivenArrray.java` | ran one past the end of the array; wrong second-largest logic |

Several of these were also fixed on the laptop (`laptop-files` branch); where that fix took another route, the file
shows it as a second way. See [laptop-files.md](laptop-files.md).

`ExceptionExample2` to `5` and `ExceptionHanfling` end with an uncaught exception on purpose ("what does this
print?" questions); the test checks for that exception.

## Where each problem lives now

| Original in `practiceprograms` | Modern version in | Method or topic |
|---|---|---|
| `AddAllArrayElements.java` | `ArrayPrograms` | sum |
| `AddDigitSum.java` | `NumberPrograms` | sumOfDigits |
| `AddElementsInArray.java` | `ArrayPrograms` | sum |
| `AddNNumbers.java` | `lesson19_userinput.SumOfNumbers` | reads numbers and sums them |
| `AddingTwoBinaryNumbers.java` | `NumberPrograms` | addBinary |
| `AllCharactersToLowerCasr.java` | `StringPrograms` | toLowerCaseWithoutApi |
| `ArrayElementPositionUsingBinarySearch.java` | `ArrayPrograms` | binarySearch |
| `ArrayListExample.java` | `lesson21_collections.ArrayListExample` | ArrayList methods |
| `ArrayOperationsUsingBubbleSort.java` | `ArrayPrograms` | bubbleSort |
| `ArraysExample.java` | `lesson09_arrays.LearnArrays` | Arrays.toString and indexing |
| `ArraysOfArrays.java` | `lesson09_arrays.ForLoopAndJaggedArrayDemo` | 2D and jagged arrays |
| `BankWithDrawExample.java` | `lesson22_threads.WaitNotifyDemo` | wait and notify, fixed to wait in a loop |
| `ByteToString.java` | `lesson10_strings.StringOperations` | new String(bytes) |
| `CalculateAverageAndPercentage.java` | `lesson19_userinput.SumOfNumbers` | average of typed numbers |
| `CharacterClasses.java` | `RegexPrograms` | findAll with character classes |
| `CheckAlphabetOrNot.java` | `StringPrograms` | countCharacterKinds |
| `CheckAnagaramsOrNot.java` | `StringPrograms` | isAnagram |
| `CheckAnagramOrNot.java` | `StringPrograms` | isAnagram |
| `CheckEvenOrNot.java` | `NumberPrograms` | isEven |
| `CheckEvenOrOdd.java` | `NumberPrograms` | isEven |
| `CheckEvenOrOddNumber.java` | `NumberPrograms` | isEven |
| `CheckIfaStringHasAllUniqueCharacters.java` | `StringPrograms` | hasAllUniqueCharacters |
| `CheckItIsPangramOrNot.java` | `StringPrograms` | isPangram |
| `CheckLeapYearOrNot.java` | `NumberPrograms` | isLeapYear |
| `CheckNumberPrimeOrNot.java` | `NumberPrograms` | isPrime |
| `CheckPalindromeOrNot.java` | `NumberPrograms` | isPalindrome(int) |
| `CheckPimeOrNot.java` | `NumberPrograms` | isPrime |
| `CheckPrimeOrNot.java` | `NumberPrograms` | isPrime |
| `CheckReversalEqual.java` | `NumberPrograms` | isPalindrome(int) |
| `CheckStringIsPalindromeOrNot.java` | `StringPrograms` | isPalindrome |
| `CheckeWetheAmArrayContainsDuplicatsOrNot.java` | `ArrayPrograms` | containsDuplicates |
| `CommonElementsInArray.java` | `ArrayPrograms` | commonElements |
| `CommonStringsInArray.java` | `ArrayPrograms` | commonElements (same idea with strings) |
| `ComputingLengthOfString.java` | `lesson10_strings.StringOperations` | length and charAt |
| `ConvertDecimalToBInary.java` | `NumberPrograms` | toBinary |
| `ConvertEveryFirstLetterWordCaptial.java` | `StringPrograms` | capitalizeWords |
| `ConvertLowerCaseToUpperWithOutApi.java` | `StringPrograms` | toUpperCaseWithoutApi |
| `ConvertLowercaseToUpperWithoutMethods.java` | `StringPrograms` | toUpperCaseWithoutApi |
| `ConvertUpperCaseToLowerCaseWithOutApi.java` | `StringPrograms` | toLowerCaseWithoutApi |
| `CopyOfArrays.java` | `lesson09_arrays.LearnArrays` | Arrays.copyOf and copyOfRange |
| `CopyOneStringToAnother.java` | `lesson10_strings.StringOperations` | strings are immutable, so assignment is enough |
| `CountCharOfWordsIndividual.java` | `StringPrograms` | characterFrequency |
| `CountNoOfVowelsAndConsonentsInString.java` | `StringPrograms` | countCharacterKinds |
| `CountNoOfVowelsInString.java` | `StringPrograms` | countCharacterKinds |
| `CountNumberOfVowles.java` | `StringPrograms` | countCharacterKinds |
| `CountNumberOfWordsInString.java` | `StringPrograms` | countWords |
| `CountVowConstSymbolsInString.java` | `StringPrograms` | countCharacterKinds |
| `CountWordsWithoutUsingMethods.java` | `StringPrograms` | countWords |
| `CountWordsWithoutUsingMethods1.java` | `StringPrograms` | countWords |
| `CreateFile.java` | `lesson20_fileio.WriteFileWithFilesApi` | Files API |
| `CreateFileWriteContents.java` | `lesson20_fileio.WriteFileWithFileWriter` | writing a file |
| `DeleteAllOccurenceOfGivenCharacter.java` | `StringPrograms` | removeAll |
| `Details.java` | `lesson21_collections.MapInterfaceDemo` | HashMap put, get, remove, iterate |
| `DigitSum.java` | `NumberPrograms` | sumOfDigits |
| `Digit_sum.java` | `NumberPrograms` | sumOfDigits |
| `DuplicateCharFinder.java` | `StringPrograms` | duplicateCharacters |
| `Example.java` | `StringPrograms` | reverseEachWord |
| `ExceptionExample2.java` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionExample3.java` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionExample4.java` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionExample5.java` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionHanfling.java` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionsExample.java` | `lesson18_exceptions` | try/catch lessons |
| `ExceptionsExample1.java` | `lesson18_exceptions` | try/catch lessons |
| `Factorail.java` | `NumberPrograms` | factorial |
| `FibanocciSeries.java` | `NumberPrograms` | fibonacci |
| `FibonaciiSeries.java` | `NumberPrograms` | fibonacci |
| `FibonaciiSeriesWithRecursion.java` | `NumberPrograms` | fibonacciRecursive |
| `FindDuplicateWordsInString.java` | `StringPrograms` | duplicateWords |
| `FindDuplicatesCharInString.java` | `StringPrograms` | duplicateCharacters |
| `FindDuplicatesElementsFromAnArray.java` | `ArrayPrograms` | duplicates |
| `FindDuplicatesInArray.java` | `ArrayPrograms` | duplicates |
| `FindFactorial.java` | `NumberPrograms` | factorial, factorialRecursive |
| `FindLargestAndSmallestNumberInArray.java` | `ArrayPrograms` | minAndMax |
| `FindLargestNumberFormGivenArrray.java` | `ArrayPrograms` | minAndMax |
| `FindLargestSmallestNumber.java` | `ArrayPrograms` | minAndMax |
| `FindMaximumOccuringCharacter.java` | `StringPrograms` | mostFrequentCharacter |
| `FindMissingNumberInArray.java` | `ArrayPrograms` | missingNumber |
| `FindNonDuplicatesInString.java` | `StringPrograms` | nonRepeatedCharacters |
| `FindSqaureCubeSqrt.java` | `lesson01_basics.ArithmeticOperators` | Math.pow and Math.sqrt |
| `FindSumAndInteger.java` | `lesson19_userinput.SumOfNumbers` | sum and average |
| `GenerateNumbersUpto100WithoutUsingLoop.java` | `lesson28_interview.TrickQuestions` | equalsIgnoreCase and counting without a loop |
| `GeneratePrimeNumbers.java` | `NumberPrograms` | primesUpTo (sieve) |
| `HashMapExample.java` | `lesson21_collections.MapInterfaceDemo` | HashMap |
| `HashMapExampleNine.java` | `lesson21_collections.MapInterfaceDemo` | HashMap |
| `HashSetExample.java` | `lesson21_collections.HashSetExample` | HashSet |
| `HelloWorld.java` | `lesson01_basics.HelloWorld` | first program |
| `IncrementDecrementExample1.java` | `lesson01_basics.ArithmeticOperators` | prefix and postfix ++ |
| `IncrementDecrementExample2.java` | `lesson01_basics.ArithmeticOperators` | prefix and postfix ++ |
| `KeysSetExample.java` | `lesson21_collections.IteratorExample` | iterating a key set |
| `LinkedHashSetExample.java` | `lesson21_collections.LinkedHashSetExample` | LinkedHashSet |
| `LinkedListExample.java` | `lesson21_collections.LinkedListExample` | LinkedList |
| `LowerToUpperWithoutLibrary.java` | `StringPrograms` | toUpperCaseWithoutApi |
| `MapExample.java` | `lesson21_collections.MapInterfaceDemo` | Map |
| `MultiThreadinAllMethods.java` | `lesson22_threads` | thread lessons |
| `MultitThreadingSimpleExample.java` | `lesson22_threads.ThreadClassDemo` | starting threads |
| `NumberToWordConverter.java` | `NumberPrograms` | toWords |
| `PerfectNumberOrNot.java` | `NumberPrograms` | isPerfect |
| `PreDefinedCharacterClasses.java` | `RegexPrograms` | findAll with \\d, \\w, \\s |
| `PrintAllNonRepeatedCharatersSting.java` | `StringPrograms` | nonRepeatedCharacters |
| `PrintAlphabets.java` | `PatternPrograms` | alphabetTriangle |
| `PrintArrays.java` | `lesson09_arrays.EnhancedForLoopDemo` | printing arrays |
| `PrintContentOfArray.java` | `lesson09_arrays.EnhancedForLoopDemo` | printing arrays |
| `PrintCountOfPositiveNegetiveZero.java` | `ArrayPrograms` | countSigns |
| `PrintDiamondShapOfStars.java` | `PatternPrograms` | diamond |
| `PrintDifferntTypesOfValues.java` | `lesson01_basics.PrimitiveTypes` | primitive types |
| `PrintMultiplicationTable.java` | `PatternPrograms` | multiplicationTable |
| `PrintPatternAlphabet.java` | `PatternPrograms` | alphabetTriangle |
| `PrintPrimeNumbers.java` | `NumberPrograms` | primesUpTo (sieve) |
| `Prrint2DArray.java` | `lesson09_arrays.ForLoopAndJaggedArrayDemo` | 2D arrays |
| `ReadAndPrintIntegerString.java` | `lesson19_userinput.ScannerInputDemo` | the nextInt/nextLine pitfall |
| `RegExDemo.java` | `RegexPrograms` | findAll |
| `RemoveDuplicateElementFromArray.java` | `ArrayPrograms` | removeDuplicates |
| `ReversEachWordInString.java` | `StringPrograms` | reverseEachWord |
| `ReverseAnArray.java` | `ArrayPrograms` | reverseInPlace |
| `ReverseAnumber.java` | `NumberPrograms` | reverse |
| `ReverseArray.java` | `ArrayPrograms` | reverseInPlace |
| `ReverseArrayElements.java` | `ArrayPrograms` | reverseInPlace |
| `ReverseString.java` | `StringPrograms` | reverse |
| `ReverseStringUsingApi.java` | `StringPrograms` | reverseWithApi |
| `ReverseStringUsingSet.java` | `StringPrograms` | removeDuplicateCharacters (a set drops repeats, it does not reverse) |
| `ReverseStringWithOutApi.java` | `StringPrograms` | reverse |
| `SetEntryExample.java` | `lesson21_collections.MapInterfaceDemo` | entrySet |
| `SortArrayDesendingOrder.java` | `ArrayPrograms` | bubbleSort(..., true) |
| `SortArrayInAscendingOrder.java` | `ArrayPrograms` | bubbleSort(..., false) |
| `SortMapByValue.java` | `lesson23_modernjava.StreamsDemo` | sorting and grouping with streams |
| `StarPattern.java` | `PatternPrograms` | rightTriangle |
| `StarPattern1.java` | `PatternPrograms` | rightTriangle |
| `StarPattern2.java` | `PatternPrograms` | rightTriangle |
| `StarPattern3.java` | `PatternPrograms` | rightTriangle |
| `StarPatternPyramid1.java` | `PatternPrograms` | pyramid |
| `StarPatternPyramid2.java` | `PatternPrograms` | invertedPyramid |
| `StarPatternRambus.java` | `PatternPrograms` | rhombus |
| `StingIntoStringArray.java` | `lesson10_strings.StringOperations` | split and toCharArray |
| `StringArrayToString.java` | `lesson10_strings.StringOperations` | String.join |
| `StringEachLetterCount.java` | `StringPrograms` | characterFrequency |
| `StringEachWordCount.java` | `StringPrograms` | wordFrequency |
| `StringEachWordReverse.java` | `StringPrograms` | reverseEachWord |
| `StringRemoveDuplicates.java` | `StringPrograms` | removeDuplicateCharacters |
| `StringToByte.java` | `lesson10_strings.StringOperations` | getBytes |
| `SumOfAllDigits.java` | `NumberPrograms` | sumOfDigits |
| `SumOfEvenAndOddNUmbersInString.java` | `StringPrograms` | sumEvenAndOddDigits |
| `SumOfFactorsGivenNumber.java` | `NumberPrograms` | sumOfProperFactors |
| `SwapTwoNumber.java` | `lesson27_programs.Swap2Number` | swap with a temp |
| `SwapTwoNumberWithOutTemp.java` | `lesson27_programs.Swap2Number` | swap without a temp |
| `SwapTwoNumbers.java` | `lesson27_programs.SwapNumbers` | swap |
| `SwapTwoNumbersWithOutAddSub.java` | `lesson27_programs.SwapNumbers` | swap with * and / |
| `SwapTwoNumbersWithOutThirdVariable.java` | `lesson27_programs.Swap2Number` | swap without a temp |
| `SwapTwoStrings.java` | `lesson10_strings.SwapString` | swap strings |
| `Testing.java` | `lesson28_interview.TrickQuestions` | unicode escapes in comments (question 10) |
| `Testing1.java` | `lesson28_interview.TrickQuestions` | labelled break (question 7) |
| `TraditionLoopInJava.java` | `lesson02_controlflow.LoopsDemo` | for, while, do-while |
| `TreeSetExample.java` | `lesson21_collections.TreeSetExample` | TreeSet |
| `Treeset.java` | `lesson21_collections.TreeSetExample` | TreeSet |
| `UsingHashMapStringCount.java` | `StringPrograms` | characterFrequency |
| `VectoExample.java` | `lesson21_collections.VectorExample` | Vector |
| `VerifyIfaStringHaveInteger.java` | `StringPrograms` | containsDigit |
| `VerifyIfaStringHaveIntegerUsingCharAt.java` | `StringPrograms` | containsDigit |
| `WriteFileDemo.java` | `lesson20_fileio.WriteFileWithBufferedWriter` | writing a file |
| `iteratorfor.java` | `lesson21_collections.IteratorInterfaceDemo` | Iterator |
| `priorityQueue.java` | `lesson21_collections.PriorityQueueExample` | PriorityQueue |

161 files mapped.
