
package Assignmentss;

import java.util.Arrays;
import java.util.Random;

public class Assignment1 {

    // Singly Linked List Node
    static class SNode {
        int data;
        SNode next;

        SNode(int data) {
            this.data = data;
        }
    }

    // Doubly Linked List Node
    static class DNode {
        int data;
        DNode prev, next;

        DNode(int data) {
            this.data = data;
        }
    }

    // Circular Linked List Node
    static class CNode {
        int data;
        CNode next;

        CNode(int data) {
            this.data = data;
        }
    }

    // Q1. Clone an array
    public static int[] cloneArray(int[] array) {
        return Arrays.copyOf(array, array.length);
    }

    // Q2. Remove a random element from an array
    public static int[] removeRandomElement(int[] array) {
        if (array == null || array.length == 0) {
            return array;
        }

        int randomIndex = new Random().nextInt(array.length);
        return removeAtIndex(array, randomIndex);
    }

    // Q3. Remove the first occurrence of a specific element
    public static int[] removeSpecificElement(int[] array, int target) {
        if (array == null) {
            return null;
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return removeAtIndex(array, i);
            }
        }

        return array;
    }

    // Helper method to remove an element by index
    private static int[] removeAtIndex(int[] array, int index) {
        int[] result = new int[array.length - 1];

        System.arraycopy(array, 0, result, 0, index);
        System.arraycopy(array, index + 1, result, index,
                array.length - index - 1);

        return result;
    }

    // Q4. Reverse an array
    public static void reverseArray(int[] array) {
        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }
    }

    // Q5. Concatenate two singly linked lists
    public static SNode concatenate(SNode first, SNode second) {
        if (first == null) {
            return second;
        }

        SNode current = first;

        while (current.next != null) {
            current = current.next;
        }

        current.next = second;
        return first;
    }

    // Q6. Rotate a singly linked list to the right
    public static SNode rotateRight(SNode head, int k) {
        if (head == null || head.next == null || k <= 0) {
            return head;
        }

        int length = 1;
        SNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k %= length;

        if (k == 0) {
            return head;
        }

        tail.next = head;

        int steps = length - k;
        SNode newTail = tail;

        while (steps-- > 0) {
            newTail = newTail.next;
        }

        SNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    // Q7. Search in a singly linked list
    public static int searchSinglyPosition(SNode head, int target) {
        int position = 0;

        while (head != null) {
            if (head.data == target) {
                return position;
            }

            head = head.next;
            position++;
        }

        return -1;
    }

    // Q8. Find the index of a value in a linked list
    public static int indexOf(SNode head, int target) {
        int index = 0;

        while (head != null) {
            if (head.data == target) {
                return index;
            }

            head = head.next;
            index++;
        }

        return -1;
    }

    // Q9. Remove a node at a specific position
    public static SNode removeAtPosition(SNode head, int position) {
        if (head == null || position < 0) {
            return head;
        }

        if (position == 0) {
            return head.next;
        }

        SNode current = head;

        for (int i = 0; current != null && i < position - 1; i++) {
            current = current.next;
        }

        if (current != null && current.next != null) {
            current.next = current.next.next;
        }

        return head;
    }

    // Q10. Remove duplicate elements from a doubly linked list
    public static DNode removeDoublyDuplicates(DNode head) {
        for (DNode current = head; current != null;
             current = current.next) {

            DNode runner = current.next;

            while (runner != null) {
                DNode nextNode = runner.next;

                if (runner.data == current.data) {
                    if (runner.prev != null) {
                        runner.prev.next = runner.next;
                    }

                    if (runner.next != null) {
                        runner.next.prev = runner.prev;
                    }
                }

                runner = nextNode;
            }
        }

        return head;
    }

    // Q11. Traverse a doubly linked list in reverse
    public static void printDoublyReverse(DNode head) {
        if (head == null) {
            System.out.println("(empty)");
            return;
        }

        DNode current = head;

        while (current.next != null) {
            current = current.next;
        }

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        System.out.println();
    }

    // Q12. Search in a doubly linked list
    public static int searchDoubly(DNode head, int target) {
        int index = 0;

        while (head != null) {
            if (head.data == target) {
                return index;
            }

            head = head.next;
            index++;
        }

        return -1;
    }

    // Q13. Insert a node in a circular linked list
    public static CNode insertCircular(CNode head, int data, int position) {
        if (position < 0) {
            return head;
        }

        CNode newNode = new CNode(data);

        if (head == null) {
            if (position == 0) {
                newNode.next = newNode;
                return newNode;
            }

            return null;
        }

        if (position == 0) {
            CNode tail = head;

            while (tail.next != head) {
                tail = tail.next;
            }

            newNode.next = head;
            tail.next = newNode;

            return newNode;
        }

        CNode current = head;
        int index = 0;

        while (index < position - 1 && current.next != head) {
            current = current.next;
            index++;
        }

        if (index != position - 1) {
            return head;
        }

        newNode.next = current.next;
        current.next = newNode;

        return head;
    }

    // Q14. Delete a node from a circular linked list
    public static CNode deleteCircular(CNode head, int position) {
        if (head == null || position < 0) {
            return head;
        }

        if (position == 0) {
            if (head.next == head) {
                return null;
            }

            CNode tail = head;

            while (tail.next != head) {
                tail = tail.next;
            }

            head = head.next;
            tail.next = head;

            return head;
        }

        CNode current = head;

        for (int i = 0; i < position - 1 && current.next != head; i++) {
            current = current.next;
        }

        if (current.next != head) {
            current.next = current.next.next;
        }

        return head;
    }

    // Q15. Search in a circular linked list
    public static int searchCircular(CNode head, int target) {
        if (head == null) {
            return -1;
        }

        CNode current = head;
        int position = 0;

        do {
            if (current.data == target) {
                return position;
            }

            current = current.next;
            position++;

        } while (current != head);

        return -1;
    }

    // Q16. Split a circular linked list into two circular halves
    public static CNode[] splitCircular(CNode head) {
        CNode[] result = new CNode[2];

        if (head == null) {
            return result;
        }

        int length = 1;
        CNode tail = head;

        while (tail.next != head) {
            tail = tail.next;
            length++;
        }

        int firstHalfSize = (length + 1) / 2;
        CNode firstTail = head;

        for (int i = 1; i < firstHalfSize; i++) {
            firstTail = firstTail.next;
        }

        CNode secondHead = firstTail.next;

        firstTail.next = head;

        if (secondHead != head) {
            tail.next = secondHead;
        }

        result[0] = head;

        if (secondHead != head) {
            result[1] = secondHead;
        }

        return result;
    }

    // Helper method to print a singly linked list
    public static void printSingly(SNode head) {
        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }

        System.out.println("null");
    }

    // Helper method to print a circular linked list
    public static void printCircular(CNode head) {
        if (head == null) {
            System.out.println("(empty)");
            return;
        }

        CNode current = head;

        do {
            System.out.print(current.data + " -> ");
            current = current.next;

        } while (current != head);

        System.out.println("(back to head)");
    }

    // Main method
    public static void main(String[] args) {

        int[] original = {10, 20, 30, 40};

        System.out.println("Clone: "
                + Arrays.toString(cloneArray(original)));

        System.out.println("Remove specific 20: "
                + Arrays.toString(removeSpecificElement(original, 20)));

        SNode list = new SNode(1);
        list.next = new SNode(2);
        list.next.next = new SNode(3);

        System.out.print("Singly list: ");
        printSingly(list);

        System.out.println("Position of 2: "
                + searchSinglyPosition(list, 2));

        CNode circle = new CNode(5);
        circle.next = new CNode(6);
        circle.next.next = new CNode(7);
        circle.next.next.next = circle;

        System.out.print("Circular list: ");
        printCircular(circle);
    }
}
