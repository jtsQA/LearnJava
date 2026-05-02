/*
 * ===================== TestNGAnnotationDemo.java =====================
 * Demonstrates all major TestNG @Test annotation features.
 * - Focus: How to use @Test attributes, DataProviders, dependencies, groups, skipping, disabling, parameters, factories, and listeners.
 * - Tips:
 *   - Use either @Parameters or @DataProvider for a test method, not both.
 *   - expectedExceptions is useful for negative tests (e.g., division by zero).
 *   - Use groups to organize and selectively run tests.
 *   - See testng-demo.xml for how this class is run and grouped.
 *
 * Where to use:
 *   - When you want to learn or demonstrate the full range of TestNG's @Test annotation features.
 * Where NOT to use:
 *   - For parallel or parameterized tests, see the ParallelParameterDemo classes.
 *
 * Learning direction:
 *   - Practice with different @Test attributes and DataProviders here.
 *   - Next, see ParallelParameterDemo1Test.java for parallel and group features.
 *
 * Recommended reading order:
 *   1. testng-demo.xml (suite overview)
 *   2. TestNGConfigLifecycleDemo.java (lifecycle/config)
 *   3. TestNGAnnotationDemo.java (annotation features)
 *   4. ParallelParameterDemo1Test.java, ParallelParameterDemo2Test.java (parallel/param/group)
 *   5. TestNGSimpleListener.java (listener demo)
 */

package demo.testNG;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 * Demonstrates all major TestNG @Test annotation features with clear examples.
 */
@Listeners({TestNGSimpleListener.class})
public class TestNGAnnotationDemo {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(TestNGAnnotationDemo.class);

  // ========== 1. Data-driven division tests with exception handling ===========

  /**
   * Division by zero test (expects ArithmeticException).
   *
   * This test method demonstrates how to use TestNG's expectedExceptions and expectedExceptionsMessageRegExp attributes.
   * It is parameterized using a DataProvider ("zeroDivisionDataProvider") that supplies test data (e.g., {10, 0}).
   *
   * How it works:
   * - The method attempts to divide dividend by divisor (dividend / divisor).
   * - For divisor = 0, Java throws an ArithmeticException with the message "/ by zero".
   * - TestNG expects this exception and checks that the message matches the regex ".*by zero.*".
   *
   * When will it PASS?
   * - If the method throws ArithmeticException and the exception message contains "by zero" (e.g., "/ by zero").
   *
   * When will it FAIL?
   * - If no exception is thrown (e.g., divisor is not zero).
   * - If a different exception is thrown.
   * - If the exception message does not match the regex (e.g., message is different).
   *
   * Where to use:
   * - Use this pattern to test that your code correctly throws and reports exceptions for invalid input (e.g., divide by zero, null pointer, etc.).
   * - Useful for negative/edge-case testing.
   *
   * Where NOT to use:
   * - Do not use expectedExceptions if you want to check for normal/valid results (use assertions instead).
   * - Do not use with data that does not trigger the expected exception (the test will fail).
   *
   * Example usage:
   *   @Test(expectedExceptions = {ArithmeticException.class}, expectedExceptionsMessageRegExp = ".*by zero.*")
   *   public void testDivisionByZero() {
   *     int result = 10 / 0; // Will throw ArithmeticException
   *   }
   */
  @Test(description = "Division by zero, expects ArithmeticException", priority = 1, groups = {"arithmetic", "demo"}, enabled = true, expectedExceptions = {ArithmeticException.class}, expectedExceptionsMessageRegExp = ".*by zero.*", dataProvider = "zeroDivisionDataProvider")
  public void testDivisionByZero(int dividend, int divisor) {
    // This line will throw ArithmeticException if divisor is zero
    Assert.assertEquals(dividend / divisor, dividend / divisor);
  }

