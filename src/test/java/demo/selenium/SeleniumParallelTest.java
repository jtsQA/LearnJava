/*
 * ===================== SeleniumParallelTest.java =====================
 * Demonstrates parallel execution of Selenium tests.
 * - Focus: Running tests in parallel using TestNG and Selenium Grid (or local threads).
 * - Tips:
 *   - Use TestNG's parallel="tests" or parallel="methods" in XML for parallelism.
 *   - For Selenium Grid, set RemoteWebDriver and provide hub URL and desired capabilities.
 *   - See testng-selenium.xml for suite-level parallel configuration.
 *
 * Where to use:
 *   - When you want to speed up test execution or validate thread safety.
 * Where NOT to use:
 *   - For single-threaded, simple tests. Use earlier files for basics.
 *
 * Learning direction:
 *   - Learn how to use TestNG's DataProvider and parallel execution.
 *   - See testng-selenium.xml for configuration examples.
 */
package demo.selenium;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

// Inherit WebDriver setup/teardown from BaseSeleniumTest
public class SeleniumParallelTest extends BaseSeleniumTest {

  /**
   * Demonstrates running the same test in parallel with different data. Try adding more URLs or
   * using Selenium Grid for remote execution.
   */
  @Test(dataProvider = "urlsProvider")
  public void testParallelExecution(String url) {
    driver.get(url);
    Assert.assertFalse(driver.getTitle().isEmpty());
  }

  @DataProvider(name = "urlsProvider", parallel = true)
  public Object[][] urlsProvider() {
    return new Object[][]{{"https://www.selenium.dev/"}, {"https://www.wikipedia.org/"},};
  }
}
