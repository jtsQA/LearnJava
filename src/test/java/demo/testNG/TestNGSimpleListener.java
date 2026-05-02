/*
 * ===================== TestNGSimpleListener.java =====================
 * Demonstrates a custom TestNG listener.
 * - Focus: How to use ITestListener for logging and reporting.
 * - Tips:
 *   - Use @Listeners annotation in your test class to activate this listener.
 *   - Listener methods are called automatically by TestNG during test execution.
 *   - See the console output for event logs.
 *
 * Where to use:
 *   - When you want to log, report, or take action on test events (start, success, failure, etc.).
 * Where NOT to use:
 *   - For test logic itself; use this only for side effects like logging or reporting.
 *
 * Learning direction:
 *   - Observe the console output to see when each listener method is called.
 *   - Next, try customizing the listener for screenshots or custom reports.
 *
 * Recommended reading order:
 *   1. testng-demo.xml (suite overview)
 *   2. TestNGConfigLifecycleDemo.java (lifecycle/config)
 *   3. TestNGAnnotationDemo.java (annotation features)
 *   4. ParallelParameterDemo1Test.java, ParallelParameterDemo2Test.java (parallel/param/group)
 *   5. TestNGSimpleListener.java (listener demo)
 */

package demo.testNG;

import org.testng.IRetryAnalyzer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ISuiteListener;

/**
 * Simple TestNG listener for logging test events. Implements ITestListener interface.
 */
public class TestNGSimpleListener implements ITestListener, ISuiteListener {
  private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(TestNGSimpleListener.class);

  /**
   * Called when a test starts.
   * <p>
   * This method is automatically called by TestNG before each test method runs. You can use it to
   * perform actions right before a test starts, such as logging, setting up resources, or even
   * skipping the test based on certain conditions.
   * <p>
   * Example usage in this code: - It prints the name of the test that is about to start. - It
   * checks if a system property named "skipTest" is set and matches the test name. - If the
   * condition is true, it throws a SkipException, which tells TestNG to skip this test at runtime.
   * <p>
   * Why use this? - Dynamic test control: You can skip tests based on environment, configuration,
   * or any logic. - Useful for CI/CD pipelines, feature toggles, or conditional test execution.
   * <p>
   * How to trigger skipping: - Run your tests with: mvn test -DskipTest=yourTestMethodName - The
   * test with that name will be skipped, and others will run as usual.
   * <p>
   * Note: Throwing SkipException in this method is a standard way to skip tests dynamically in
   * TestNG.
   */
  @Override
  public void onTestStart(ITestResult result) {
    log.info("[Listener] Test started: {}", result.getName());
    // Example: Integrate with CI/CD tool (e.g., send event to Jenkins/Slack)
    // sendEventToCICD("Test started: " + result.getName());
  }

  /**
   * Called when a test passes.
   */
  @Override
  public void onTestSuccess(ITestResult result) {
    log.info("[Listener] Test passed: {}", result.getName());
    // Example: Custom HTML report entry (pseudo-code)
    // appendToHtmlReport("<tr><td>" + result.getName() + "</td><td>PASSED</td></tr>");
  }

  /**
   * Called when a test fails. Tip: Use this to log or take screenshots on failure.
   */
  @Override
  public void onTestFailure(ITestResult result) {
    log.info("[Listener] Test failed: {}", result.getName());
    // Example: Take screenshot on failure (Selenium WebDriver)
    // Object testInstance = result.getInstance();
    // if (testInstance instanceof WebDriverProvider) {
    //   WebDriver driver = ((WebDriverProvider) testInstance).getDriver();
    //   File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
    //   // Save screenshot to desired location
    //   FileUtils.copyFile(screenshot, new File("outputTests/" + result.getName() + ".png"));
    // }
    // Example: Custom HTML report entry (pseudo-code)
    // appendToHtmlReport("<tr><td>" + result.getName() + "</td><td>FAILED</td></tr>");
  }

  /**
   * Called when a test is skipped.
   */
  @Override
  public void onTestSkipped(ITestResult result) {
    log.info("[Listener] Test skipped: {}", result.getName());
    // Example: Custom HTML report entry (pseudo-code)
    // appendToHtmlReport("<tr><td>" + result.getName() + "</td><td>SKIPPED</td></tr>");
  }

  /**
   * Called when a test fails but is within success percentage.
   */
  @Override
  public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    log.info("[Listener] Test failed but within success percentage: {}", result.getName());
  }

  /**
   * Called before any test method starts.
   */
  @Override
  public void onStart(ITestContext context) {
    log.info("[Listener] Test context started: {}", context.getName());
  }

  /**
   * Called after all test methods have run.
   */
  @Override
  public void onFinish(ITestContext context) {
    log.info("[Listener] Test context finished: {}", context.getName());
  }

  /**
   * Called when a suite starts.
   */
  @Override
  public void onStart(org.testng.ISuite suite) {
    log.info("[Listener] Suite started: {}", suite.getName());
  }

  /**
   * Called when a suite finishes.
   */
  @Override
  public void onFinish(org.testng.ISuite suite) {
    log.info("[Listener] Suite finished: {}", suite.getName());
  }

  /**
   * ===================== RetryAnalyzer Usage Example =====================
   *
   * The RetryAnalyzer class is used to automatically retry failed tests.
   * To use it, annotate your test method with @Test(retryAnalyzer = ...)
   *
   * Example usage in a test class:
   *
   * package demo.testNG;
   *
   * import org.testng.annotations.Test;
   *
   * public class RetryDemoTest {
   *     // This test will be retried up to 2 times if it fails
   *     @Test(retryAnalyzer = TestNGSimpleListener.RetryAnalyzer.class)
   *     public void flakyTest() {
   *         // Simulate a flaky test
   *         if (Math.random() < 0.7) {
   *             throw new RuntimeException("Random failure");
   *         }
   *     }
   * }
   *
   * You can use RetryAnalyzer for any test that is unstable or flaky, such as UI tests or tests
   * that depend on external systems. Attach it to individual @Test methods or all tests in a class.
   *
   * When to use:
   * - For tests that may fail due to temporary issues (network, timing, etc.)
   * - To reduce false negatives in CI/CD pipelines
   *
   * Where to use:
   * - On specific test methods (recommended)
   * - On all tests in a class (by annotating each @Test)
   *
   * Note: Do not use RetryAnalyzer to mask real bugs. Use it only for known flaky scenarios.
   */
  // --- Sample: Dynamic test configuration (Retry Analyzer) ---
  // Implement a RetryAnalyzer to retry failed tests automatically
  public static class RetryAnalyzer implements IRetryAnalyzer {
    private int retryCount = 0;
    private static final int maxRetryCount = 2; // Retry up to 2 times

    @Override
    public boolean retry(ITestResult result) {
      if (retryCount < maxRetryCount) {
        retryCount++;
        log.info("[Listener] Retrying test: {} ({} of {})", result.getName(), retryCount, maxRetryCount);
        return true;
      }
      return false;
    }
  }
  // To use: @Test(retryAnalyzer = TestNGSimpleListener.RetryAnalyzer.class)

  // --- Sample: Custom HTML report (pseudo-code) ---
  // private void appendToHtmlReport(String row) {
  //   // Open HTML file in append mode and write the row
  // }

  // --- Sample: Integrate with CI/CD tool (pseudo-code) ---
  // private void sendEventToCICD(String message) {
  //   // Send HTTP request or trigger webhook to CI/CD tool
  // }
}
