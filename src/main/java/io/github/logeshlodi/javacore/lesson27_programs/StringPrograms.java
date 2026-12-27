package io.github.logeshlodi.javacore.lesson27_programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Lesson 27.2: string programs from coding interviews.
 *
 * <p>Where interviewers often ask for a version "without library methods", that version is here, next to the one
 * you would write at work. Counting uses a {@link LinkedHashMap} so results come out in the order the characters
 * first appear. Replaces about 60 programs from the old {@code All Programs.zip} (see
 * {@code docs/programs-index.md}).
 */
public final class StringPrograms {

    private StringPrograms() {
    }

    /** Manual reverse with a StringBuilder (string + char in a loop would create a new String every round). */
    public static String reverse(String text) {
        StringBuilder reversed = new StringBuilder(text.length());
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }
        return reversed.toString();
    }

    /** The one-liner you would use at work. */
    public static String reverseWithApi(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    /** "Java is fun" -> "avaJ si nuf". */
    public static String reverseEachWord(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!result.isEmpty()) {
                result.append(' ');
            }
            result.append(reverse(word));
        }
        return result.toString();
    }

    /** "Java is fun" -> "fun is Java". */
    public static String reverseWordOrder(String sentence) {
        List<String> words = new ArrayList<>(Arrays.asList(sentence.trim().split("\\s+")));
        return String.join(" ", words.reversed());
    }

    /** Ignores case, spaces and punctuation, so "A man, a plan, a canal: Panama" is a palindrome. */
    public static boolean isPalindrome(String text) {
        String letters = text.replaceAll("[^A-Za-z0-9]", "").toLowerCase(Locale.ROOT);
        for (int left = 0, right = letters.length() - 1; left < right; left++, right--) {
            if (letters.charAt(left) != letters.charAt(right)) {
                return false;
            }
        }
        return true;
    }

    /** Same letters, same counts: "listen" and "silent". Sorting is O(n log n); counting would be O(n). */
    public static boolean isAnagram(String a, String b) {
        char[] first = a.replace(" ", "").toLowerCase(Locale.ROOT).toCharArray();
        char[] second = b.replace(" ", "").toLowerCase(Locale.ROOT).toCharArray();
        Arrays.sort(first);
        Arrays.sort(second);
        return Arrays.equals(first, second);
    }

    /** Uses every letter a to z at least once. */
    public static boolean isPangram(String text) {
        boolean[] seen = new boolean[26];
        int distinct = 0;
        for (char c : text.toLowerCase(Locale.ROOT).toCharArray()) {
            if (c >= 'a' && c <= 'z' && !seen[c - 'a']) {
                seen[c - 'a'] = true;
                distinct++;
            }
        }
        return distinct == 26;
    }

    /** Counts vowels, consonants, digits, spaces and other symbols. */
    public static Map<String, Integer> countCharacterKinds(String text) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String kind : List.of("vowels", "consonants", "digits", "spaces", "symbols")) {
            counts.put(kind, 0);
        }
        for (char c : text.toCharArray()) {
            String kind;
            if ("aeiouAEIOU".indexOf(c) >= 0) {
                kind = "vowels";
            } else if (Character.isLetter(c)) {
                kind = "consonants";
            } else if (Character.isDigit(c)) {
                kind = "digits";
            } else if (Character.isWhitespace(c)) {
                kind = "spaces";
            } else {
                kind = "symbols";
            }
            counts.merge(kind, 1, Integer::sum);
        }
        return counts;
    }

    /** Counts words without split(): a word starts where a non-space follows a space (or the start). */
    public static int countWords(String text) {
        int words = 0;
        boolean inWord = false;
        for (char c : text.toCharArray()) {
            if (Character.isWhitespace(c)) {
                inWord = false;
            } else if (!inWord) {
                inWord = true;
                words++;
            }
        }
        return words;
    }

    /** How often each character appears, spaces ignored. */
    public static Map<Character, Integer> characterFrequency(String text) {
        Map<Character, Integer> frequency = new LinkedHashMap<>();
        for (char c : text.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                frequency.merge(c, 1, Integer::sum);
            }
        }
        return frequency;
    }

    /** How often each word appears, ignoring case. */
    public static Map<String, Integer> wordFrequency(String text) {
        Map<String, Integer> frequency = new LinkedHashMap<>();
        for (String word : text.toLowerCase(Locale.ROOT).split("\\W+")) {
            if (!word.isEmpty()) {
                frequency.merge(word, 1, Integer::sum);
            }
        }
        return frequency;
    }

    public static Set<Character> duplicateCharacters(String text) {
        Set<Character> duplicates = new LinkedHashSet<>();
        characterFrequency(text).forEach((c, count) -> {
            if (count > 1) {
                duplicates.add(c);
            }
        });
        return duplicates;
    }

    public static Set<String> duplicateWords(String text) {
        Set<String> duplicates = new LinkedHashSet<>();
        wordFrequency(text).forEach((word, count) -> {
            if (count > 1) {
                duplicates.add(word);
            }
        });
        return duplicates;
    }

    /** Characters that appear exactly once, in order. */
    public static List<Character> nonRepeatedCharacters(String text) {
        List<Character> once = new ArrayList<>();
        characterFrequency(text).forEach((c, count) -> {
            if (count == 1) {
                once.add(c);
            }
        });
        return once;
    }

    public static Optional<Character> firstNonRepeatedCharacter(String text) {
        List<Character> once = nonRepeatedCharacters(text);
        return once.isEmpty() ? Optional.empty() : Optional.of(once.getFirst());
    }

    /** The most frequent character; on a tie, the one that appears first. */
    public static Optional<Character> mostFrequentCharacter(String text) {
        Character best = null;
        int bestCount = 0;
        for (Map.Entry<Character, Integer> entry : characterFrequency(text).entrySet()) {
            if (entry.getValue() > bestCount) {
                best = entry.getKey();
                bestCount = entry.getValue();
            }
        }
        return Optional.ofNullable(best);
    }

    public static boolean hasAllUniqueCharacters(String text) {
        Set<Character> seen = new LinkedHashSet<>();
        for (char c : text.toCharArray()) {
            if (!seen.add(c)) {
                return false;
            }
        }
        return true;
    }

    /** "hello java world" -> "Hello Java World". */
    public static String capitalizeWords(String sentence) {
        StringBuilder result = new StringBuilder(sentence.length());
        boolean startOfWord = true;
        for (char c : sentence.toCharArray()) {
            result.append(startOfWord ? Character.toUpperCase(c) : c);
            startOfWord = Character.isWhitespace(c);
        }
        return result.toString();
    }

    /** Without toUpperCase(): 'a' to 'z' are 32 positions after 'A' to 'Z' in ASCII. */
    public static String toUpperCaseWithoutApi(String text) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] >= 'a' && chars[i] <= 'z') {
                chars[i] = (char) (chars[i] - 32);
            }
        }
        return new String(chars);
    }

    public static String toLowerCaseWithoutApi(String text) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] >= 'A' && chars[i] <= 'Z') {
                chars[i] = (char) (chars[i] + 32);
            }
        }
        return new String(chars);
    }

    /** "programming" -> "progamin": keeps the first time each character appears. */
    public static String removeDuplicateCharacters(String text) {
        Set<Character> seen = new LinkedHashSet<>();
        for (char c : text.toCharArray()) {
            seen.add(c);
        }
        StringBuilder result = new StringBuilder();
        seen.forEach(result::append);
        return result.toString();
    }

    public static String removeAll(String text, char unwanted) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c != unwanted) {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static boolean containsDigit(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (Character.isDigit(text.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    /** Sum of the even digits and of the odd digits found in a string such as "a1b2c3d4". */
    public static int[] sumEvenAndOddDigits(String text) {
        int even = 0;
        int odd = 0;
        for (char c : text.toCharArray()) {
            if (Character.isDigit(c)) {
                int digit = c - '0';
                if (digit % 2 == 0) {
                    even += digit;
                } else {
                    odd += digit;
                }
            }
        }
        return new int[] {even, odd};
    }

    public static void main(String[] args) {
        String text = "Java is fun";
        System.out.println("reverse: " + reverse(text) + " | each word: " + reverseEachWord(text)
                + " | word order: " + reverseWordOrder(text));
        System.out.println("palindrome 'A man, a plan, a canal: Panama': "
                + isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println("anagram listen/silent: " + isAnagram("listen", "silent"));
        System.out.println("pangram: " + isPangram("The quick brown fox jumps over the lazy dog"));
        System.out.println("kinds in 'Hi 2 you!': " + countCharacterKinds("Hi 2 you!"));
        System.out.println("words in '  one two   three ': " + countWords("  one two   three "));
        System.out.println("frequency of 'banana': " + characterFrequency("banana"));
        System.out.println("duplicate words: " + duplicateWords("the cat and the hat and the bat"));
        System.out.println("first non-repeated in 'swiss': " + firstNonRepeatedCharacter("swiss").orElse('-'));
        System.out.println("most frequent in 'mississippi': " + mostFrequentCharacter("mississippi").orElse('-'));
        System.out.println("capitalized: " + capitalizeWords("hello java world"));
        System.out.println("upper without API: " + toUpperCaseWithoutApi("Selenium 4"));
        System.out.println("remove duplicates from 'programming': " + removeDuplicateCharacters("programming"));
        int[] sums = sumEvenAndOddDigits("a1b2c3d4");
        System.out.println("even digit sum " + sums[0] + ", odd digit sum " + sums[1]);
    }
}
