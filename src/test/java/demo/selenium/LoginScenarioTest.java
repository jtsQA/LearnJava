/*
 * ===================== LoginScenarioTest.java =====================
 * REAL-WORLD SCENARIO: Demonstrates a login flow using Selenium, POM, and TestNG DataProvider.
 * - Focus: Page Object Model, Data-driven testing, assertions for login success/failure.
 * - Tips:
 *   - Use DataProvider for multiple credential sets.
 *   - Use assertions to check for login success/failure messages.
 *   - Adapt the URLs and locators to your real application.
 *
 * Recommended reading order:
 *   1. SeleniumBasicsTest.java (WebDriver basics)
 *   2. SeleniumPOMTest.java (Page Object Model)
 *   3. LoginScenarioTest.java (this file)
 */
package demo.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({ExtentReportListener.class})
public class LoginScenarioTest {

  private WebDriver driver;

  @BeforeMethod
  public void setUp() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
  }

  /**
   * Data-driven login test using POM and DataProvider. Demonstrates ExtentReports logging for each
   * step.
   */
  @Test(dataProvider = "credentialsProvider")
  public void testLogin(String username, String password, boolean shouldSucceed) {
    ExtentReportListener.getTest().info("Navigating to login page");
    LoginPage loginPage = new LoginPage(driver);
    loginPage.goTo();
    ExtentReportListener.getTest().info("Attempting login for user: " + username);
    loginPage.login(username, password);
    if (shouldSucceed) {
      ExtentReportListener.getTest().info("Checking for login success");
      Assert.assertTrue(loginPage.isLoginSuccess(), "Login should succeed for: " + username);
    } else {
      ExtentReportListener.getTest().info("Checking for login failure");
      Assert.assertTrue(loginPage.isLoginFailure(), "Login should fail for: " + username);
    }
  }

  @DataProvider(name = "credentialsProvider")
  public Object[][] credentialsProvider() {
    return new Object[][]{{"tomsmith", "SuperSecretPassword!", true}, // valid
        {"tomsmith", "wrongpassword", false},      // invalid
        {"invaliduser", "SuperSecretPassword!", false} // invalid
    };
  }

  @AfterMethod
  public void tearDown() {
    if (driver != null) {
      driver.quit();
    }
  }

  /**
   * Example Page Object for a login page (using the-internet.herokuapp.com login form).
   */
  static class LoginPage {

    private final WebDriver driver;
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By successMsg = By.cssSelector(".flash.success");
    private final By errorMsg = By.cssSelector(".flash.error");

    LoginPage(WebDriver driver) {
      this.driver = driver;
    }

    void goTo() {
      driver.get("https://the-internet.herokuapp.com/login");
    }

    void login(String username, String password) {
      driver.findElement(usernameField).sendKeys(username);
      driver.findElement(passwordField).sendKeys(password);
      driver.findElement(loginButton).click();
    }

    boolean isLoginSuccess() {
      return !driver.findElements(successMsg).isEmpty();
    }

    boolean isLoginFailure() {
      return !driver.findElements(errorMsg).isEmpty();
    }
  }
}
