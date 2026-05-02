package demo.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
//@formatter:off
/**
 * Selenium Exception Handling Reference
 * <p>
 * This class demonstrates all major Selenium exceptions with code examples and detailed explanations.
 * For each exception:
 * - The scenario in which it occurs (how, when, where)
 * - How to avoid, bypass, or catch it
 * - Best practices for robust automation
 * <p>
 * See: <a href="https://www.selenium.dev/documentation/webdriver/exceptions/">...</a>
 */
//@formatter:on

public class SeleniumExceptionsDemo {

  private WebDriver driver;

  @BeforeClass
  public void setUp() {
    driver = new ChromeDriver();
    // Set up WebDriver options, timeouts, and maximize window
//    ChromeOptions options = new ChromeOptions();
//    options.addArguments("headless"); // Optional: run in headless mode
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    driver.manage().window().maximize();
    driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
  }

  @Test
  public void demoExceptions() {
    // 1. NoSuchElementException
    // How: Trying to locate an element that does not exist in the DOM
    // When: Locator is wrong, element is missing, or page hasn't loaded
    // Where: driver.findElement(By.id("non-existent"));
    try {
      driver.findElement(By.id("non-existent"));
    } catch (NoSuchElementException e) {
      System.out.println(
          "NoSuchElementException: Element not found. Check locator or wait for page load.");
    }
    // Avoid: Use waits, check locator, or use findElements (returns empty list)

    // 2. TimeoutException
    // How: Waiting for a condition that never occurs within the timeout
    // When: Using WebDriverWait or implicit wait
    // Where: new WebDriverWait(driver, Duration.ofSeconds(1)).until(ExpectedConditions.visibilityOfElementLocated(By.id("never-appears")));
    try {
      new org.openqa.selenium.support.ui.WebDriverWait(driver, Duration.ofSeconds(1)).until(
          org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
              By.id("never-appears")));
    } catch (TimeoutException e) {
      System.out.println(
          "TimeoutException: Waited too long for element. Check condition or increase timeout.");
    }
    // Avoid: Use correct waits, check for AJAX/dynamic content

    // 3. ElementNotInteractableException
    // How: Trying to interact with an element that is present but not interactable (hidden, disabled, off-screen)
    // When: Element is not visible or enabled
    // Where: driver.findElement(By.id("my-text-id")).click(); // if input is hidden/disabled
    try {
      WebElement hidden = driver.findElement(By.id("my-text-id"));
      hidden.click(); // This input is visible, but if hidden/disabled, exception occurs
    } catch (ElementNotInteractableException e) {
      System.out.println(
          "ElementNotInteractableException: Element not interactable. Wait for visibility or check state.");
    }
    // Avoid: Wait for visibility, check element state

    // 4. StaleElementReferenceException
    // How: Element is no longer attached to the DOM (page refreshed, DOM updated)
    // When: After navigation, AJAX, or DOM manipulation
    // Where: WebElement el = driver.findElement(...); // then page changes
    try {
      WebElement el = driver.findElement(By.id("my-text-id"));
      driver.navigate().refresh();
      el.sendKeys("test"); // el is now stale
    } catch (StaleElementReferenceException e) {
      System.out.println(
          "StaleElementReferenceException: Element is stale. Re-locate after DOM changes.");
    }
    // Avoid: Always re-locate elements after page/DOM changes

    // 5. NoAlertPresentException
    // How: Trying to switch to an alert when none is present
    // When: driver.switchTo().alert() with no alert
    try {
      driver.switchTo().alert();
    } catch (NoAlertPresentException e) {
      System.out.println("NoAlertPresentException: No alert present. Check if alert is expected.");
    }
    // Avoid: Check for alert presence before switching

    // 6. InvalidSelectorException
    // How: Using an invalid XPath or CSS selector
    // When: Syntax error in selector
    try {
      driver.findElement(By.xpath("//input[@id='my-text-id'")); // missing closing ]
    } catch (InvalidSelectorException e) {
      System.out.println(
          "InvalidSelectorException: Invalid selector syntax. Check your XPath/CSS.");
    }
    // Avoid: Validate selectors before use

    // 7. ElementClickInterceptedException
    // How: Element is covered by another element (e.g., modal, overlay)
    // When: Trying to click a button/input that is not clickable
    try {
      // Simulate by overlaying a div (not possible here, but common in real apps)
      WebElement btn = driver.findElement(By.id("my-submit"));
      btn.click();
    } catch (ElementClickInterceptedException e) {
      System.out.println(
          "ElementClickInterceptedException: Element is covered. Wait or close overlays.");
    }
    // Avoid: Wait for overlays to disappear, scroll into view

    // 8. WebDriverException
    // How: Generic error (driver crash, session lost, browser closed)
    // When: Driver not started, browser closed, or unknown error
    try {
      driver.quit();
      driver.getTitle();
    } catch (WebDriverException e) {
      System.out.println("WebDriverException: Driver/browser not available. Check driver state.");
    }
    // Avoid: Check driver state, handle exceptions globally

    // 9. MoveTargetOutOfBoundsException
    // How: Trying to move the mouse to an element outside the viewport or not rendered
    // When: Using Actions.moveToElement() on an off-screen or hidden element
    try {
      // Example: (not reproducible on this static page, but common in real apps)
      // new Actions(driver).moveToElement(driver.findElement(By.id("offscreen"))).perform();
    } catch (org.openqa.selenium.interactions.MoveTargetOutOfBoundsException e) {
      System.out.println(
          "MoveTargetOutOfBoundsException: Element is out of view. Scroll or check visibility.");
    }
    // Avoid: Scroll element into view, check coordinates

