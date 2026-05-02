package testNGTests;

import demo.testNG.TestNGSimpleListener;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestNGSimpleListener.class})
public class TestNGAnnotations {

  // @formatter:off
  @Test(
      description = "Test with description",
      priority = 1,
      groups = {"group1", "demo"},
      enabled = true,
      invocationCount = 2,
      invocationTimeOut = 1000,
      timeOut = 2000,
      dependsOnMethods = {"testDependsOn"},
      alwaysRun = false,
      expectedExceptions = {ArithmeticException.class},
      expectedExceptionsMessageRegExp = ".*by zero.*",
      dataProvider = "demoProvider",
      dataProviderClass = TestNGAnnotations.class
  )
  // @formatter:on

  public void testDemo(int value) {
    int result = 1 / value; // Will throw ArithmeticException when value is 0
    Assert.assertTrue(result >= 0);
  }

  @Test(priority = 0)
  public void testDependsOn() {
    Assert.assertTrue(true);
  }

  @Test(groups = {"group2"}, enabled = false)
  public void testDisabled() {
    Assert.fail("This test should be disabled");
  }

  @Test(groups = {"group3"}, dependsOnGroups = {"group1"}, alwaysRun = true)
  public void testDependsOnGroup() {
    Assert.assertTrue(true);
  }

  @Test(invocationCount = 1, successPercentage = 100)
  public void testSuccessPercentage() {
    Assert.assertTrue(true);
  }

  @Test(priority = 2)
  public void testSkip() {
    throw new SkipException("Skipping this test");
  }

  @org.testng.annotations.DataProvider(name = "demoProvider")
  public static Object[][] demoProvider() {
    return new Object[][]{{1}, {0}};
  }
}

