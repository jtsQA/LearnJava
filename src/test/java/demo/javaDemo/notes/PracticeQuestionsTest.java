package demo.javaDemo.notes;

import java.util.List;
import java.util.function.Consumer;
import org.apache.hc.core5.http.Chars;
import org.testng.annotations.Test;

public class PracticeQuestionsTest {

  @Test
  public void isPalindromeTest() {
    List<String> words = List.of("madam", "jane", "Malayalam", "alice", "Bob");

    words.forEach(new Consumer<String>() {
      @Override
      public void accept(String s) {
        System.out.println("words = " + s);
      }
    });

    words.forEach(s-> System.out.println("lambda words = " + s));

    words.forEach(System.out::println);

    for (String input : words) {
      System.out.printf("'%s' is palindrome: %b%n", input, isPalindrome(input));
    }

  }

  public static boolean isPalindrome(String input) {
    int left = 0;
    int right = input.length() - 1;
    while (left < right) {
      if (input.toLowerCase().charAt(left) != input.toLowerCase().charAt(right)) {
        return false;
      }
      left++;
      right--;
    }
    return true;
  }


  @Test
  public void factorialTest() {
    List<Integer> numbers = List.of(4, 5, 7, 9);
    for (int input : numbers) {
      System.out.printf("Factorial of %d: %d%n", input, factorial(input));
    }
  }

  public static int factorial(int n) {
    if (n <= 1) {
      return 1;
    }
    return n * factorial(n - 1);
  }

  @Test
  public void reverseStringTest() {
    List<String> words = List.of("madam", "jane", "Malayalam", "alice", "Bob");
    for (String input : words) {
      System.out.printf("Reverse of %s: %s%n", input, reverseString(input));
    }
  }

  public static String reverseString(String input) {
    char[] charArray = input.toCharArray();
    int left = 0;
    int right = charArray.length - 1;
    while (left < right) {
      char temp = charArray[left];
      charArray[left] = charArray[right];
      charArray[right] = temp;
      left++;
      right--;
    }
    return new String(charArray);
  }


  @Test
  public void swapNumbersTest() {
    int a = 5342;
    int b = 1729;
    System.out.printf("Numbers before swap:      a = %d, b = %d%n", a, b);
    a = a + b;
    System.out.printf("Numbers after 1st swap:   a = %d, b = %d%n", a, b);
    b = a - b;
    System.out.printf("Numbers after 2nd swap:   a = %d, b = %d%n", a, b);
    a = a - b;
    System.out.printf("Numbers after final swap: a = %d, b = %d%n", a, b);
  }


  @Test
  public void countOccurrencesOfWordTest() {
    String sentence = "Java is simple, Java is powerful, Java is Java";
    String text = "java";
    System.out.printf("Occurrences of '%s' in '%s': %d%n", text, sentence,
        countOccurrencesOfWord(sentence, text));
  }

  public static int countOccurrencesOfWord(String sentence, String text) {
    String[] words = sentence.toLowerCase().split(" ");
    int count = 0;
    for (String word : words) {
      if (word.equals(text.toLowerCase())) {
        count++;
      }
    }
    return count;
  }


}