    // 10. JavascriptException
    // How: Executing invalid JavaScript via JavascriptExecutor
    // When: Syntax error or runtime error in JS
    try {
      ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("return foo.bar();");
    } catch (org.openqa.selenium.JavascriptException e) {
      System.out.println("JavascriptException: JS error. Check your script syntax and context.");
    }
    // Avoid: Validate JS before execution

    // 11. SessionNotCreatedException
    // How: WebDriver cannot start a new browser session (driver mismatch, browser not installed)
    // When: Instantiating WebDriver with wrong version
    try {
      // Example: (not reproducible here, but common if driver/browser mismatch)
      // new ChromeDriver(new ChromeOptions().setBinary("/wrong/path"));
    } catch (org.openqa.selenium.SessionNotCreatedException e) {
      System.out.println("SessionNotCreatedException: Driver/browser mismatch. Check versions.");
    }
    // Avoid: Use WebDriverManager or match driver/browser versions

    // 12. UnhandledAlertException
    // How: An alert is present and not handled before next command
    // When: Alert pops up and you try to interact with the page
    try {
      // Example: (not reproducible here, but common in apps with JS alerts)
      // driver.findElement(By.id("my-text-id")).click();
    } catch (org.openqa.selenium.UnhandledAlertException e) {
      System.out.println("UnhandledAlertException: Handle alert before interacting with page.");
    }
    // Avoid: Always handle alerts before next action

    // 13. InvalidArgumentException
    // How: Passing invalid arguments to WebDriver methods (e.g., null, wrong type)
    // When: driver.findElement((By) null);
    try {
      // driver.findElement((By) null);
    } catch (org.openqa.selenium.InvalidArgumentException e) {
      System.out.println(
          "InvalidArgumentException: Invalid argument passed. Check your method parameters.");
    }
    // Avoid: Validate arguments before use

    // 14. Advanced: Custom Exception Handling Pattern
    // Pattern: Centralized exception handling for all Selenium actions
    try {
      safeClick(By.id("my-submit"));
    } catch (Exception e) {
      System.out.println(
          "Custom handler: " + e.getClass().getSimpleName() + " - " + e.getMessage());
    }
    // Use: Wrap all actions in safe* methods to catch/log exceptions centrally
    // When to use: For large test suites, CI/CD, or robust frameworks
    // When not to use: For simple scripts or one-off tests

    // 15. Retry Logic Pattern
    // Pattern: Retry an action a fixed number of times before failing
    int retries = 3;
    boolean success = false;
    for (int i = 0; i < retries; i++) {
      try {
        driver.findElement(By.id("my-text-id")).sendKeys("retry test");
        success = true;
        break;
      } catch (NoSuchElementException | StaleElementReferenceException e) {
        System.out.println("Retry " + (i + 1) + ": " + e.getClass().getSimpleName());
        try {
          Thread.sleep(500);
        } catch (InterruptedException ignored) {
        }
      }
    }
    if (!success) {
      System.out.println("Retry logic failed after " + retries + " attempts.");
    }
    // Use: For flaky elements, AJAX, or slow-loading pages
    // When not to use: If failure should be immediate or for critical actions

    // 16. Custom Exception Wrapper Pattern
    // Pattern: Wrap Selenium exceptions in your own domain-specific exception
    try {
      safeSendKeys(By.id("my-text-id"), "custom wrapper");
    } catch (AutomationException e) {
      System.out.println("Custom wrapper: " + e.getMessage());
    }
    // Use: For abstraction, reporting, or custom error handling in frameworks

    // 17. Logging Framework Integration (using java.util.logging for demo)
    java.util.logging.Logger logger = java.util.logging.Logger.getLogger("SeleniumLogger");
    try {
      driver.findElement(By.id("non-existent-logging"));
    } catch (NoSuchElementException e) {
      logger.warning("[LOG] NoSuchElementException: " + e.getMessage());
    }
    // Use: For real projects, prefer SLF4J, Log4j, or similar frameworks
  }

  /**
   * Example of a safe click utility method for robust exception handling
   */
  public void safeClick(By locator) {
    try {
      WebElement el = driver.findElement(locator);
      el.click();
    } catch (NoSuchElementException e) {
      System.out.println("safeClick: Element not found: " + locator);
    } catch (ElementClickInterceptedException e) {
      System.out.println("safeClick: Element not clickable: " + locator);
    } catch (StaleElementReferenceException e) {
      System.out.println("safeClick: Element is stale: " + locator);
    } catch (Exception e) {
      System.out.println("safeClick: Unexpected error: " + e.getMessage());
    }
  }

  /**
   * Example of a safe sendKeys utility method with custom exception wrapper
   */
  public void safeSendKeys(By locator, String value) throws AutomationException {
    try {
      WebElement el = driver.findElement(locator);
      el.sendKeys(value);
    } catch (NoSuchElementException | ElementNotInteractableException e) {
      throw new AutomationException("Failed to send keys to " + locator + ": " + e.getMessage(), e);
    }
  }

  /**
   * Custom exception for automation abstraction
   */
  public static class AutomationException extends Exception {

    public AutomationException(String message, Throwable cause) {
      super(message, cause);
    }
  }

  @AfterClass
  public void tearDown() {
    if (driver != null) {
      try {
        driver.quit();
      } catch (Exception ignored) {
      }
    }
  }
}
