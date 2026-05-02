# Java Collections Comprehensive Guide

## 1. Detailed Explanation of Collections

### 1.1 Interfaces

#### Collection
- **Description:** The root interface of the Java Collections Framework. It represents a group of objects, known as elements.
- **Key Methods:** add(), remove(), size(), iterator(), contains()
- **Usage:** Base for more specific interfaces like List, Set, and Queue.

#### List
- **Description:** An ordered collection (sequence) that allows duplicate elements. Elements can be accessed by their integer index.
- **Implementations:** ArrayList, LinkedList, Vector, Stack
- **Usage:** When you need to maintain insertion order and allow duplicates.

#### Set
- **Description:** A collection that does not allow duplicate elements. No positional access.
- **Implementations:** HashSet, LinkedHashSet, TreeSet
- **Usage:** When you need to ensure uniqueness.

#### Queue
- **Description:** Designed for holding elements prior to processing (FIFO). Supports insertion, removal, and inspection.
- **Implementations:** LinkedList, PriorityQueue, ArrayDeque
- **Usage:** Useful for task scheduling, breadth-first search, etc.

#### Deque
- **Description:** Double-ended queue supporting element insertion and removal at both ends.
- **Implementations:** ArrayDeque, LinkedList
- **Usage:** Useful for stack and queue implementations.

#### Map
- **Description:** An object that maps keys to values. No duplicate keys allowed.
- **Implementations:** HashMap, LinkedHashMap, TreeMap, Hashtable
- **Usage:** When you need key-value associations.

### 1.2 Classes

#### ArrayList
- **Characteristics:** Resizable array, fast random access, slow insertions/removals except at end.
- **Advantages:** Fast access, dynamic resizing.
- **Disadvantages:** Slow for frequent insertions/deletions in the middle.
- **Use Case:** Storing and accessing data by index.
- **Example:**
```java
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
System.out.println(list.get(1)); // B
```

#### LinkedList
- **Characteristics:** Doubly-linked list, fast insertions/removals, slow random access.
- **Advantages:** Efficient for frequent insertions/deletions.
- **Disadvantages:** More memory, slower access by index.
- **Use Case:** Implementing queues, stacks.
- **Example:**
```java
List<String> list = new LinkedList<>();
list.add("A");
list.add("B");
list.remove(0);
```

#### Vector
- **Characteristics:** Synchronized, resizable array.
- **Advantages:** Thread-safe.
- **Disadvantages:** Slower due to synchronization.
- **Use Case:** Legacy code requiring thread safety.

#### Stack
- **Characteristics:** LIFO stack, extends Vector.
- **Advantages:** Simple stack operations.
- **Disadvantages:** Legacy, prefer Deque for new code.
- **Use Case:** Stack operations.

#### HashSet
- **Characteristics:** Backed by HashMap, no duplicates, unordered.
- **Advantages:** Fast operations.
- **Disadvantages:** No order.
- **Use Case:** Unique elements.

#### LinkedHashSet
- **Characteristics:** Maintains insertion order.
- **Advantages:** Predictable iteration order.
- **Disadvantages:** Slightly slower than HashSet.
- **Use Case:** Unique elements with order.

#### TreeSet
- **Characteristics:** Sorted set, backed by TreeMap.
- **Advantages:** Sorted order.
- **Disadvantages:** Slower than HashSet.
- **Use Case:** Unique, sorted elements.

#### PriorityQueue
- **Characteristics:** Elements ordered by natural order or comparator.
- **Advantages:** Efficient priority-based retrieval.
- **Disadvantages:** No random access.
- **Use Case:** Task scheduling.

#### ArrayDeque
- **Characteristics:** Resizable array, double-ended queue.
- **Advantages:** Fast insertions/removals at both ends.
- **Disadvantages:** Not thread-safe.
- **Use Case:** Stack/queue replacement.

#### HashMap
- **Characteristics:** Key-value pairs, allows one null key, unordered.
- **Advantages:** Fast access.
- **Disadvantages:** No order.
- **Use Case:** Caching, lookup tables.
- **Example:**
```java
Map<String, Integer> map = new HashMap<>();
map.put("A", 1);
map.put("B", 2);
System.out.println(map.get("A")); // 1
```

#### LinkedHashMap
- **Characteristics:** Maintains insertion order.
- **Advantages:** Predictable iteration order.
- **Disadvantages:** Slightly slower than HashMap.
- **Use Case:** LRU cache.

#### TreeMap
- **Characteristics:** Sorted by keys.
- **Advantages:** Sorted order.
- **Disadvantages:** Slower than HashMap.
- **Use Case:** Sorted key-value pairs.

#### Hashtable
- **Characteristics:** Synchronized, legacy, no null keys/values.
- **Advantages:** Thread-safe.
- **Disadvantages:** Slower, legacy.
- **Use Case:** Legacy thread-safe maps.

## 2. Interview Questions with Explanations

### Easy

**Q1: What is the difference between List and Set?**
- **A:** List allows duplicates and maintains insertion order. Set does not allow duplicates and may not maintain order.

**Q2: How does a HashMap work internally?**
- **A:** HashMap uses a hash function to compute an index for each key, storing entries in buckets. Collisions are handled by linked lists or trees (since Java 8).

**Q3: Explain the difference between ArrayList and LinkedList.**
- **A:** ArrayList uses a dynamic array, fast random access, slow insertions/deletions. LinkedList uses nodes, fast insertions/deletions, slow random access.

### Intermediate

**Q4: How do you decide when to use HashSet over TreeSet?**
- **A:** Use HashSet for fast operations and no order. Use TreeSet for sorted elements.

**Q5: Explain how ConcurrentHashMap is different from HashMap and why it is used.**
- **A:** ConcurrentHashMap is thread-safe and allows concurrent access without locking the entire map. HashMap is not thread-safe.

**Q6: Describe how you would remove duplicates from a List.**
- **A:** Convert the List to a Set (e.g., new HashSet<>(list)), or use Java Streams: `list.stream().distinct().collect(Collectors.toList())`.

### Difficult

**Q7: How would you implement a custom collection class?**
- **A:** Implement the Collection interface and override required methods. Use an internal data structure (e.g., array or linked list) to store elements.

**Q8: Explain the working of the hashing function in Java.**
- **A:** The hashCode() method returns an integer hash code. HashMap uses this to determine the bucket index. Good hash functions distribute keys uniformly.

**Q9: How would you design a system that requires constant time for inserts and deletions?**
- **A:** Use a HashMap for key-value pairs, or a combination of HashMap and LinkedList for order-sensitive operations (e.g., LRU cache).

## 3. Interview Focus Areas

- **Time and Space Complexity:** Know the Big O for add, remove, contains, get, etc., for each collection.
- **Performance Questions:** Be ready to compare performance of ArrayList vs LinkedList, HashSet vs TreeSet, etc.
- **Internal Implementations:** Understand how HashMap handles collisions, how TreeMap maintains order, and how resizing works.

---

This guide provides a comprehensive overview of Java collections, practical code examples, and interview-focused explanations to help you master collections for technical interviews, including those at Atlassian.