  /**
   * Normal division test (no exception expected).
   *
   * This test demonstrates a standard division operation using a DataProvider.
   *
   * How it works:
   * - The method divides dividend by divisor and asserts the result is as expected.
   * - The DataProvider supplies valid (non-zero divisor) test data.
   *
   * When will it PASS?
   * - If the division is performed without exception and the result is correct.
   *
   * When will it FAIL?
   * - If an exception is thrown (e.g., divisor is zero).
   * - If the result is not as expected.
   *
   * Where to use:
   * - Use for positive/normal-case testing of arithmetic or business logic.
   *
   * Where NOT to use:
   * - Not for negative/exceptional cases (use a separate test for those).
   *
   * Example usage:
   *   @Test(dataProvider = "normalDivisionDataProvider")
   *   public void testDivisionNormal(int dividend, int divisor, int expected) {
   *     Assert.assertEquals(dividend / divisor, expected);
   *   }
   */
  @Test(description = "Division without exception", priority = 2, groups = {"arithmetic", "demo"}, enabled = true, dataProvider = "normalDivisionDataProvider")
  public void testDivisionNormal(int dividend, int divisor, int expected) {
    Assert.assertEquals(dividend / divisor, expected);
  }

  /**
   * DataProvider for normal division test (no exceptions).
   * Supplies valid dividend/divisor pairs and their expected results.
   */
  @DataProvider(name = "normalDivisionDataProvider")
  public Object[][] normalDivisionDataProvider() {
    return new Object[][]{{10, 2, 5}, {20, 4, 5}};
  }

  /**
   * DataProvider for division by zero test (expects ArithmeticException).
   * Supplies dividend/divisor pairs where divisor is zero.
   */
  @DataProvider(name = "zeroDivisionDataProvider")
  public Object[][] zeroDivisionDataProvider() {
    return new Object[][]{{10, 0}, {100, 0}};
  }

  // ========== 2. Skipping and disabling tests ==========

  /**
   * Demonstrates programmatically skipping a test.
   *
   * Practical real-time example:
   * Suppose you want to skip tests for a browser that is not supported in your current environment.
   * For example, if you are running tests on Linux and Internet Explorer is not available, you can skip such tests:
   *
   *   String browser = System.getProperty("browser", "chrome");
   *   if (browser.equalsIgnoreCase("ie")) {
   *     throw new SkipException("Skipping test: Internet Explorer is not supported on Linux.");
   *   }
   *
   * How it works:
   * - Throws SkipException to signal TestNG to skip this test at runtime.
   *
   * When will it PASS? Never (always skipped).
   * When will it FAIL? Never (always skipped).
   *
   * Where to use:
   * - To conditionally skip tests based on logic, environment, or configuration.
   *
   * Where NOT to use:
   * - For permanent disabling (use enabled = false instead).
   * - For tests that should always run (avoid skipping unless necessary).
   *
   * Example scenarios:
   * - Skipping tests for unsupported browsers, features under development, or known issues.
   *
   * Best practices:
   * - Log the reason for skipping for easier debugging.
   * - Use SkipException only when you want to skip at runtime, not statically.
   */
  @Test(groups = {"skip"}, enabled = true)
  public void testSkip() {
    // Practical example: Skip test if running on unsupported browser (e.g., Internet Explorer)
    // Get the browser name from system properties (default to "chrome" if not set)
    String browser = System.getProperty("browser", "chrome");
    // If the browser is Internet Explorer, skip this test
    if (browser.equalsIgnoreCase("ie") || browser.equalsIgnoreCase("internet explorer")) {
      throw new SkipException("Skipping test: Internet Explorer is not supported on this OS.");
    }
    // If not skipped, continue with the test logic
    log.info("Test is running on supported browser: {}", browser);
    Assert.assertTrue(browser.equalsIgnoreCase("chrome") || browser.equalsIgnoreCase("firefox"),
        "Test only supports Chrome or Firefox browsers.");
  }

  /**
   * Demonstrates disabling a test.
   *
   * How it works:
   * - The test is annotated with enabled = false, so TestNG will not run it at all.
   *
   * When will it PASS/FAIL? Never runs.
   * Where to use: For tests under development or deprecated tests.
   */
  @Test(enabled = false)
  public void testDisabled() {
    // This test will not run.
  }

  // ========== 3. Parameterized test with @Parameters ==========

