package io.github.logeshlodi.javacore.lesson33_algorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import io.github.logeshlodi.javacore.lesson33_algorithms.DataStructuresExample.ArrayStack;
import io.github.logeshlodi.javacore.lesson33_algorithms.DataStructuresExample.LinkedList;
import io.github.logeshlodi.javacore.lesson33_algorithms.DataStructuresExample.TwoStackQueue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * The edge cases an interviewer expects you to name, written as tests: empty input, one element, the ends,
 * duplicates, negatives, and values that are not there.
 */
@DisplayName("Lesson 33: algorithms and data structures")
class AlgorithmsTest {

    @Nested
    @DisplayName("searching")
    class Searching {
        private final int[] sorted = {150, 300, 450, 900, 1200, 5000};

        @ParameterizedTest(name = "{0} is at index {1}")
        @CsvSource({"150, 0", "900, 3", "5000, 5", "149, -1", "901, -1", "5001, -1"})
        void binaryAndLinearSearchAgree(int target, int expected) {
            assertThat(SearchingExample.binarySearch(sorted, target)).isEqualTo(expected);
            assertThat(SearchingExample.linearSearch(sorted, target)).isEqualTo(expected);
        }

        @Test
        void anEmptyArrayHasNothing() {
            assertThat(SearchingExample.binarySearch(new int[0], 1)).isEqualTo(-1);
        }

        @ParameterizedTest(name = "{0} goes at index {1}")
        @CsvSource({"100, 0", "150, 0", "151, 1", "6000, 6"})
        void lowerBoundIsWhereAValueWouldGo(int target, int expected) {
            assertThat(SearchingExample.lowerBound(sorted, target)).isEqualTo(expected);
        }
    }

    @Nested
    @DisplayName("sorting")
    class Sorting {
        static Stream<Arguments> inputs() {
            return Stream.of(
                    Arguments.of("empty", new int[0]),
                    Arguments.of("one element", new int[] {7}),
                    Arguments.of("already sorted", new int[] {1, 2, 3, 4}),
                    Arguments.of("reversed", new int[] {4, 3, 2, 1}),
                    Arguments.of("all equal", new int[] {5, 5, 5}),
                    Arguments.of("duplicates and negatives", new int[] {900, 150, -20, 5000, 150, 0}),
                    Arguments.of("random", new Random(33).ints(500, -1000, 1000).toArray()));
        }

        static Stream<Arguments> sorters() {
            return Stream.of(
                    Arguments.of("insertion", (UnaryOperator<int[]>) SortingExample::insertionSort),
                    Arguments.of("merge", (UnaryOperator<int[]>) SortingExample::mergeSort),
                    Arguments.of("quick", (UnaryOperator<int[]>) SortingExample::quickSort));
        }

        static Stream<Arguments> everySorterOnEveryInput() {
            return sorters().flatMap(s -> inputs().map(i -> Arguments.of(s.get()[0], i.get()[0], s.get()[1], i.get()[1])));
        }

        @ParameterizedTest(name = "{0} sort: {1}")
        @MethodSource("everySorterOnEveryInput")
        void sortsLikeArraysSortAndLeavesTheInputAlone(String sorter, String input, UnaryOperator<int[]> sort, int[] values) {
            int[] before = values.clone();
            int[] expected = values.clone();
            Arrays.sort(expected);

            assertThat(sort.apply(values)).containsExactly(expected);
            assertThat(values).containsExactly(before);
        }
    }

    @Nested
    @DisplayName("array techniques")
    class ArrayTechniques {
        @Test
        void twoPointersFindAPairInASortedArray() {
            assertThat(ArrayTechniquesExample.pairWithSum(new int[] {100, 250, 400, 650, 900}, 1050)).get()
                    .satisfies(p -> assertThat(p).containsExactly(2, 3));
            assertThat(ArrayTechniquesExample.pairWithSum(new int[] {1, 2}, 10)).isEmpty();
        }

        @Test
        void twoSumWorksOnUnsortedInputAndDoesNotUseOneValueTwice() {
            assertThat(ArrayTechniquesExample.twoSum(new int[] {7, 2, 11, 15}, 9)).get()
                    .satisfies(p -> assertThat(p).containsExactly(0, 1));
            assertThat(ArrayTechniquesExample.twoSum(new int[] {5}, 10)).isEmpty();
        }

        @Test
        void slidingWindowFindsTheBestRun() {
            assertThat(ArrayTechniquesExample.maxWindowSum(new int[] {3, 8, 1, 9, 4, 6}, 3)).isEqualTo(19);
            assertThat(ArrayTechniquesExample.maxWindowSum(new int[] {-5, -2, -9}, 1)).isEqualTo(-2);
        }

        @ParameterizedTest
        @ValueSource(ints = {0, 7})
        void slidingWindowRefusesABadSize(int k) {
            assertThatThrownBy(() -> ArrayTechniquesExample.maxWindowSum(new int[] {1, 2, 3}, k))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void prefixSumsAnswerAnyRange() {
            long[] prefix = ArrayTechniquesExample.prefixSums(new int[] {3, 8, 1, 9, 4, 6});
            assertThat(ArrayTechniquesExample.rangeSum(prefix, 1, 4)).isEqualTo(18);
            assertThat(ArrayTechniquesExample.rangeSum(prefix, 0, 6)).isEqualTo(31);
            assertThat(ArrayTechniquesExample.rangeSum(prefix, 2, 2)).isZero();
        }

        @ParameterizedTest(name = "first unique in \"{0}\" is {1}")
        @CsvSource({"swiss, w", "payments, p", "aabb, -", "'', -"})
        void firstUniqueCharacter(String text, char expected) {
            assertThat(ArrayTechniquesExample.firstUnique(text).orElse('-')).isEqualTo(expected);
        }
    }

