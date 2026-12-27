package io.github.logeshlodi.javacore.lesson27_programs;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 27.1: number programs that come up in coding interviews.
 *
 * <p>Each program is a small static method that returns its answer instead of printing it, so it can be tested
 * and reused; {@link #main} prints a demo. This replaces about 40 near-duplicate programs from the old
 * {@code All Programs.zip} (see {@code docs/programs-index.md}), most of which read from the keyboard and could
 * not be checked automatically.
 */
public final class NumberPrograms {

    private NumberPrograms() {
    }

    public static boolean isEven(int n) {
        return n % 2 == 0; // works for negative numbers too, unlike n % 2 == 1 for odd
    }

    /** Trial division up to the square root: if n has a factor, one of them is at most sqrt(n). */
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** Sieve of Eratosthenes: all primes up to limit in O(n log log n). */
    public static List<Integer> primesUpTo(int limit) {
        List<Integer> primes = new ArrayList<>();
        if (limit < 2) {
            return primes;
        }
        boolean[] composite = new boolean[limit + 1];
        for (int i = 2; i <= limit; i++) {
            if (!composite[i]) {
                primes.add(i);
                for (long j = (long) i * i; j <= limit; j += i) {
                    composite[(int) j] = true;
                }
            }
        }
        return primes;
    }

    /** Divisible by 4, except century years, which must be divisible by 400. */
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    /** Iterative factorial with BigInteger: a long overflows after 20!. */
    public static BigInteger factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("factorial of a negative number");
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    /** Recursive factorial: the base case stops the recursion. */
    public static long factorialRecursive(int n) {
        return n <= 1 ? 1 : n * factorialRecursive(n - 1);
    }

    /** The first count Fibonacci numbers: 0, 1, 1, 2, 3, 5, ... */
    public static List<Long> fibonacci(int count) {
        List<Long> series = new ArrayList<>();
        long a = 0;
        long b = 1;
        for (int i = 0; i < count; i++) {
            series.add(a);
            long next = a + b;
            a = b;
            b = next;
        }
        return series;
    }

    /** Recursive Fibonacci: clear but exponential time; fine for small n only. */
    public static long fibonacciRecursive(int n) {
        return n < 2 ? n : fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    public static int sumOfDigits(int n) {
        int sum = 0;
        for (int rest = Math.abs(n); rest > 0; rest /= 10) {
            sum += rest % 10;
        }
        return sum;
    }

    public static int reverse(int n) {
        int reversed = 0;
        for (int rest = n; rest != 0; rest /= 10) {
            reversed = Math.multiplyExact(reversed, 10) + rest % 10; // throws instead of silently overflowing
        }
        return reversed;
    }

    public static boolean isPalindrome(int n) {
        return n >= 0 && n == reverse(n);
    }

    /** 153 = 1^3 + 5^3 + 3^3: each digit to the power of the number of digits. */
    public static boolean isArmstrong(int n) {
        if (n < 0) {
            return false;
        }
        String digits = Integer.toString(n);
        int power = digits.length();
        long sum = 0;
        for (char c : digits.toCharArray()) {
            sum += (long) Math.pow(c - '0', power);
        }
        return sum == n;
    }

    /** Sum of the factors smaller than n (proper divisors). */
    public static int sumOfProperFactors(int n) {
        int sum = n > 1 ? 1 : 0;
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n / i) {
                    sum += n / i;
                }
            }
        }
        return sum;
    }

    /** 6 = 1 + 2 + 3: equal to the sum of its proper factors. */
    public static boolean isPerfect(int n) {
        return n > 1 && sumOfProperFactors(n) == n;
    }

    /** Euclid: gcd(a, b) = gcd(b, a mod b). */
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static long lcm(int a, int b) {
        return a == 0 || b == 0 ? 0 : Math.abs((long) a / gcd(a, b) * b);
    }

    /** Decimal to binary by repeated division by 2 (Integer.toBinaryString does the same). */
    public static String toBinary(int n) {
        if (n == 0) {
            return "0";
        }
        StringBuilder bits = new StringBuilder();
        for (int rest = n; rest > 0; rest /= 2) {
            bits.append(rest % 2);
        }
        return bits.reverse().toString();
    }

    /** Adds two binary strings digit by digit with a carry, like on paper. */
    public static String addBinary(String a, String b) {
        StringBuilder sum = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int total = carry + (i >= 0 ? a.charAt(i--) - '0' : 0) + (j >= 0 ? b.charAt(j--) - '0' : 0);
            sum.append(total % 2);
            carry = total / 2;
        }
        return sum.reverse().toString();
    }

    private static final String[] BELOW_TWENTY = {"zero", "one", "two", "three", "four", "five", "six", "seven",
        "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen",
        "eighteen", "nineteen"};
    private static final String[] TENS = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy",
        "eighty", "ninety"};

    /** 1234 -> "one thousand two hundred thirty four". Works for the whole int range. */
    public static String toWords(int number) {
        if (number == 0) {
            return "zero";
        }
        if (number < 0) {
            return "minus " + toWords(Math.negateExact((long) number));
        }
        return toWords((long) number);
    }

    private static String toWords(long n) {
        if (n < 20) {
            return BELOW_TWENTY[(int) n];
        }
        if (n < 100) {
            return TENS[(int) (n / 10)] + (n % 10 != 0 ? " " + BELOW_TWENTY[(int) (n % 10)] : "");
        }
        long[] units = {1_000_000_000L, 1_000_000L, 1_000L, 100L};
        String[] names = {"billion", "million", "thousand", "hundred"};
        for (int i = 0; i < units.length; i++) {
            if (n >= units[i]) {
                long rest = n % units[i];
                return toWords(n / units[i]) + " " + names[i] + (rest != 0 ? " " + toWords(rest) : "");
            }
        }
        throw new AssertionError("unreachable");
    }

    public static void main(String[] args) {
        System.out.println("7 is prime: " + isPrime(7) + ", 21 is prime: " + isPrime(21));
        System.out.println("primes up to 30: " + primesUpTo(30));
        System.out.println("2000 leap: " + isLeapYear(2000) + ", 1900 leap: " + isLeapYear(1900));
        System.out.println("10! = " + factorial(10) + ", 25! = " + factorial(25));
        System.out.println("fibonacci: " + fibonacci(10));
        System.out.println("sum of digits of 9875: " + sumOfDigits(9875) + ", reverse of 1234: " + reverse(1234));
        System.out.println("121 palindrome: " + isPalindrome(121) + ", 153 Armstrong: " + isArmstrong(153)
                + ", 28 perfect: " + isPerfect(28));
        System.out.println("gcd(84, 36) = " + gcd(84, 36) + ", lcm(4, 6) = " + lcm(4, 6));
        System.out.println("13 in binary: " + toBinary(13) + ", 1011 + 111 = " + addBinary("1011", "111"));
        System.out.println("1234 in words: " + toWords(1234));
    }
}
