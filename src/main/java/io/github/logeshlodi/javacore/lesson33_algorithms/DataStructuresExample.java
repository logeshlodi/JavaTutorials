package io.github.logeshlodi.javacore.lesson33_algorithms;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/**
 * Lesson 33.6: data structures written by hand, to see what the collections in lesson 21 do inside.
 *
 * <ul>
 *   <li>A singly linked list: add at the end O(1) with a tail pointer, reverse in place O(n).</li>
 *   <li>A stack on a growing array: push and pop O(1), doubling the array when it is full.</li>
 *   <li>A queue made of two stacks: each element moves once, so enqueue and dequeue are O(1) on average.</li>
 *   <li>Balanced brackets: the classic stack question.</li>
 * </ul>
 */
public class DataStructuresExample {

    static final class LinkedList<T> {
        private static final class Node<T> {
            final T value;
            Node<T> next;

            Node(T value) {
                this.value = value;
            }
        }

        private Node<T> head;
        private Node<T> tail;
        private int size;

        void add(T value) {
            Node<T> node = new Node<>(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
            size++;
        }

        void reverse() {
            Node<T> previous = null;
            Node<T> current = head;
            tail = head;
            while (current != null) {
                Node<T> next = current.next;
                current.next = previous;
                previous = current;
                current = next;
            }
            head = previous;
        }

        /** The middle element: a slow pointer moves one step while a fast one moves two. */
        T middle() {
            if (head == null) {
                throw new NoSuchElementException("empty list");
            }
            Node<T> slow = head;
            Node<T> fast = head;
            while (fast.next != null && fast.next.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow.value;
        }

        int size() {
            return size;
        }

        @Override
        public String toString() {
            StringBuilder text = new StringBuilder("[");
            for (Node<T> n = head; n != null; n = n.next) {
                text.append(n.value).append(n.next == null ? "" : " -> ");
            }
            return text.append("]").toString();
        }
    }

    static final class ArrayStack<T> {
        private Object[] items = new Object[2];
        private int size;

        void push(T item) {
            if (size == items.length) {
                items = java.util.Arrays.copyOf(items, size * 2); // grow: amortised O(1) per push
            }
            items[size++] = item;
        }

        @SuppressWarnings("unchecked")
        T pop() {
            if (size == 0) {
                throw new NoSuchElementException("empty stack");
            }
            T item = (T) items[--size];
            items[size] = null; // let the garbage collector have it
            return item;
        }

        boolean isEmpty() {
            return size == 0;
        }

        int capacity() {
            return items.length;
        }
    }

    static final class TwoStackQueue<T> {
        private final Deque<T> in = new ArrayDeque<>();
        private final Deque<T> out = new ArrayDeque<>();

        void enqueue(T item) {
            in.push(item);
        }

        T dequeue() {
            if (out.isEmpty()) {
                while (!in.isEmpty()) {
                    out.push(in.pop());
                }
            }
            if (out.isEmpty()) {
                throw new NoSuchElementException("empty queue");
            }
            return out.pop();
        }
    }

    static boolean isBalanced(String text) {
        Deque<Character> open = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            switch (c) {
                case '(', '[', '{' -> open.push(c);
                case ')', ']', '}' -> {
                    char expected = c == ')' ? '(' : c == ']' ? '[' : '{';
                    if (open.isEmpty() || open.pop() != expected) {
                        return false;
                    }
                }
                default -> { }
            }
        }
        return open.isEmpty();
    }

    public static void main(String[] args) {
        LinkedList<String> steps = new LinkedList<>();
        for (String s : new String[] {"authorise", "clear", "settle"}) {
            steps.add(s);
        }
        System.out.println("list: " + steps + ", middle: " + steps.middle());
        steps.reverse();
        System.out.println("reversed: " + steps);

        ArrayStack<Integer> stack = new ArrayStack<>();
        for (int i = 1; i <= 5; i++) {
            stack.push(i);
        }
        System.out.println("stack grew to capacity " + stack.capacity() + ", pops " + stack.pop() + " first");

        TwoStackQueue<String> queue = new TwoStackQueue<>();
        queue.enqueue("T1");
        queue.enqueue("T2");
        System.out.println("queue gives " + queue.dequeue() + " first");
        System.out.println("'{[()]}' balanced: " + isBalanced("{[()]}") + ", '([)]' balanced: " + isBalanced("([)]"));
    }
}
