package io.github.logeshlodi.javacore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import java.util.Map;
import io.github.logeshlodi.javacore.lesson27_programs.ArrayPrograms;
import io.github.logeshlodi.javacore.lesson27_programs.NumberPrograms;
import io.github.logeshlodi.javacore.lesson27_programs.PatternPrograms;
import io.github.logeshlodi.javacore.lesson27_programs.RegexPrograms;
import io.github.logeshlodi.javacore.lesson27_programs.StringPrograms;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/** Data-driven checks for the interview programs, including the edge cases interviewers ask about. */
class InterviewProgramsTest {

    @Nested
    class Numbers {

        @ParameterizedTest
        @CsvSource({"-7,false", "0,false", "1,false", "2,true", "3,true", "4,false", "97,true", "2147483647,true"})
        void primes(int n, boolean expected) {
            assertThat(NumberPrograms.isPrime(n)).isEqualTo(expected);
        }

        @Test
        void sieveMatchesTrialDivision() {
            assertThat(NumberPrograms.primesUpTo(100)).hasSize(25)
                    .allMatch(NumberPrograms::isPrime);
        }

        @ParameterizedTest
        @CsvSource({"1900,false", "2000,true", "2024,true", "2025,false"})
        void leapYears(int year, boolean expected) {
            assertThat(NumberPrograms.isLeapYear(year)).isEqualTo(expected);
        }

        @Test
        void factorialsBeyondLongRange() {
            assertThat(NumberPrograms.factorial(0)).isEqualTo(BigInteger.ONE);
            assertThat(NumberPrograms.factorial(20)).isEqualTo(BigInteger.valueOf(2_432_902_008_176_640_000L));
            assertThat(NumberPrograms.factorial(21)).isEqualTo(new BigInteger("51090942171709440000"));
            assertThat(NumberPrograms.factorialRecursive(5)).isEqualTo(120);
            assertThatThrownBy(() -> NumberPrograms.factorial(-1)).isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void fibonacci() {
            assertThat(NumberPrograms.fibonacci(8)).containsExactly(0L, 1L, 1L, 2L, 3L, 5L, 8L, 13L);
            assertThat(NumberPrograms.fibonacciRecursive(15)).isEqualTo(610);
        }

        @ParameterizedTest
        @CsvSource({"12321,true", "1221,true", "123,false", "-121,false", "0,true"})
        void numberPalindromes(int n, boolean expected) {
            assertThat(NumberPrograms.isPalindrome(n)).isEqualTo(expected);
        }

        @Test
        void digitsAndFactors() {
            assertThat(NumberPrograms.sumOfDigits(-9875)).isEqualTo(29);
            assertThat(NumberPrograms.reverse(-120)).isEqualTo(-21);
            assertThatThrownBy(() -> NumberPrograms.reverse(1_999_999_999)).isInstanceOf(ArithmeticException.class);
            assertThat(NumberPrograms.isArmstrong(9474)).isTrue();
            assertThat(NumberPrograms.isArmstrong(100)).isFalse();
            assertThat(NumberPrograms.isPerfect(496)).isTrue();
            assertThat(NumberPrograms.isPerfect(12)).isFalse();
            assertThat(NumberPrograms.sumOfProperFactors(16)).isEqualTo(15);
            assertThat(NumberPrograms.gcd(-84, 36)).isEqualTo(12);
            assertThat(NumberPrograms.lcm(21, 6)).isEqualTo(42);
        }

        @Test
        void binary() {
            assertThat(NumberPrograms.toBinary(0)).isEqualTo("0");
            assertThat(NumberPrograms.toBinary(255)).isEqualTo(Integer.toBinaryString(255));
            assertThat(NumberPrograms.addBinary("1", "1")).isEqualTo("10");
            assertThat(NumberPrograms.addBinary("1111", "1")).isEqualTo("10000");
        }

        @ParameterizedTest
        @CsvSource(delimiter = '|', value = {
            "0|zero", "7|seven", "19|nineteen", "40|forty", "105|one hundred five",
            "1010|one thousand ten", "-42|minus forty two",
            "2000000001|two billion one",
            "-2147483648|minus two billion one hundred forty seven million four hundred eighty three thousand"
                    + " six hundred forty eight"})
        void numbersInWords(int n, String words) {
            assertThat(NumberPrograms.toWords(n)).isEqualTo(words);
        }
    }

