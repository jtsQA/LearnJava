package org.learn.practiceQuestions.june2025;

import java.util.HashMap;
import java.util.Map;

public class IntPractise15June {

  /**
   * This class is a placeholder for practice questions and exercises.
   * <p>
   * 1. Print the elements of an array in reverse order Details: Given an integer array, print its
   * elements starting from the last element to the first. Hint: Use a for loop that starts from the
   * last index and decrements to zero.
   * <p>
   * 2. Find the frequency of each element in the array Details: Given an array of integers, print
   * each unique element along with the number of times it appears in the array. Hint: Use a HashMap
   * (or similar data structure) to store elements as keys and their counts as values.
   * <p>
   * 3. Given a string s, find the length of the longest substring without repeating characters
   * Details: For a given string, determine the length of the longest substring that contains no
   * duplicate characters. Hint: Use a sliding window approach with a HashSet or HashMap to keep
   * track of characters and their positions.
   */

  public static void main(String[] args) {

    int[] arr1 = {1, 2, 3, 4, 5};
//    printIntArrayInReverseOrder(arr1);

    int[] arr2 = {3, 6, 3, 2, 4, 7, 8, 4, 3, 5, 6, 3, 2, 1, 2, 3, 4, 5};
    IntPractise15June intPractise = new IntPractise15June();
    intPractise.findFrequencyOfEachElement(arr2);

  }

  public static void printIntArrayInReverseOrder(int[] arr) {
    System.out.println("Array in reverse order:");

    for (int i = arr.length - 1; i >= 0; i--) {
      System.out.print(arr[i] + " ");
    }
    System.out.println(); // Print a new line after printing the array in reverse order
    for (int i = arr.length - 1; i >= 0; i--) {
      System.out.print(arr[i]);
    }
    System.out.println(); // Print a new line after printing the array in reverse order
    for (int i = arr.length - 1; i >= 0; i--) {
      System.out.println(arr[i]);
    }
  }

  public void findFrequencyOfEachElement(int[] arr) {

    Map<Integer, Integer> intMap = new HashMap<>();
    for (int i = 0; i < arr.length; i++) {
      int j = arr[i];
      int count = 1;
      if (intMap.containsKey(j)) {
        count = intMap.get(j);
        count++;
        intMap.put(j, count);
      } else {
        intMap.put(j, count);
      }
    }

    System.out.println("The frequency of each element in the array:");
    for (Map.Entry<Integer, Integer> entry : intMap.entrySet()) {
      System.out.println("Element: " + entry.getKey() + ", Frequency: " + entry.getValue());
    }

    intMap.forEach((k, v) -> System.out.println("Element: " + k + ", Frequency: " + v));

  }

}

