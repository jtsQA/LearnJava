package demo.javaDemo.collections;

import java.util.*;

/**
 * Demonstrates usage of Map implementations: HashMap, LinkedHashMap, TreeMap, Hashtable.
 */
public class MapExamples {
    public static void main(String[] args) {
        // HashMap Example
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("A", 1);
        hashMap.put("B", 2);
        System.out.println("HashMap: " + hashMap);

        // LinkedHashMap Example
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("A", 1);
        linkedHashMap.put("B", 2);
        System.out.println("LinkedHashMap: " + linkedHashMap);

        // TreeMap Example
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("B", 2);
        treeMap.put("A", 1);
        System.out.println("TreeMap: " + treeMap);

        // Hashtable Example
        Map<String, Integer> hashtable = new Hashtable<>();
        hashtable.put("A", 1);
        hashtable.put("B", 2);
        System.out.println("Hashtable: " + hashtable);

        // --- Advanced and commented examples ---

        // HashMap: Fast, allows null keys/values, not thread-safe
        // Use when you need fast lookups and don't care about order or thread safety
        // Avoid in multi-threaded scenarios unless externally synchronized
        hashMap.put(null, 100); // null key allowed
        hashMap.put("C", null); // null value allowed
        System.out.println("HashMap with nulls: " + hashMap);

        // LinkedHashMap: Maintains insertion order, useful for predictable iteration
        // Can be used for LRU cache by overriding removeEldestEntry
        LinkedHashMap<String, Integer> lruCache = new LinkedHashMap<>(3, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
                return size() > 3;
            }
        };
        lruCache.put("A", 1);
        lruCache.put("B", 2);
        lruCache.put("C", 3);
        lruCache.get("A"); // Access A to make it recently used
        lruCache.put("D", 4); // B will be removed (least recently used)
        System.out.println("LRU Cache (LinkedHashMap): " + lruCache);

        // TreeMap: Sorted by keys, useful for range queries and ordered maps
        // Slower than HashMap, does not allow null keys
        treeMap.put("C", 3);
        // treeMap.put(null, 0); // Throws NullPointerException
        System.out.println("TreeMap (sorted): " + treeMap);
        // Submap example: get keys between A and C (inclusive)
        System.out.println("TreeMap subMap A-C: " + treeMap.subMap("A", true, "C", true));

        // Hashtable: Thread-safe, legacy, does not allow null keys/values
        // Avoid in new code, use ConcurrentHashMap for thread safety
        // hashtable.put(null, 0); // Throws NullPointerException
        // hashtable.put("C", null); // Throws NullPointerException
        System.out.println("Hashtable: " + hashtable);

        // Advanced: ConcurrentHashMap for thread-safe, high-concurrency scenarios
        // Not shown here, but use when multiple threads access/update the map

        // Iterating and modifying maps
        // Remove entries with value < 2 using Iterator
        Iterator<Map.Entry<String, Integer>> it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() != null && it.next().getValue() < 2) {
                it.remove();
            }
        }
        System.out.println("HashMap after removal: " + hashMap);

        // Merging two maps (Java 8+)
        Map<String, Integer> anotherMap = Map.of("D", 4, "E", 5);
        hashMap.putAll(anotherMap);
        System.out.println("HashMap after merging: " + hashMap);

        // Compute if absent (Java 8+)
        hashMap.computeIfAbsent("F", k -> 42);
        System.out.println("HashMap after computeIfAbsent: " + hashMap);
    }
}
