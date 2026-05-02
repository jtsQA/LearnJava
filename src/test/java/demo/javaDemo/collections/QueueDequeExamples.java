package demo.javaDemo.collections;

import java.util.*;

/**
 * Demonstrates usage of Queue and Deque implementations: LinkedList, PriorityQueue, ArrayDeque.
 */
public class QueueDequeExamples {
    public static void main(String[] args) {
        // Queue with LinkedList
        // LinkedList implements both Queue and Deque interfaces.
        // Use as a Queue when you need FIFO order and frequent insertions/removals at both ends.
        // Avoid for random access (O(n)).
        Queue<String> queue = new LinkedList<>();
        queue.add("A");
        queue.add("B");
        System.out.println("Queue poll: " + queue.poll()); // A
        // Advanced: Offer, peek, and poll
        queue.offer("C"); // Adds to tail
        System.out.println("Queue peek: " + queue.peek()); // C
        System.out.println("Queue poll: " + queue.poll()); // C

        // PriorityQueue
        // PriorityQueue orders elements according to their natural order or a Comparator.
        // Use for scheduling tasks or when you need efficient access to the smallest/largest element.
        // Avoid for random access or when you need stable ordering of equal elements.
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(3);
        priorityQueue.add(1);
        priorityQueue.add(2);
        System.out.println("PriorityQueue: " + priorityQueue);
        System.out.println("PriorityQueue poll: " + priorityQueue.poll()); // 1
        // Advanced: Custom comparator
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.addAll(Arrays.asList(1, 2, 3));
        System.out.println("Max-heap PriorityQueue: " + maxHeap);

        // ArrayDeque as Deque
        // ArrayDeque is a resizable array implementation of Deque.
        // Use for stack/queue operations when thread safety is not required.
        // Avoid for null elements (not allowed) and thread safety.
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("A");
        deque.addLast("B");
        System.out.println("Deque: " + deque);
        System.out.println("Deque removeFirst: " + deque.removeFirst()); // A
        // Advanced: Stack and queue in one
        deque.push("X"); // Stack push
        System.out.println("Deque after push: " + deque);
        System.out.println("Deque pop: " + deque.pop()); // Stack pop
        // Iterating from both ends
        deque.add("C");
        System.out.println("Deque descending: ");
        for (Iterator<String> descIt = deque.descendingIterator(); descIt.hasNext(); ) {
            System.out.println(descIt.next());
        }
    }
}
