package io.github.logeshlodi.javacore.lesson27_programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;

/**
 * Lesson 27.3: array programs from coding interviews.
 *
 * <p>Methods that change an array say so in their name or work on a copy, so the caller's data is never changed
 * by surprise. Replaces about 30 programs from the old {@code All Programs.zip} (see
 * {@code docs/programs-index.md}).
 */
public final class ArrayPrograms {

    private ArrayPrograms() {
    }

    public static long sum(int[] numbers) {
        long total = 0; // long: the sum of many ints can overflow an int
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    public static int[] minAndMax(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("empty array");
        }
        int min = numbers[0];
        int max = numbers[0];
        for (int n : numbers) {
            min = Math.min(min, n);
            max = Math.max(max, n);
        }
        return new int[] {min, max};
    }

    /** One pass, no sorting. Empty when every element is the same. */
    public static OptionalInt secondLargest(int[] numbers) {
        Integer largest = null;
        Integer second = null;
        for (int n : numbers) {
            if (largest == null || n > largest) {
                second = largest;
                largest = n;
            } else if (n < largest && (second == null || n > second)) {
                second = n;
            }
        }
        return second == null ? OptionalInt.empty() : OptionalInt.of(second);
    }

    /** Swaps from both ends towards the middle. */
    public static void reverseInPlace(int[] numbers) {
        for (int left = 0, right = numbers.length - 1; left < right; left++, right--) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;
        }
    }

    /** Bubble sort on a copy. O(n^2): fine for learning, use Arrays.sort in real code. */
    public static int[] bubbleSort(int[] numbers, boolean descending) {
        int[] sorted = numbers.clone();
        for (int pass = 0; pass < sorted.length - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < sorted.length - 1 - pass; i++) {
                boolean outOfOrder = descending ? sorted[i] < sorted[i + 1] : sorted[i] > sorted[i + 1];
                if (outOfOrder) {
                    int temp = sorted[i];
                    sorted[i] = sorted[i + 1];
                    sorted[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // already sorted: stop early
            }
        }
        return sorted;
    }

    /** Binary search on a sorted array: halves the range each step, O(log n). Returns -1 when missing. */
    public static int binarySearch(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2; // avoids the overflow of (low + high) / 2
            if (sorted[middle] == target) {
                return middle;
            } else if (sorted[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }

    public static Set<Integer> duplicates(int[] numbers) {
        Set<Integer> seen = new LinkedHashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int n : numbers) {
            if (!seen.add(n)) {
                duplicates.add(n);
            }
        }
        return duplicates;
    }

    public static boolean containsDuplicates(int[] numbers) {
        return !duplicates(numbers).isEmpty();
    }

    public static int[] removeDuplicates(int[] numbers) {
        return Arrays.stream(numbers).distinct().toArray();
    }

    /** Numbers 1..n with one missing: expected sum n(n+1)/2 minus the actual sum. */
    public static int missingNumber(int[] oneToNWithOneMissing) {
        long n = oneToNWithOneMissing.length + 1L;
        return (int) (n * (n + 1) / 2 - sum(oneToNWithOneMissing));
    }

    public static List<Integer> commonElements(int[] a, int[] b) {
        Set<Integer> inB = new LinkedHashSet<>();
        for (int n : b) {
            inB.add(n);
        }
        Set<Integer> common = new LinkedHashSet<>();
        for (int n : a) {
            if (inB.contains(n)) {
                common.add(n);
            }
        }
        return new ArrayList<>(common);
    }

    /** [positive, negative, zero] counts. */
    public static int[] countSigns(int[] numbers) {
        int[] counts = new int[3];
        for (int n : numbers) {
            counts[n > 0 ? 0 : n < 0 ? 1 : 2]++;
        }
        return counts;
    }

    public static void main(String[] args) {
        int[] numbers = {43, 66, 89, 12, 4, 66, 9, -3, 0};
        System.out.println("numbers: " + Arrays.toString(numbers));
        System.out.println("sum " + sum(numbers) + ", min/max " + Arrays.toString(minAndMax(numbers))
                + ", second largest " + secondLargest(numbers).orElseThrow());
        System.out.println("ascending " + Arrays.toString(bubbleSort(numbers, false)));
        System.out.println("descending " + Arrays.toString(bubbleSort(numbers, true)));
        int[] sorted = bubbleSort(numbers, false);
        System.out.println("index of 43 in the sorted array: " + binarySearch(sorted, 43));
        System.out.println("duplicates " + duplicates(numbers) + ", without duplicates "
                + Arrays.toString(removeDuplicates(numbers)));
        System.out.println("missing from 1..6: " + missingNumber(new int[] {1, 2, 4, 5, 6}));
        System.out.println("common: " + commonElements(new int[] {1, 2, 3, 4}, new int[] {3, 4, 5}));
        int[] signs = countSigns(numbers);
        System.out.println("positive " + signs[0] + ", negative " + signs[1] + ", zero " + signs[2]);
        reverseInPlace(numbers);
        System.out.println("reversed in place: " + Arrays.toString(numbers));
    }
}
