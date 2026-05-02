/*
 * ===================== TestNGConfigLifecycleDemo.java =====================
 * Demonstrates all TestNG lifecycle/configuration annotations.
 *
 * Quick Reference Table:
 * | Annotation      | Scope         | When Called                        | Typical Use Case                |
 * |-----------------|---------------|------------------------------------|---------------------------------|
 * | @BeforeSuite    | Suite-wide    | Once before all tests in suite     | Global setup (DB, reports)      |
 * | @AfterSuite     | Suite-wide    | Once after all tests in suite      | Global cleanup                  |
 * | @BeforeTest     | <test> block  | Before each <test> in XML          | Per-test setup                  |
 * | @AfterTest      | <test> block  | After each <test> in XML           | Per-test cleanup                |
 * | @BeforeClass    | Class         | Before first method in class       | Per-class setup                 |
 * | @AfterClass     | Class         | After last method in class         | Per-class cleanup               |
 * | @BeforeMethod   | Method        | Before each @Test method           | Per-test-method setup           |
 * | @AfterMethod    | Method        | After each @Test method            | Per-test-method cleanup         |
 *
 * Tips:
 * - Use @BeforeSuite/@AfterSuite for global setup/teardown (e.g., DB connection, report init).
 * - Use @BeforeTest/@AfterTest for per-<test> setup/teardown (see testng-demo.xml <test> blocks).
 * - Use @BeforeClass/@AfterClass for per-class setup/teardown.
 * - Use @BeforeMethod/@AfterMethod for per-test-method setup/teardown.
 * - See the console output for the order of execution.
 *
 * Where to use:
 *   - When you want to understand or demonstrate the TestNG lifecycle and configuration hooks.
 * Where NOT to use:
 *   - For test logic or parameterization, see the other demo files.
 *
 * Learning direction:
 *   - Observe the printed output to understand the order of lifecycle events.
 *   - Next, see TestNGAnnotationDemo.java for annotation features.
 *
 * Recommended reading order:
 *   1. testng-demo.xml (suite overview)
 *   2. TestNGConfigLifecycleDemo.java (lifecycle/config)
 *   3. TestNGAnnotationDemo.java (annotation features)
 *   4. ParallelParameterDemo1Test.java, ParallelParameterDemo2Test.java (parallel/param/group)
 *   5. TestNGSimpleListener.java (listener demo)
 */

package demo.testNG;

import org.testng.annotations.*;

/**
 * Demonstrates all TestNG lifecycle/configuration annotations with clear output.
 */
public class TestNGConfigLifecycleDemo {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(TestNGConfigLifecycleDemo.class);

  /**
   * Called once before the entire suite runs (before any tests in any class).
   *
   * Typical use cases:
   * - Global setup: database connections, report initialization, environment setup.
   *
   * Where to use:
   * - When you need to prepare resources shared across all tests.
   *
   * Where NOT to use:
   * - For per-class or per-method setup (use @BeforeClass/@BeforeMethod instead).
   *
   * Example: Open a DB connection pool for all tests.
   */
  @BeforeSuite
  public void beforeSuite() {
    log.info("[ConfigLifecycleDemo] BeforeSuite");
  }

  /**
   * Called once after the entire suite finishes (after all tests in all classes).
   *
   * Typical use cases:
   * - Global cleanup: closing DB connections, finalizing reports, releasing global resources.
   *
   * Where to use:
   * - When you need to clean up resources shared across all tests.
   *
   * Example: Close a DB connection pool.
   */
  @AfterSuite
  public void afterSuite() {
    log.info("[ConfigLifecycleDemo] AfterSuite");
  }

  /**
   * Called before any <test> block in the suite (see testng.xml <test> tags).
   *
   * Typical use cases:
   * - Per-<test> setup: initializing test-specific data, setting up test-scoped resources.
   *
   * Where to use:
   * - When you want to prepare resources for a specific <test> block.
   *
   * Example: Set up test data for a group of related tests.
   */
  @BeforeTest
  public void beforeTest() {
    log.info("[ConfigLifecycleDemo] BeforeTest");
  }

  /**
   * Called after any <test> block in the suite.
   *
   * Typical use cases:
   * - Per-<test> cleanup: releasing test-specific resources, cleaning up test data.
   *
   * Example: Clean up test data for a group of related tests.
   */
  @AfterTest
  public void afterTest() {
    log.info("[ConfigLifecycleDemo] AfterTest");
  }

  /**
   * Called before the first @Test method in the current class.
   *
   * Typical use cases:
   * - Per-class setup: initializing class-level resources, test data, or state.
   *
   * Where to use:
   * - When you want to share setup across all test methods in a class.
   *
   * Example: Open a browser or initialize a mock server for all tests in this class.
   */
  @BeforeClass
  public void beforeClass() {
    log.info("[ConfigLifecycleDemo] BeforeClass");
  }

  /**
   * Called after all @Test methods in the current class have run.
   *
   * Typical use cases:
   * - Per-class cleanup: closing class-level resources, cleaning up state.
   *
   * Example: Close a browser or stop a mock server for all tests in this class.
   */
  @AfterClass
  public void afterClass() {
    log.info("[ConfigLifecycleDemo] AfterClass");
  }

  /**
   * Called before each @Test method in the current class.
   *
   * Typical use cases:
   * - Per-method setup: resetting state, preparing test data, logging.
   *
   * Where to use:
   * - When you need a clean state for each test method.
   *
   * Example: Reset a database row or clear a cache before each test.
   */
  @BeforeMethod
  public void beforeMethod() {
    log.info("[ConfigLifecycleDemo] BeforeMethod");
  }

  /**
   * Called after each @Test method in the current class.
   *
   * Typical use cases:
   * - Per-method cleanup: cleaning up state, logging, or releasing resources.
   *
   * Example: Roll back a transaction or clear a temp file after each test.
   */
  @AfterMethod
  public void afterMethod() {
    log.info("[ConfigLifecycleDemo] AfterMethod");
  }

  /**
   * Example test method to show lifecycle hooks in action.
   *
   * How it works:
   * - This method will be surrounded by all the lifecycle hooks above.
   * - Observe the console output to see the order of execution.
   */
  @Test
  public void demoTest() {
    log.info("[ConfigLifecycleDemo] Test method running");
  }
}

