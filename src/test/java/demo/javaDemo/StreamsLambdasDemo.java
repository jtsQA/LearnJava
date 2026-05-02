package demo.javaDemo;

import java.util.*;
import java.util.stream.*;

/**
 * Demonstrates Java Streams, Lambdas, and Functional Programming.
 * <p>
 * How: Use Streams API, lambda expressions, functional interfaces. When: For concise, readable,
 * parallelizable code. Why: Simplifies collection processing. When Not To: For simple loops or when
 * debugging is difficult.
 */
public class StreamsLambdasDemo {

  public static void main(String[] args) {
    List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

    // Lambda: concise function
    names.forEach(name -> System.out.println("Hello, " + name));

    // Stream: filter, map, collect
    List<String> upper = names.stream().filter(n -> n.length() > 3).map(String::toUpperCase)
        .collect(Collectors.toList());
    System.out.println("Filtered and uppercased: " + upper);

    // Parallel stream
    long count = names.parallelStream().filter(n -> n.startsWith("A")).count();
    System.out.println("Names starting with A: " + count);

    // 1. Filtering even numbers with Streams
    // Real-world example: Filtering even order IDs from a list
    List<Integer> orderIds = Arrays.asList(101, 202, 303, 404, 505);
    List<Integer> evenOrderIds = orderIds.stream().filter(id -> id % 2 == 0).collect(Collectors.toList());
    System.out.println("Even order IDs: " + evenOrderIds);

    // 2. Converting strings to uppercase with Lambdas
    // Real-world example: Standardizing user input to uppercase
    List<String> cities = Arrays.asList("london", "paris", "berlin");
    List<String> upperCities = cities.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
    System.out.println("Uppercase cities: " + upperCities);

    // 3. Sorting employees by salary
    // Real-world example: HR system sorting employees by salary
    class Employee {
      String name;
      int salary;
      Employee(String name, int salary) { this.name = name; this.salary = salary; }
      public String toString() { return name + ": $" + salary; }
    }
    List<Employee> employees = Arrays.asList(
      new Employee("Alice", 70000),
      new Employee("Bob", 50000),
      new Employee("Charlie", 90000)
    );
    employees.stream().sorted(Comparator.comparingInt(e -> e.salary))
      .forEach(e -> System.out.println("Sorted employee: " + e));

    // 4. Finding the second highest number using Streams
    // Real-world example: Finding the runner-up score in a competition
    List<Integer> scores = Arrays.asList(88, 95, 70, 95, 60);
    Integer secondHighest = scores.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
    System.out.println("Second highest score: " + secondHighest);
  }
}
