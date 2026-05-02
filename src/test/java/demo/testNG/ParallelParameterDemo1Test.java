/*
 * ===================== ParallelParameterDemo1Test.java =====================
 * Demonstrates TestNG parallel execution, group dependencies, XML parameters,
 * parallel DataProvider, and SoftAssert usage.
 * - Focus: How to use DataProviders for parallel tests, group dependencies, and parameterization.
 * - Tips:
 *   - Use @DataProvider(parallel = true) for parallel data-driven tests.
 *   - Do not mix @Parameters and @DataProvider in the same test method.
 *   - Use SoftAssert to collect multiple assertion failures in a single test.
 *   - See testng-demo.xml for how this class is run and grouped.
 *   - Group dependencies: 'initGroup' must run before 'browserGroup'.
 *   - ASCII diagram:
 *         [initGroup]
 *             |
 *         [browserGroup] (dependsOnGroups)
 *
 * Where to use:
 *   - When you want to learn or demonstrate TestNG's parallel and parameterized test features.
 * Where NOT to use:
 *   - For simple, single-threaded tests. Use TestNGAnnotationDemo.java instead.
 *
 * Learning direction:
 *   - Practice parallel DataProviders and group dependencies here.
 *   - Next, see ParallelParameterDemo2Test.java for skipping, invocationCount, and timeouts.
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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/**
 * Demonstrates parallel execution, group dependencies, XML parameters, parallel DataProvider, and
 * SoftAssert.
 */
@Listeners({TestNGSimpleListener.class})
public class ParallelParameterDemo1Test {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ParallelParameterDemo1Test.class);

  /**
   * Simple parameterized test using XML parameters.
   *
   * How it works:
   * - TestNG injects values for 'browser' and 'env' from the XML suite configuration.
   * - The test asserts that both parameters are not null and prints them.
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
   *   <parameter name="browser" value="chrome"/>
   *   <parameter name="env" value="qa"/>
   */
  @Test
  @Parameters({"browser", "env"})
  public void testWithParams(String browser, String env) {
    log.info("[ParallelParameterDemo1] Browser: {}, Env: {}", browser, env);
    Assert.assertNotNull(browser, "Browser parameter should not be null");
    Assert.assertNotNull(env, "Env parameter should not be null");
  }

  /**
   * Parallel data-driven test using DataProvider.
   *
   * How it works:
   * - The DataProvider supplies multiple (browser, env) pairs.
   * - The test runs in parallel for each data set (see parallel = true).
   * - Uses SoftAssert to collect all assertion failures before reporting.
   *
   * When will it PASS?
   * - If all data sets have non-null browser and env values.
   *
   * When will it FAIL?
   * - If any data set has a null value for browser or env.
   *
   * Where to use:
   * - For parallel, data-driven testing of multiple environments or configurations.
   *
   * Where NOT to use:
   * - For single-threaded or sequential tests (omit parallel = true).
   *
   * Example:
   *   DataProvider returns: {"chrome", "qa"}, {"firefox", "prod"}
   *   Test runs twice in parallel, once for each pair.
   */
  @Test(dataProvider = "browserProvider", groups = {"browserGroup", "parallel"}, dependsOnGroups = {"initGroup"})
  public void testWithDataProvider(String browser, String env) {
    SoftAssert softAssert = new SoftAssert();
    log.info("[ParallelParameterDemo1] DataProvider Browser: {}, Env: {}", browser, env);
    softAssert.assertNotNull(browser, "Browser should not be null! ");
    softAssert.assertNotNull(env, "Env should not be null! ");
    softAssert.assertAll();
  }

  /**
   * DataProvider for parallel execution.
   *
   * How it works:
   * - Supplies multiple (browser, env) pairs to the test method.
   * - parallel = true allows TestNG to run tests for each data set concurrently.
   *
   * When to use:
   * - For load, concurrency, or cross-environment testing.
   *
   * Example output:
   *   [ParallelParameterDemo1] DataProvider Browser: chrome, Env: stg
   *   [ParallelParameterDemo1] DataProvider Browser: null, Env: qa
   *   [ParallelParameterDemo1] DataProvider Browser: firefox, Env: prod
   */
  @DataProvider(name = "browserProvider", parallel = true)
//  @DataProvider(name = "browserProvider", parallel = false)
  public Object[][] browserProvider() {
//    return new Object[][]{{"skip", "dev"},{"chrome", "stg"}, {null, "qa"}, {"firefox", "prod"}};
    return new Object[][]{{"skip", "dev"}, {"chrome", "stg"}, {"firefox", "prod"}};
//    return new Object[][]{{"chrome", "stg"}, {null, "qa"}, {"firefox", "prod"}};
  }

  /**
   * Initialization test for group dependency demo.
   *
   * Real-world example:
   * Suppose you want to verify which environment (QA, PROD, STAGING) your tests are running in before executing browser tests.
   * You can group all such environment verification methods under 'initGroup'.
   * Any test that depends on 'initGroup' will only run after all 'initGroup' tests have completed successfully.
   *
   * Example:
   *   - This method checks and prints the current environment (e.g., from a system property or config).
   *   - All browser tests (browserGroup) will wait for this verification to finish.
   *
   * Usage:
   *   @Test(groups = {"initGroup"})
   *   public void verifyEnvironment() {
   *     // verification logic here
   *   }
   *
   *   @Test(dependsOnGroups = {"initGroup"})
   *   public void browserTest() {
   *     // will only run after all 'initGroup' tests
   *   }
   */
  @Test(groups = {"initGroup"})
  public void verifyEnvironment() {
    String env = System.getProperty("env", "qa");
    log.info("[initGroup] Verifying environment: {}", env);
    // Example check: fail if environment is not supported
    Assert.assertTrue(env.equalsIgnoreCase("qa") || env.equalsIgnoreCase("prod") || env.equalsIgnoreCase("staging"),
        "Unsupported environment: " + env);
  }
}

