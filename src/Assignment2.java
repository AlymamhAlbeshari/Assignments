package Assignmentss;

import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Assignment2 {

    // Q1. Reverse a string using Stack
    public static String reverseString(String text) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();

        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return reversed.toString();
    }

    // Q2. Sort a stack using another stack
    public static Stack<Integer> sortStack(Stack<Integer> input) {
        Stack<Integer> auxiliary = new Stack<>();

        while (!input.isEmpty()) {
            int current = input.pop();

            while (!auxiliary.isEmpty()
                    && auxiliary.peek() > current) {
                input.push(auxiliary.pop());
            }

            auxiliary.push(current);
        }

        return auxiliary;
    }

    // Q3. Reverse a Queue using a Stack
    public static Queue<Integer> reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();

        while (!queue.isEmpty()) {
            stack.push(queue.remove());
        }

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }

        return queue;
    }

    // Q5. Merge two sorted queues
    public static Queue<Integer> mergeSortedQueues(
            Queue<Integer> first, Queue<Integer> second) {

        Queue<Integer> merged = new LinkedList<>();

        while (!first.isEmpty() && !second.isEmpty()) {

            if (first.peek() <= second.peek()) {
                merged.add(first.remove());
            } else {
                merged.add(second.remove());
            }
        }

        while (!first.isEmpty()) {
            merged.add(first.remove());
        }

        while (!second.isEmpty()) {
            merged.add(second.remove());
        }

        return merged;
    }

    // Main method
    public static void main(String[] args) {

        // Test Q1
        System.out.println("Q1 - Reversed string: "
                + reverseString("HELLO"));

        // Test Q2
        Stack<Integer> numbers = new Stack<>();

        numbers.push(5);
        numbers.push(1);
        numbers.push(4);
        numbers.push(2);

        Stack<Integer> sorted = sortStack(numbers);

        System.out.println("Q2 - Sorted stack (top to bottom): "
                + sorted);

        // Test Q3
        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        reverseQueue(queue);

        System.out.println("Q3 - Reversed queue: " + queue);

        // Test Q5
        Queue<Integer> queue1 = new LinkedList<>();

        queue1.add(1);
        queue1.add(4);
        queue1.add(7);

        Queue<Integer> queue2 = new LinkedList<>();

        queue2.add(2);
        queue2.add(3);
        queue2.add(8);

        Queue<Integer> result = mergeSortedQueues(queue1, queue2);

        System.out.println("Q5 - Merged sorted queue: " + result);
    }
}
