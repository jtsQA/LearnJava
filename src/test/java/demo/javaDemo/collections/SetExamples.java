package demo.javaDemo.collections;

import java.util.*;

/**
 * Demonstrates usage of Set implementations: HashSet, LinkedHashSet, TreeSet.
 */
public class SetExamples {
    public static void main(String[] args) {
        // HashSet Example
        // HashSet is backed by a HashMap and does not allow duplicates.
        // Use when you need fast operations (add, remove, contains) and do not care about order.
        // Avoid when you need sorted or insertion order, or thread safety.
        Set<String> hashSet = new HashSet<>();
        hashSet.add("A");
        hashSet.add("B");
        hashSet.add("A"); // Duplicate, will not be added
        System.out.println("HashSet: " + hashSet);
        // Advanced: Bulk operations and set algebra
        Set<String> anotherSet = new HashSet<>(Arrays.asList("B", "C", "D"));
        hashSet.retainAll(anotherSet); // Intersection
        System.out.println("HashSet after intersection: " + hashSet);

        // LinkedHashSet Example
        // LinkedHashSet maintains insertion order, useful for predictable iteration.
        // Use when you need uniqueness and order.
        // Avoid for large sets if order is not needed (slightly slower than HashSet).
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("A");
        linkedHashSet.add("B");
        linkedHashSet.add("C");
        System.out.println("LinkedHashSet: " + linkedHashSet);
        // Advanced: Remove oldest element (simulate LRU)
        Iterator<String> it = linkedHashSet.iterator();
        if (it.hasNext()) {
            String oldest = it.next();
            it.remove();
            System.out.println("LinkedHashSet after removing oldest: " + linkedHashSet);
        }

        // TreeSet Example
        // TreeSet is a NavigableSet backed by a TreeMap, keeps elements sorted.
        // Use when you need sorted order or range queries.
        // Avoid for frequent random access or if nulls are needed (TreeSet does not allow nulls).
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("B");
        treeSet.add("A");
        treeSet.add("C");
        System.out.println("TreeSet: " + treeSet);
        // Advanced: Range queries and custom comparator
        NavigableSet<String> subSet = ((TreeSet<String>) treeSet).subSet("A", true, "C", true);
        System.out.println("TreeSet subset A-C: " + subSet);
        TreeSet<String> customSorted = new TreeSet<>(Comparator.reverseOrder());
        customSorted.addAll(treeSet);
        System.out.println("TreeSet with custom comparator: " + customSorted);
    }
}