    @Nested
    @DisplayName("recursion")
    class Recursion {
        @ParameterizedTest(name = "{0}! = {1}")
        @CsvSource({"0, 1", "1, 1", "5, 120", "20, 2432902008176640000"})
        void factorial(int n, long expected) {
            assertThat(RecursionExample.factorial(n)).isEqualTo(expected);
        }

        @Test
        void factorialRefusesANegativeNumber() {
            assertThatThrownBy(() -> RecursionExample.factorial(-1)).isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void reverseHandlesTheEmptyString() {
            assertThat(RecursionExample.reverse("")).isEmpty();
            assertThat(RecursionExample.reverse("card")).isEqualTo("drac");
        }

        @Test
        void memoisationGivesTheSameAnswerWithFarFewerCalls() {
            long[] calls = {0};
            assertThat(RecursionExample.fibPlain(20, calls)).isEqualTo(RecursionExample.fibMemo(20, new HashMap<>()));
            assertThat(calls[0]).isGreaterThan(20_000);
            assertThat(RecursionExample.fibMemo(90, new HashMap<>())).isEqualTo(2_880_067_194_370_816_120L);
        }

        @Test
        void backtrackingFindsEverySubsetWithTheTotal() {
            assertThat(RecursionExample.subsetsWithSum(new int[] {100, 200, 300, 400}, 500))
                    .containsExactly(List.of(100, 400), List.of(200, 300));
            assertThat(RecursionExample.subsetsWithSum(new int[] {100}, 50)).isEmpty();
        }

        @Test
        void permutationsOfThreeLettersAreSixAndUnique() {
            assertThat(RecursionExample.permutations("abc")).hasSize(6).doesNotHaveDuplicates().contains("cab");
        }
    }

    @Nested
    @DisplayName("data structures")
    class DataStructures {
        @Test
        void linkedListReversesAndFindsItsMiddle() {
            LinkedList<String> list = new LinkedList<>();
            List.of("a", "b", "c", "d", "e").forEach(list::add);

            assertThat(list.middle()).isEqualTo("c");
            list.reverse();
            assertThat(list).hasToString("[e -> d -> c -> b -> a]");
            list.add("z"); // the tail must point at the new last node after a reverse
            assertThat(list).hasToString("[e -> d -> c -> b -> a -> z]");
            assertThat(list.size()).isEqualTo(6);
        }

        @Test
        void anEmptyListHasNoMiddle() {
            assertThatThrownBy(() -> new LinkedList<String>().middle()).isInstanceOf(NoSuchElementException.class);
        }

        @Test
        void stackIsLastInFirstOutAndGrows() {
            ArrayStack<Integer> stack = new ArrayStack<>();
            for (int i = 1; i <= 5; i++) {
                stack.push(i);
            }
            assertThat(stack.capacity()).isEqualTo(8);
            assertThat(List.of(stack.pop(), stack.pop())).containsExactly(5, 4);
        }

        @Test
        void popOnAnEmptyStackFails() {
            assertThatThrownBy(() -> new ArrayStack<String>().pop()).isInstanceOf(NoSuchElementException.class);
        }

        @Test
        void twoStackQueueIsFirstInFirstOutEvenWhenMixed() {
            TwoStackQueue<String> queue = new TwoStackQueue<>();
            queue.enqueue("T1");
            queue.enqueue("T2");
            assertThat(queue.dequeue()).isEqualTo("T1");
            queue.enqueue("T3");
            assertThat(List.of(queue.dequeue(), queue.dequeue())).containsExactly("T2", "T3");
            assertThatThrownBy(queue::dequeue).isInstanceOf(NoSuchElementException.class);
        }

        @ParameterizedTest(name = "\"{0}\" balanced: {1}")
        @CsvSource({"'{[()]}', true", "'([)]', false", "'((', false", "'', true", "'a(b)c', true", "')(', false"})
        void balancedBrackets(String text, boolean expected) {
            assertThat(DataStructuresExample.isBalanced(text)).isEqualTo(expected);
        }
    }

    @Nested
    @DisplayName("graphs")
    class Graphs {
        private final GraphExample flow = new GraphExample()
                .edge("login", "shop").edge("shop", "cart").edge("shop", "search")
                .edge("search", "product").edge("product", "cart").edge("cart", "checkout");

        @Test
        void breadthFirstVisitsByDistance() {
            assertThat(flow.breadthFirst("login")).containsExactly("login", "shop", "cart", "search", "checkout", "product");
        }

        @Test
        void depthFirstGoesDeepFirst() {
            assertThat(flow.depthFirst("login")).containsExactly("login", "shop", "cart", "checkout", "search", "product");
        }

        @Test
        void shortestPathHasTheFewestHops() {
            assertThat(flow.shortestPath("login", "checkout")).contains(List.of("login", "shop", "cart", "checkout"));
            assertThat(flow.shortestPath("checkout", "login")).isEmpty();
            assertThat(flow.shortestPath("login", "login")).contains(List.of("login"));
        }

        @Test
        void findsACycleOnlyWhereThereIsOne() {
            assertThat(flow.hasCycle()).isFalse();
            assertThat(new GraphExample().edge("a", "b").edge("b", "c").edge("c", "a").hasCycle()).isTrue();
            assertThat(new GraphExample().edge("a", "a").hasCycle()).isTrue();
        }
    }
}
