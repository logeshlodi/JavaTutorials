package io.github.logeshlodi.javacore.lesson33_algorithms;

import java.util.Arrays;

/**
 * Lesson 33.3: sorting. Three classics, each returning a new sorted copy so the input is never changed:
 *
 * <ul>
 *   <li>Insertion sort: O(n^2), but fast on small or nearly sorted data, and stable.</li>
 *   <li>Merge sort: O(n log n) always, stable, needs O(n) extra memory.</li>
 *   <li>Quick sort: O(n log n) on average, O(n^2) on a bad pivot, sorts in place.</li>
 * </ul>
 *
 * <p>In real code use {@link Arrays#sort} or {@code List.sort}: Java sorts objects with TimSort (stable) and
 * primitives with dual-pivot quick sort. Edge cases to test: empty, one element, already sorted, reversed,
 * all equal, duplicates and negative numbers.
 */
public class SortingExample {

    static int[] insertionSort(int[] input) {
        int[] a = input.clone();
        for (int i = 1; i < a.length; i++) {
            int current = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > current) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = current;
        }
        return a;
    }

    static int[] mergeSort(int[] input) {
        if (input.length <= 1) {
            return input.clone();
        }
        int mid = input.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(input, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(input, mid, input.length));
        int[] merged = new int[input.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < left.length && j < right.length) {
            merged[k++] = left[i] <= right[j] ? left[i++] : right[j++]; // <= keeps equal values in order: stable
        }
        while (i < left.length) {
            merged[k++] = left[i++];
        }
        while (j < right.length) {
            merged[k++] = right[j++];
        }
        return merged;
    }

    static int[] quickSort(int[] input) {
        int[] a = input.clone();
        quickSort(a, 0, a.length - 1);
        return a;
    }

    private static void quickSort(int[] a, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivot = a[low + (high - low) / 2]; // the middle element avoids the worst case on sorted input
        int i = low;
        int j = high;
        while (i <= j) {
            while (a[i] < pivot) {
                i++;
            }
            while (a[j] > pivot) {
                j--;
            }
            if (i <= j) {
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
                i++;
                j--;
            }
        }
        quickSort(a, low, j);
        quickSort(a, i, high);
    }

    public static void main(String[] args) {
        int[] amounts = {900, 150, 5000, 450, 150, -20, 1200};
        System.out.println("input:     " + Arrays.toString(amounts));
        System.out.println("insertion: " + Arrays.toString(insertionSort(amounts)));
        System.out.println("merge:     " + Arrays.toString(mergeSort(amounts)));
        System.out.println("quick:     " + Arrays.toString(quickSort(amounts)));
        System.out.println("input unchanged: " + Arrays.toString(amounts));
    }
}
