/*
 * ===================== SeleniumBasicsTest.java =====================
 * START HERE: This class demonstrates Selenium WebDriver basics for beginners.
 * - Focus: WebDriver setup, browser navigation, finding elements, basic actions, teardown.
 * - Tips:
 *   - Always quit the driver in a @AfterMethod or @AfterClass to close the browser (now handled by BaseSeleniumTest).
 *   - Use WebDriverManager to avoid manual driver binary management.
 *   - See SeleniumLocatorsAndWaitsTest.java for element strategies and waits.
 *
 * Recommended reading order:
 *   1. SeleniumBasicsTest.java (this file)
 *   2. SeleniumLocatorsAndWaitsTest.java (locators/waits)
 *   3. SeleniumPOMTest.java (Page Object Model)
 *   4. SeleniumAdvancedActionsTest.java (actions, JS, popups)
 *   5. SeleniumParallelTest.java (parallel/grid)
 *
 * Where to use:
 *   - Use this as your first hands-on with Selenium WebDriver.
 * Where NOT to use:
 *   - For advanced actions, waits, or POM, see the next files in the learning path.
 *
 * Learning direction:
 *   - Understand basic navigation and element interaction here.
 *   - Move to SeleniumLocatorsAndWaitsTest.java next.
 */
package demo.selenium;

import static java.lang.invoke.MethodHandles.lookup;
import static org.slf4j.LoggerFactory.getLogger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.ITestResult;

// Inherit WebDriver setup/teardown from BaseSeleniumTest
public class SeleniumBasicsTest extends BaseSeleniumTest {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(
        SeleniumBasicsTest.class);

    /**
     * Demonstrates basic navigation and element interaction, using all advanced features from BaseSeleniumTest:
     * - ThreadLocal WebDriver for parallelism
     * - Centralized WebDriverWait
     * - Screenshot on failure
     * - Logging
     * - Remote/Grid support (set useRemote=true in BaseSeleniumTest or via subclass)
     * - Extensible hooks for before/after test actions
     */
    @Test
    public void testGoogleSearch() {
        getDriver().get("https://www.google.com");
        WebElement searchBox = getDriver().findElement(By.name("q"));
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.submit();
        // Use centralized wait utility for title
        wait(20).until(d -> d.getTitle().toLowerCase().contains("selenium webdriver"));
        Assert.assertTrue(getDriver().getTitle().toLowerCase().contains("selenium webdriver"));
    }

    // Example: Custom before/after hooks for advanced setup/teardown
    @Override
    protected void beforeTestHook() {
        log.info("[HOOK] Before test logic for {}", this.getClass().getSimpleName());
    }

    @Override
    protected void afterTestHook() {
        log.info("[HOOK] After test logic for {}", this.getClass().getSimpleName());
    }

    // Optionally, you can override tearDown to add more custom logic or reporting
    @Override
    public void tearDown(ITestResult result) throws Exception {
        super.tearDown(result);
        // Custom reporting or cleanup can go here
    }
}
