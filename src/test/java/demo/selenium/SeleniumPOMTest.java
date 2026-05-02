/*
 * ===================== SeleniumPOMTest.java =====================
 * Demonstrates the Page Object Model (POM) pattern in Selenium.
 *
 * What is POM?
 *   - A design pattern that creates an object repository for web UI elements.
 *   - Each page of the application is represented by a separate class (Page Object).
 *   - All locators and actions for a page are encapsulated in its Page Object class.
 *
 * Why use POM?
 *   - Improves test maintainability and readability.
 *   - Reduces code duplication.
 *   - Makes tests more robust to UI changes (update locator in one place).
 *
 * Best Practices:
 *   - Keep page classes focused on UI actions and elements only.
 *   - Avoid assertions in page classes; keep them in test classes.
 *   - Use meaningful method names for actions (e.g., login(), searchFor()).
 *   - Store page objects in their own files for large projects.
 *
 * Example below shows a simple Google search using POM.
 */
package demo.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

// Inherit WebDriver setup/teardown from BaseSeleniumTest
public class SeleniumPOMTest extends BaseSeleniumTest {

  /**
   * Demonstrates the Page Object Model with a simple Google search. Try extracting more actions or
   * elements into the page class.
   */
  @Test
  public void testGoogleSearchWithPOM() {
    GoogleHomePage homePage = new GoogleHomePage(driver);
    homePage.goTo();
    homePage.searchFor("Selenium POM");
    Assert.assertTrue(driver.getTitle().contains("Selenium POM"));
  }

  /**
   * Example inner class for Google home page (for demo purposes). In real projects, put page
   * objects in their own files.
   */
  static class GoogleHomePage {

    private final WebDriver driver;
    private final By searchBox = By.name("q");

    GoogleHomePage(WebDriver driver) {
      this.driver = driver;
    }

    void goTo() {
      driver.get("https://www.google.com");
    }

    void searchFor(String query) {
      driver.findElement(searchBox).sendKeys(query);
      driver.findElement(searchBox).submit();
    }
  }
}
