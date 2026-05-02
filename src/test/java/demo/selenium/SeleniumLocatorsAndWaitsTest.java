/*
 * ===================== SeleniumLocatorsAndWaitsTest.java =====================
 * Demonstrates Selenium locators and waits for beginners.
 *
 * Focus:
 * - Finding elements using different strategies and using implicit, explicit, and fluent waits.
 *
 * Tips:
 * - Use explicit waits (WebDriverWait) for dynamic content.
 * - Use By.id, By.name, By.className, By.cssSelector, By.xpath, etc. for locating elements.
 * - See SeleniumPOMTest.java for structuring tests with Page Object Model.
 *
 * Where to use:
 * - When you need to learn or demonstrate element location and synchronization.
 * Where NOT to use:
 * - For basic navigation, see SeleniumBasicsTest.java.
 * - For advanced actions or POM, see later files.
 *
 * Example scenarios:
 * - Searching for elements on a page with different locator strategies.
 * - Waiting for dynamic content to appear before interacting.
 */
package demo.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

// Inherit WebDriver setup/teardown from BaseSeleniumTest
public class SeleniumLocatorsAndWaitsTest extends BaseSeleniumTest {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(SeleniumLocatorsAndWaitsTest.class);

  /**
   * Demonstrates different locator strategies and implicit wait.
   *
   * How it works:
   * - Sets an implicit wait for element location.
   * - Navigates to Wikipedia and finds the search input by ID.
   * - Searches for "Selenium" and verifies the title.
   *
   * When will it PASS?
   * - If the search input is found and the title contains "Selenium" after search.
   *
   * When will it FAIL?
   * - If the element is not found within the wait duration, or the title check fails.
   *
   * Where to use:
   * - For simple element location and synchronization.
   *
   * Best practices:
   * - Use implicit waits sparingly; prefer explicit waits for dynamic content.
   * - Clean up by closing the browser if needed.
   *
   * Example scenarios:
   * - Searching for elements on a page with different locator strategies.
   * - Waiting for dynamic content to appear before interacting.
   */
  @Test
  public void testLocatorsAndImplicitWait() {
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://www.wikipedia.org/");
    WebElement searchInput = driver.findElement(By.id("searchInput"));
    searchInput.sendKeys("Selenium");
    searchInput.submit();
    Assert.assertTrue(driver.getTitle().contains("Selenium"));


  }

  /**
   * Demonstrates explicit wait for a dynamic element.
   *
   * How it works:
   * - Navigates to Wikipedia and waits explicitly for the search input to be visible.
   * - Searches for "WebDriver" and verifies the title.
   *
   * When will it PASS?
   * - If the search input becomes visible and the title contains "WebDriver" after search.
   *
   * When will it FAIL?
   * - If the element is not found within the wait duration, or the title check fails.
   *
   * Where to use:
   * - For dynamic content that may load asynchronously.
   *
   * Best practices:
   * - Use explicit waits for elements that appear after AJAX or JavaScript events.
   * - Clean up by closing the browser if needed.
   *
   * Example scenarios:
   * - Waiting for search results or dynamic content to appear before interacting.
   */
  @Test
  public void testExplicitWait() {
    driver.get("https://www.wikipedia.org/");
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement searchInput = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.id("searchInput")));
    searchInput.sendKeys("WebDriver");
    searchInput.submit();
    Assert.assertTrue(driver.getTitle().contains("WebDriver"));
  }
}