    @Nested
    class Strings {

        @Test
        void reversing() {
            assertThat(StringPrograms.reverse("Selenium")).isEqualTo("muineleS")
                    .isEqualTo(StringPrograms.reverseWithApi("Selenium"));
            assertThat(StringPrograms.reverse("")).isEmpty();
            assertThat(StringPrograms.reverseEachWord("  Java   is fun ")).isEqualTo("avaJ si nuf");
            assertThat(StringPrograms.reverseWordOrder("Java is fun")).isEqualTo("fun is Java");
        }

        @ParameterizedTest
        @ValueSource(strings = {"madam", "Racecar", "A man, a plan, a canal: Panama", "", "x"})
        void palindromes(String text) {
            assertThat(StringPrograms.isPalindrome(text)).isTrue();
        }

        @Test
        void anagramsAndPangrams() {
            assertThat(StringPrograms.isAnagram("Dormitory", "dirty room")).isTrue();
            assertThat(StringPrograms.isAnagram("abc", "abd")).isFalse();
            assertThat(StringPrograms.isPangram("Pack my box with five dozen liquor jugs")).isTrue();
            assertThat(StringPrograms.isPangram("Hello world")).isFalse();
        }

        @Test
        void counting() {
            assertThat(StringPrograms.countCharacterKinds("Test 123!")).containsExactly(Map.entry("vowels", 1),
                    Map.entry("consonants", 3), Map.entry("digits", 3), Map.entry("spaces", 1),
                    Map.entry("symbols", 1));
            assertThat(StringPrograms.countWords("")).isZero();
            assertThat(StringPrograms.countWords(" one\ttwo\nthree ")).isEqualTo(3);
            assertThat(StringPrograms.characterFrequency("aab")).containsExactly(Map.entry('a', 2), Map.entry('b', 1));
            assertThat(StringPrograms.wordFrequency("To be, or not to be")).containsEntry("to", 2).containsEntry("be", 2);
        }

        @Test
        void duplicatesAndUniques() {
            assertThat(StringPrograms.duplicateCharacters("programming")).containsExactly('r', 'g', 'm');
            assertThat(StringPrograms.duplicateWords("a b a c b")).containsExactly("a", "b");
            assertThat(StringPrograms.firstNonRepeatedCharacter("aabbcdd")).contains('c');
            assertThat(StringPrograms.firstNonRepeatedCharacter("aabb")).isEmpty();
            assertThat(StringPrograms.nonRepeatedCharacters("hello")).containsExactly('h', 'e', 'o');
            assertThat(StringPrograms.mostFrequentCharacter("abbccc")).contains('c');
            assertThat(StringPrograms.hasAllUniqueCharacters("abcdef")).isTrue();
            assertThat(StringPrograms.hasAllUniqueCharacters("hello")).isFalse();
            assertThat(StringPrograms.removeDuplicateCharacters("banana")).isEqualTo("ban");
            assertThat(StringPrograms.removeAll("mississippi", 's')).isEqualTo("miiippi");
        }

        @Test
        void caseConversions() {
            assertThat(StringPrograms.capitalizeWords("hello  java world")).isEqualTo("Hello  Java World");
            assertThat(StringPrograms.toUpperCaseWithoutApi("abc XYZ 123")).isEqualTo("ABC XYZ 123");
            assertThat(StringPrograms.toLowerCaseWithoutApi("ABC xyz 123")).isEqualTo("abc xyz 123");
        }

        @Test
        void digitsInText() {
            assertThat(StringPrograms.containsDigit("abc1")).isTrue();
            assertThat(StringPrograms.containsDigit("abc")).isFalse();
            assertThat(StringPrograms.sumEvenAndOddDigits("x9y8z7")).containsExactly(8, 16);
        }
    }

