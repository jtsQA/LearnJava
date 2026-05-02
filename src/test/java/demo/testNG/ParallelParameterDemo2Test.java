/*
 * ===================== ParallelParameterDemo2Test.java =====================
 * Demonstrates TestNG parallel execution, group dependencies, XML parameters (with @Optional),
 * skipping, invocationCount, and timeouts.
 * - Focus: How to use invocationCount, timeOut, skipping, and @Optional parameters.
 * - Tips:
 *   - Use @Optional to provide default values for parameters from XML.
 *   - invocationCount runs the test multiple times; timeOut limits each run.
 *   - Use SkipException to programmatically skip tests.
 *   - See testng-demo.xml for how this class is run and grouped.
 *   - Group dependencies: 'initGroup' must run before 'browserGroup'.
 *
 * Where to use:
 *   - When you want to learn or demonstrate advanced TestNG parameterization and parallelism.
 * Where NOT to use:
 *   - For basic parameterized or single-threaded tests. Use ParallelParameterDemo1Test.java instead.
 *
 * Learning direction:
 *   - Practice skipping, invocationCount, and timeouts here.
 *   - Next, see TestNGSimpleListener.java for listener features.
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
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

@Listeners({TestNGSimpleListener.class})
public class ParallelParameterDemo2Test {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ParallelParameterDemo2Test.class);

  /**
   * Simple parameterized test using XML parameters with @Optional.
   *
   * How it works:
   * - TestNG injects values for 'browser' and 'env' from the XML suite configuration.
   * - If a parameter is not set in XML, the @Optional value is used as a default.
   * - The test asserts that both parameters are not empty and prints them.
   *
   * When will it PASS?
   * - If both parameters are provided (from XML or @Optional) and are not empty.
   *
   * When will it FAIL?
   * - If either parameter is empty (""), which should not happen with the provided defaults.
   *
   * Where to use:
   * - For configuration-driven or environment-specific tests where defaults are acceptable.
   *
   * Where NOT to use:
   * - When you require all parameters to be explicitly set in XML.
   *
   * Example usage in testng.xml:
   *   <parameter name="browser" value="firefox"/>
   *   <parameter name="env" value="staging"/>
   */
  @Test
  @Parameters({"browser", "env"})
  public void testWithParams(@Optional("chrome") String browser, @Optional("qa") String env) {
    log.info("[ParallelParameterDemo2] Browser: {}, Env: {}", browser, env);
    Assert.assertFalse(browser.isEmpty(), "Browser should not be empty");
    Assert.assertFalse(env.isEmpty(), "Env should not be empty");
  }

  /**
   * Advanced test demonstrating groups, dependsOnGroups, skipping, invocationCount, and timeOut.
   *
   * How it works:
   * - Runs as part of 'browserGroup' and 'parallel' groups, and depends on 'initGroup'.
   * - Runs twice (invocationCount = 2), each with a time limit of 1500ms (timeOut).
   * - Uses @Optional for default parameter values.
   * - If browser is "skip", throws SkipException to programmatically skip the test.
   * - Asserts that both parameters are non-empty.
   *
   * When will it PASS?
   * - If both parameters are non-empty and the test completes within the timeout.
   *
   * When will it FAIL?
   * - If either parameter is empty.
   * - If the test takes longer than 1500ms.
   * - If browser is "skip", the test will be skipped (not failed).
   *
   * Where to use:
   * - For advanced scenarios requiring group dependencies, repeated execution, and timeouts.
   *
   * Where NOT to use:
   * - For simple, single-run tests or when skipping is not needed.
   *
   * Example:
   *   <parameter name="browser" value="skip"/>  // This will skip the test
   */
  @Test(groups = {"browserGroup", "parallel"}, dependsOnGroups = {"initGroup"}, invocationCount = 2, timeOut = 1500, priority = 1)
  @Parameters({"browser", "env"})
  public void testAdvanced(@Optional("skip") String browser, @Optional("qa") String env) {
    if ("skip".equals(browser)) {
      throw new SkipException("Skipping test for browser: " + browser);
    }
    log.info("[ParallelParameterDemo2] Advanced Browser: {}, Env: {}", browser, env);
    Assert.assertTrue(browser.length() > 0);
    Assert.assertTrue(env.length() > 0);
  }
}