  /**
   * Demonstrates parameterized test using @Parameters from XML.
   *
   * How it works:
   * - TestNG injects values for param1 and param2 from the XML suite configuration.
   * - The test asserts that both parameters are not null.
   *
   * When will it PASS?
   * - If both parameters are provided and not null.
   *
   * When will it FAIL?
   * - If either parameter is missing or null.
   *
   * Where to use:
   * - For configuration-driven or environment-specific tests.
   *
   * Where NOT to use:
   * - When parameters are not defined in the XML suite.
   *
   * Example usage in testng.xml:
   *   <parameter name="param1" value="air"/>
   *   <parameter name="param2" value="water"/>
   */
  @Test
  @Parameters({"param1", "param2"})
  public void testWithParameters(String param1, String param2) {
    Assert.assertNotNull(param1);
    Assert.assertNotNull(param2);
  }

  // ========== 4. Factory example ==========

  /**
   * Demonstrates use of @Factory for dynamic test creation with real-world example.
   *
   * Real-time scenario: Suppose you want to run all tests in this class for different browsers (e.g., Chrome, Firefox).
   * Instead of duplicating test code, you can use a factory to create test instances for each browser.
   *
   * How it works:
   * - The factory method returns an array of TestNGAnnotationDemo instances, each initialized with a different browser name.
   * - TestNG will run all @Test methods in each instance, so your tests run once per browser.
   *
   * Steps:
   * 1. Add a constructor to TestNGAnnotationDemo that accepts a browser name.
   * 2. The factory method creates instances for each browser.
   * 3. Each test can use the browser field for browser-specific logic.
   *
   * Example output:
   *   Running test on: chrome
   *   Running test on: firefox
   *
   * This pattern is useful for cross-browser, multi-environment, or data-driven test scenarios.
   *
   * Summary Table:
   * -----------------------------------------------------------------------------------------------
   * Use Case                   | @Factory                           | @DataProvider
   * -------------------------- | ---------------------------------- | -----------------------------
   * Multiple test instances    | Yes (different constructors)       | No
   * Multiple test methods      | Yes (all @Test in each instance)   | Yes (same method, diff data)
   * Per-instance state         | Yes (fields set via constructor)   | No (method params only)
   * -----------------------------------------------------------------------------------------------
   *
   * Key Differences between @Factory and @DataProvider:
   * -----------------------------------------------------------------------------------------------
   * | Feature                | @Factory (Class Level)         | @DataProvider (Method Level)      |
   * |------------------------|--------------------------------|-----------------------------------|
   * | Applies to             | Whole test class               | Single test method                |
   * | Creates                | Multiple class instances       | Multiple method invocations       |
   * | Per-instance state     | Yes (via constructor)          | No (method parameters only)       |
   * | Use case               | Different configs/environments | Different input data for a method |
   * -----------------------------------------------------------------------------------------------
   *
   * - Use @Factory when you need different test class instances (with different constructor arguments).
   * - Use @DataProvider when you want to run a test method multiple times with different data.
   *
   * Example:
   *   // Using @Factory for class-level parameterization
   *   @Factory
   *   public Object[] factoryMethod() {
   *     return new Object[]{
   *       new MyTest("chrome"),
   *       new MyTest("firefox")
   *     };
   *   }
   *
   *   // Using @DataProvider for method-level parameterization
   *   @DataProvider(name = "loginData")
   *   public Object[][] dataProviderMethod() {
   *     return new Object[][] { {"user1", "pass1"}, {"user2", "pass2"} };
   *   }
   *
   *   @Test(dataProvider = "loginData")
   *   public void testLogin(String username, String password) {
   *     // test logic
   *   }
   *
   */
  @Factory
  public Object[] factoryMethod() {
    return new Object[]{
      new TestNGAnnotationDemo("chrome"),
      new TestNGAnnotationDemo("firefox"),
      new TestNGAnnotationDemo("edge")
    };
  }

  // Add a field and constructor to support the factory example
  private String browser;

  public TestNGAnnotationDemo() {
    // Default constructor for non-factory usage
  }

  public TestNGAnnotationDemo(String browser) {
    this.browser = browser;
  }

  // Example test using the browser field
  @Test(groups = {"factory-demo"})
  public void testBrowserFactoryExample() {
    if (browser != null) {
      log.info("[Factory] Running test on browser: {}", browser);
      Assert.assertTrue(browser.equalsIgnoreCase("chrome") || browser.equalsIgnoreCase("firefox"),
          "Expected: Browser should be chrome or firefox | Actual: " + browser);
    }
  }
}
