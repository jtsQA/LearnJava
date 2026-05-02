package demo.javaDemo.collections;

import java.util.*;

/**
 * Demonstrates usage of ArrayList, LinkedList, Vector, and Stack.
 */
public class ListExamples {
    public static void main(String[] args) {
        // ArrayList Example
        // ArrayList is a resizable array implementation of List.
        // Use when you need fast random access and infrequent insertions/removals except at the end.
        // Avoid for frequent insertions/removals in the middle, as shifting elements is costly (O(n)).
        // Example: Storing a list of items where order matters and duplicates are allowed.
        List<String> arrayList = new ArrayList<>();
        arrayList.add("A");
        arrayList.add("B");
        arrayList.add(1, "C"); // Insert at index 1
        System.out.println("ArrayList: " + arrayList);
        arrayList.remove("B"); // Remove by value
        System.out.println("ArrayList after removal: " + arrayList);
        // Advanced: Bulk operations
        arrayList.addAll(Arrays.asList("D", "E"));
        arrayList.removeIf(s -> s.equals("C")); // Remove by condition
        System.out.println("ArrayList after bulk ops: " + arrayList);

        // LinkedList Example
        // LinkedList is a doubly-linked list implementation of List and Deque.
        // Use when you need frequent insertions/removals at both ends or in the middle.
        // Avoid for random access, as get(index) is O(n).
        // Example: Implementing a queue or stack.
        List<String> linkedList = new LinkedList<>();
        linkedList.add("A");
        linkedList.add("B");
        linkedList.add(1, "C");
        System.out.println("LinkedList: " + linkedList);
        linkedList.remove(0); // Remove first element
        System.out.println("LinkedList after removal: " + linkedList);
        // Advanced: Use as Deque
        Deque<String> dequeList = (Deque<String>) linkedList;
        dequeList.addFirst("X");
        dequeList.addLast("Y");
        System.out.println("LinkedList as Deque: " + dequeList);

        // Vector Example
        // Vector is a synchronized, resizable array. Legacy class.
        // Use only if thread safety is required and alternatives like Collections.synchronizedList are not suitable.
        // Avoid in new code due to performance overhead.
        Vector<String> vector = new Vector<>();
        vector.add("A");
        vector.add("B");
        vector.addElement("C"); // Legacy method
        System.out.println("Vector: " + vector);
        // Advanced: Thread-safe iteration
        synchronized (vector) {
            for (String s : vector) {
                System.out.println("Vector element: " + s);
            }
        }

        // Stack Example
        // Stack is a legacy class extending Vector, implements LIFO stack.
        // Use Deque (ArrayDeque or LinkedList) for stack operations in new code.
        // Avoid Stack due to legacy design and performance.
        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");
        System.out.println("Stack: " + stack);
        System.out.println("Stack pop: " + stack.pop());
        // Advanced: Custom stack with Deque
        Deque<String> customStack = new ArrayDeque<>();
        customStack.push("X");
        customStack.push("Y");
        System.out.println("Custom stack (Deque): " + customStack);
        System.out.println("Custom stack pop: " + customStack.pop());
    }
}
