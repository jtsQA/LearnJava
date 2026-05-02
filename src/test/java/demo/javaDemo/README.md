# Java Comprehensive Demo

This demo covers essential and advanced Java concepts, with detailed code examples and explanations. Each section includes comments on how, when, and why to use the concept, as well as when not to use it.

## Table of Contents

1. [Object-Oriented Programming (OOP)](#oop)
2. [Exception Handling](#exception-handling)
3. [Collections](#collections)
4. [Concurrency: Threads, Synchronization, ExecutorService](#concurrency)
5. [Design Patterns: Singleton, Factory, Page Object Model](#design-patterns)
6. [Streams, Lambdas, Functional Programming](#streams-lambdas-functional)
7. [Memory Management & Garbage Collection](#memory-management)
8. [Core Java Programs](#core-java-programs)
9. [Collections & Data Structures (Advanced)](#collections-advanced)
10. [Exception Handling (Advanced)](#exception-handling-advanced)
11. [Multithreading & Concurrency (Advanced)](#concurrency-advanced)
12. [Java 8 (Lambdas & Streams)](#java8)

---

## 1. <a name="oop"></a>Object-Oriented Programming (OOP)
- **How:** Use classes, objects, inheritance, polymorphism, encapsulation, and abstraction.
- **When:** For modular, maintainable, and reusable code.
- **Why:** OOP helps manage complexity in large codebases.
- **When Not To:** For very small scripts or when performance is critical and OOP overhead is not justified.

## 2. <a name="exception-handling"></a>Exception Handling
- **How:** Use try-catch-finally blocks, custom exceptions.
- **When:** To handle runtime errors gracefully.
- **Why:** Prevents program crashes and allows recovery.
- **When Not To:** Avoid catching generic `Exception` unless necessary.

## 3. <a name="collections"></a>Collections
- **How:** Use List, Set, Map, and their implementations.
- **When:** To store and manipulate groups of objects.
- **Why:** Collections provide flexible data structures.
- **When Not To:** For primitive arrays or when performance is critical.

## 4. <a name="concurrency"></a>Concurrency: Threads, Synchronization, ExecutorService
- **How:** Use `Thread`, `Runnable`, `synchronized`, `ExecutorService`.
- **When:** For parallelism, responsiveness, or background tasks.
- **Why:** Improves performance on multi-core systems.
- **When Not To:** For simple, single-threaded tasks.

## 5. <a name="design-patterns"></a>Design Patterns: Singleton, Factory, Page Object Model
- **How:** Implement reusable solutions to common problems.
- **When:** To improve code structure and maintainability.
- **Why:** Patterns are proven, best-practice solutions.
- **When Not To:** Avoid overusing patterns in simple code.

## 6. <a name="streams-lambdas-functional"></a>Streams, Lambdas, Functional Programming
- **How:** Use Java Streams API, lambda expressions, functional interfaces.
- **When:** For concise, readable, and parallelizable code.
- **Why:** Simplifies collection processing.
- **When Not To:** For simple loops or when debugging is difficult.

## 7. <a name="memory-management"></a>Memory Management & Garbage Collection
- **How:** Understand heap, stack, references, and GC.
- **When:** Always relevant, especially for large/long-running apps.
- **Why:** Prevents memory leaks and optimizes performance.
- **When Not To:** N/A (always important, but manual management is rare in Java).

## 8. <a name="core-java-programs"></a>Core Java Programs
- Palindrome check
- Factorial using recursion
- String reversal without built-in methods
- Number swapping without a third variable
- Counting character occurrences

## 9. <a name="collections-advanced"></a>Collections & Data Structures (Advanced)
- Removing duplicates from an ArrayList
- Sorting a HashMap by values
- Custom LinkedList implementation
- First non-repeating character
- Most frequently occurring word

## 10. <a name="exception-handling-advanced"></a>Exception Handling (Advanced)
- Handling multiple exceptions in a single catch block
- Try-with-resources

## 11. <a name="concurrency-advanced"></a>Multithreading & Concurrency (Advanced)
- Callable & Future
- Deadlock scenario and resolution

## 12. <a name="java8"></a>Java 8 (Lambdas & Streams)
- Filtering even numbers with Streams
- Converting strings to uppercase with Lambdas
- Sorting employees by salary
- Finding the second highest number using Streams

---

## Running the Demos

To compile and run all the main demo programs from the terminal, use the following command from the root of your project:

```
cd src/test/java/demo/javaDemo && javac -d ../../../../../../../target CoreJavaProgramsDemo.java CollectionsDataStructuresDemo.java ExceptionHandlingDemo.java ConcurrencyDemo.java StreamsLambdasDemo.java && java -cp ../../../../../../../target demo.javaDemo.CoreJavaProgramsDemo && java -cp ../../../../../../../target demo.javaDemo.CollectionsDataStructuresDemo && java -cp ../../../../../../../target demo.javaDemo.ExceptionHandlingDemo && java -cp ../../../../../../../target demo.javaDemo.ConcurrencyDemo && java -cp ../../../../../../../target demo.javaDemo.StreamsLambdasDemo
```

**Explanation:**
- `cd src/test/java/demo/javaDemo` — Changes directory to where the demo Java files are located.
- `javac -d ../../../../../../../target ...` — Compiles all the main demo Java files and puts the compiled classes in the `target` directory.
- Each `java -cp ... demo.javaDemo.<ClassName>` command runs one of the demo programs using the compiled classes in the `target` directory.
- This sequence will show the output for each demo, verifying that all examples work as expected.

---

Each Java file in this demo is thoroughly commented. See the code for details and practical examples. Each program includes real-world examples and detailed comments explaining the logic and reasoning behind the solution. See the respective Java files for code and explanations.
