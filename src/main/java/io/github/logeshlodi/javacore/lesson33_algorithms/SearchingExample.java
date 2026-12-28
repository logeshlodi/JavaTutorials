package io.github.logeshlodi.javacore.lesson33_algorithms;

/**
 * Lesson 33.2: searching. Linear search reads every element, O(n), and works on any array. Binary search
 * halves a sorted array each step, O(log n): 1,000,000 elements take at most 20 looks.
 *
 * <p>Edge cases to test: an empty array, one element, the first and last element, a missing value smaller
 * than all, larger than all, and between two values.
 */
public class SearchingExample {

    static int linearSearch(int[] values, int target) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /** Returns the index of target in a sorted array, or -1. */
    static int binarySearch(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2; // not (low + high) / 2, which can overflow for huge arrays
            if (sorted[mid] == target) {
                return mid;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /** The first index whose value is >= target: where target would be inserted to keep the order. */
    static int lowerBound(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        int[] amounts = {150, 300, 450, 900, 1200, 5000};
        System.out.println("linear search for 900: index " + linearSearch(amounts, 900));
        System.out.println("binary search for 900: index " + binarySearch(amounts, 900));
        System.out.println("binary search for 901: index " + binarySearch(amounts, 901));
        System.out.println("901 would go at index " + lowerBound(amounts, 901));
    }
}
