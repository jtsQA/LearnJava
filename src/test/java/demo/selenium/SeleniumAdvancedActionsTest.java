/*
 * ===================== SeleniumAdvancedActionsTest.java =====================
 * Demonstrates advanced Selenium actions and interactions.
 *
 * Focus:
 * - User interactions (mouse, keyboard), JavaScript execution, popups, frames, windows, alerts.
 *
 * Tips:
 * - Use Actions class for drag-and-drop, hover, right-click, etc.
 * - Use JavascriptExecutor for custom JS or scrolling.
 * - Use driver.switchTo() for frames, windows, and alerts.
 * - See SeleniumParallelTest.java for parallel/grid execution.
 *
 * Where to use:
 * - When you need to automate complex user interactions or browser events.
 * Where NOT to use:
 * - For basic navigation or simple element location, see earlier files.
 *
 * Example scenarios:
 * - Testing context menus, drag-and-drop, or keyboard shortcuts.
 * - Executing custom JavaScript for scrolling or popups.
 * - Handling advanced browser events.
 */
package demo.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

// Inherit WebDriver setup/teardown from BaseSeleniumTest
public class SeleniumAdvancedActionsTest extends BaseSeleniumTest {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(SeleniumAdvancedActionsTest.class);

  /**
   * Demonstrates mouse hover and right-click using Actions.
   *
   * How it works:
   * - Navigates to a demo context menu page.
   * - Locates the button and performs a right-click (context click) using Actions.
   * - Verifies the context menu is displayed.
   *
   * When will it PASS?
   * - If the context menu appears after the right-click.
   *
   * When will it FAIL?
   * - If the element is not found, the action fails, or the menu does not appear.
   *
   * Where to use:
   * - For automating advanced mouse interactions (hover, right-click, drag-and-drop).
   *
   * Best practices:
   * - Use Actions for complex user gestures.
   * - Add waits if the UI is dynamic.
   * - Clean up by closing the browser if needed.
   *
   * Example scenarios:
   * - Testing context menus, drag-and-drop, or keyboard shortcuts.
   */
  @Test
  public void testMouseActions() {
    driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
    WebElement button = driver.findElement(By.cssSelector(".context-menu-one"));
    Actions actions = new Actions(driver);
    actions.contextClick(button).perform();
    WebElement contextMenu = driver.findElement(By.cssSelector(".context-menu-list"));
    Assert.assertTrue(contextMenu.isDisplayed());
  }

  /**
   * Demonstrates explicit wait and JavaScript execution.
   *
   * How it works:
   * - Navigates to Google, waits for the search box to be visible.
   * - Executes a JavaScript alert using JavascriptExecutor.
   * - Accepts the alert and verifies the page title.
   *
   * When will it PASS?
   * - If the alert appears and is accepted, and the title contains "Google".
   *
   * When will it FAIL?
   * - If the element is not found, the alert does not appear, or the title check fails.
   *
   * Where to use:
   * - For custom JS execution, popups, or advanced waits.
   *
   * Best practices:
   * - Use explicit waits for dynamic elements.
   * - Use JavascriptExecutor for actions not possible via WebDriver API.
   * - Clean up by closing the browser if needed.
   *
   * Example scenarios:
   * - Executing custom JavaScript for scrolling or popups.
   */
  @Test
  public void testJavaScriptExecution() {
    driver.get("https://www.google.com");
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("alert('JS executed!')");
    driver.switchTo().alert().accept();
    Assert.assertTrue(driver.getTitle().contains("Google"));
  }
}