    @Nested
    class Arrays {

        @Test
        void sumMinMaxAndSecondLargest() {
            int[] numbers = {5, 1, 9, 9, 3};
            assertThat(ArrayPrograms.sum(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE})).isEqualTo(4_294_967_294L);
            assertThat(ArrayPrograms.minAndMax(numbers)).containsExactly(1, 9);
            assertThat(ArrayPrograms.secondLargest(numbers)).hasValue(5);
            assertThat(ArrayPrograms.secondLargest(new int[] {7, 7})).isEmpty();
            assertThatThrownBy(() -> ArrayPrograms.minAndMax(new int[0])).isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void sortingAndSearching() {
            int[] numbers = {4, -2, 9, 0, 4};
            int[] ascending = ArrayPrograms.bubbleSort(numbers, false);
            assertThat(ascending).containsExactly(-2, 0, 4, 4, 9);
            assertThat(ArrayPrograms.bubbleSort(numbers, true)).containsExactly(9, 4, 4, 0, -2);
            assertThat(numbers).containsExactly(4, -2, 9, 0, 4); // the input is not changed
            assertThat(ArrayPrograms.binarySearch(ascending, 9)).isEqualTo(4);
            assertThat(ArrayPrograms.binarySearch(ascending, 5)).isEqualTo(-1);
            assertThat(ArrayPrograms.binarySearch(new int[0], 1)).isEqualTo(-1);
        }

        @Test
        void reverseInPlace() {
            int[] numbers = {1, 2, 3, 4};
            ArrayPrograms.reverseInPlace(numbers);
            assertThat(numbers).containsExactly(4, 3, 2, 1);
        }

        @Test
        void duplicatesMissingAndCommon() {
            assertThat(ArrayPrograms.duplicates(new int[] {3, 1, 3, 2, 1, 3})).containsExactly(3, 1);
            assertThat(ArrayPrograms.containsDuplicates(new int[] {1, 2, 3})).isFalse();
            assertThat(ArrayPrograms.removeDuplicates(new int[] {2, 2, 1, 2})).containsExactly(2, 1);
            assertThat(ArrayPrograms.missingNumber(new int[] {2, 3, 4})).isEqualTo(1);
            assertThat(ArrayPrograms.missingNumber(new int[] {1, 2, 3})).isEqualTo(4);
            assertThat(ArrayPrograms.commonElements(new int[] {5, 1, 5, 2}, new int[] {2, 5})).containsExactly(5, 2);
            assertThat(ArrayPrograms.countSigns(new int[] {-1, 0, 0, 3})).containsExactly(1, 1, 2);
        }
    }

    @Nested
    class PatternsAndRegex {

        @Test
        void shapes() {
            assertThat(PatternPrograms.rightTriangle(3)).containsExactly("*", "* *", "* * *");
            assertThat(PatternPrograms.pyramid(3)).containsExactly("  *", " * *", "* * *");
            assertThat(PatternPrograms.diamond(3)).containsExactly("  *", " * *", "* * *", " * *", "  *");
            assertThat(PatternPrograms.rhombus(2)).containsExactly(" * *", "* *");
            assertThat(PatternPrograms.alphabetTriangle(3)).containsExactly("A", "A B", "A B C");
            assertThat(PatternPrograms.multiplicationTable(9, 2)).containsExactly("9 x 1 = 9", "9 x 2 = 18");
        }

        @Test
        void regex() {
            assertThat(RegexPrograms.findAll("ab", "ababbab")).containsExactly("0-2:ab", "2-4:ab", "5-7:ab");
            assertThat(RegexPrograms.isPinCode("560001")).isTrue();
            assertThat(RegexPrograms.isPinCode("56000")).isFalse();
            assertThat(RegexPrograms.isEmail("first.last+qa@example.co.in")).isTrue();
            assertThat(RegexPrograms.isEmail("no-at-sign.com")).isFalse();
        }
    }
}
