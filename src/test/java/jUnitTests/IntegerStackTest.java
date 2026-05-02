package jUnitTests;

//import org.junit.jupiter.api.Assert;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;

import org.tasks.IntegerStackUsingArray;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class IntegerStackTest {

  private IntegerStackUsingArray stack;

  //    @BeforeEach
  @BeforeMethod
  public void setUpStack() {
    int[] intStack = new int[]{10, 20, 30};
    stack = new IntegerStackUsingArray(intStack.length);
    for (int value : intStack) {
      stack.push(value);
    }
  }

  @Test
  public void testPop() {
//        Assertions.assertEquals(30, stack.pop(), "The last value removed from stack is not matching");
    Assert.assertEquals(stack.pop(), 30, "The last value removed from stack is not matching");
    Assert.assertEquals(stack.pop(), 20, "The last value removed from stack is not matching");
    Assert.assertEquals(stack.pop(), 10, "The last value removed from stack is not matching");
  }

  @Test
  public void testPeek() {
    Assert.assertEquals(stack.peek(), 30, "The last value in stack is not matching");
  }

  @Test
  public void testSize() {
    Assert.assertEquals(stack.size(), 3, "The stack size is not matching");
  }

  @Test
  public void testIsEmpty() {
    Assert.assertFalse(stack.isEmpty(), "The stack is empty");
    while (!stack.isEmpty()) {
      stack.pop();
    }
    Assert.assertTrue(stack.isEmpty(), "The stack is not empty");
  }

  @Test
  public void testIsFull() {
    Assert.assertTrue(stack.isFull(), "The stack is not full");
    stack.pop();
    Assert.assertFalse(stack.isFull(), "The stack is full");
  }

}
